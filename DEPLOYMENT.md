# 前后端合并部署指南

## 概述

本指南说明如何将前端Vue项目打包后与后端Spring Boot项目合并部署，实现单一JAR包部署。

---

## 架构说明

### 部署架构

```
┌─────────────────────────────────────┐
│     Spring Boot (端口: 8080)        │
│                                     │
│  ┌──────────────────────────────┐  │
│  │  静态资源服务 (Vue 打包文件)   │  │
│  │  - index.html                │  │
│  │  - assets/*.js               │  │
│  │  - assets/*.css               │  │
│  └──────────────────────────────┘  │
│                                     │
│  ┌──────────────────────────────┐  │
│  │  REST API (后端接口)          │  │
│  │  - /api/*                    │  │
│  └──────────────────────────────┘  │
└─────────────────────────────────────┘
```

### URL映射

| 类型 | URL | 说明 |
|------|-----|------|
| 前端页面 | `http://localhost:8080/` | Vue应用首页 |
| 前端路由 | `http://localhost:8080/#/xxx` | Hash路由模式 |
| API接口 | `http://localhost:8080/api/*` | RESTful API |
| Swagger | `http://localhost:8080/swagger-ui.html` | API文档 |

---

## 配置说明

### 1. 前端配置

#### vite.config.js

```javascript
export default defineConfig({
  base: '/', // 基础路径设置为根路径
  build: {
    outDir: 'dist',
    assetsDir: 'assets'
  }
})
```

#### router/index.js

```javascript
import { createRouter, createWebHashHistory } from 'vue-router'

const router = createRouter({
  history: createWebHashHistory(), // 使用Hash模式，避免与后端路由冲突
  routes
})
```

**为什么使用Hash模式？**
- Hash模式URL格式：`http://localhost:8080/#/reservation-logs`
- 不会与后端API路径冲突
- 不需要服务器端额外配置
- 刷新页面不会404

### 2. 后端配置

#### application.yml

```yaml
server:
  port: 8080
  servlet:
    context-path: / # 使用根路径

spring:
  web:
    resources:
      static-locations: classpath:/static/
      cache:
        period: 3600 # 静态资源缓存1小时

  mvc:
    static-path-pattern: /** # 所有请求都匹配静态资源
```

#### Controller路径调整

所有Controller添加 `/api` 前缀：

```java
@RestController
@RequestMapping("/api/reservation-operation-logs")  // 添加 /api 前缀
public class ReservationOperationLogController {
    // ...
}

@RestController
@RequestMapping("/api/system-config")  // 添加 /api 前缀
public class AmbedWebConfigController {
    // ...
}
```

#### WebMvcConfig.java

用于支持SPA单页应用路由：

```java
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/")
                .resourceChain(true)
                .addResolver(new PathResourceResolver() {
                    @Override
                    protected Resource getResource(String resourcePath, Resource location) {
                        Resource resource = location.createRelative(resourcePath);
                        if (resource.exists() && resource.isReadable()) {
                            return resource;
                        }
                        // 非API和静态资源的请求返回index.html
                        return new ClassPathResource("/static/index.html");
                    }
                });
    }
}
```

---

## 打包部署步骤

### 方法一：自动打包（推荐）

#### Windows系统

```bash
# 双击运行或命令行执行
build.bat
```

#### Linux/Mac系统

```bash
# 添加执行权限
chmod +x build.sh

# 执行打包脚本
./build.sh
```

**脚本执行流程**：
1. 清理旧的静态资源文件
2. 执行 `npm run build` 打包前端项目
3. 复制 `frontend/dist` 到 `backend/src/main/resources/static/`
4. 执行 `mvn clean package` 打包后端项目

**最终产物**：`backend/target/ambed-config-1.0.0.jar`

### 方法二：手动打包

#### 1. 打包前端

```bash
cd frontend
npm install
npm run build
```

生成的文件在 `frontend/dist/` 目录。

#### 2. 复制到后端

```bash
# 创建static目录
mkdir -p backend/src/main/resources/static

# 复制前端打包文件
cp -r frontend/dist/* backend/src/main/resources/static/
```

#### 3. 打包后端

```bash
cd backend
mvn clean package -DskipTests
```

生成的JAR文件在 `backend/target/ambed-config-1.0.0.jar`。

---

## 运行部署

### 本地运行

```bash
java -jar backend/target/ambed-config-1.0.0.jar
```

访问地址：`http://localhost:8080`

### 生产环境运行

#### 后台运行

```bash
# Linux/Mac
nohup java -jar ambed-config-1.0.0.jar > app.log 2>&1 &

# Windows
start javaw -jar ambed-config-1.0.0.jar
```

#### 使用systemd服务（Linux）

创建服务文件 `/etc/systemd/system/ambed-config.service`：

```ini
[Unit]
Description=Ambed Config Application
After=syslog.target network.target

[Service]
ExecStart=/usr/bin/java -jar /opt/ambed-config/ambed-config-1.0.0.jar
SuccessExitStatus=143
TimeoutStopSec=10
Restart=on-failure
RestartSec=5

[Install]
WantedBy=multi-user.target
```

启动服务：

```bash
sudo systemctl daemon-reload
sudo systemctl start ambed-config
sudo systemctl enable ambed-config  # 开机自启
sudo systemctl status ambed-config  # 查看状态
```

#### 使用Docker

创建 `Dockerfile`：

```dockerfile
FROM openjdk:11-jre-slim

WORKDIR /app

COPY backend/target/ambed-config-1.0.0.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
```

构建和运行：

```bash
# 构建镜像
docker build -t ambed-config:1.0.0 .

# 运行容器
docker run -d -p 8080:8080 --name ambed-config ambed-config:1.0.0
```

---

## 开发环境配置

开发时仍然可以前后端分离运行：

### 启动后端

```bash
cd backend
mvn spring-boot:run
```

后端API：`http://localhost:8080/api/*`

### 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端地址：`http://localhost:3000`

**注意**：前端开发环境通过vite proxy代理访问后端API，配置在 `vite.config.js`：

```javascript
server: {
  port: 3000,
  proxy: {
    '/api': {
      target: 'http://localhost:8080',
      changeOrigin: true
    }
  }
}
```

---

## 常见问题

### 1. 打包后访问404

**原因**：静态资源未正确复制到 `backend/src/main/resources/static/`

**解决**：
- 检查 `backend/src/main/resources/static/` 目录是否存在
- 确认 `index.html` 在该目录下
- 重新执行打包脚本

### 2. API请求失败

**原因**：前端请求路径不正确

**解决**：
- 确认API路径为 `/api/*`
- 检查 `frontend/src/api/index.js` 中的URL配置
- 查看浏览器控制台网络请求

### 3. 刷新页面404

**原因**：未使用Hash路由模式

**解决**：
- 确认 `router/index.js` 使用 `createWebHashHistory()`
- URL应包含 `#` 符号，如 `http://localhost:8080/#/system-config`

### 4. 静态资源缓存问题

**原因**：浏览器缓存了旧版本资源

**解决**：
- 清除浏览器缓存
- 强制刷新（Ctrl+F5）
- 修改 `application.yml` 中的缓存配置

### 5. 端口冲突

**原因**：8080端口已被占用

**解决**：

方法1：修改application.yml中的端口号
```yaml
server:
  port: 8081
```

方法2：停止占用8080端口的进程
```bash
# Windows
netstat -ano | findstr :8080
taskkill /F /PID <PID>

# Linux/Mac
lsof -ti:8080 | xargs kill -9
```

---

## 目录结构

打包后的项目结构：

```
ambed-config/
├── backend/
│   ├── src/
│   │   └── main/
│   │       ├── java/           # Java源代码
│   │       └── resources/
│   │           ├── application.yml
│   │           ├── static/      # 前端打包文件（由脚本生成）
│   │           │   ├── index.html
│   │           │   └── assets/
│   │           │       ├── *.js
│   │           │       └── *.css
│   │           └── mapper/      # MyBatis映射文件
│   └── target/
│       └── ambed-config-1.0.0.jar  # 最终的可执行JAR
└── frontend/
    ├── src/                    # Vue源代码
    ├── dist/                   # 前端打包输出（临时）
    └── package.json
```

---

## 性能优化建议

### 1. 前端优化

- 使用生产环境构建：`npm run build`
- 启用Gzip压缩（在nginx或应用级别）
- 配置CDN加速静态资源

### 2. 后端优化

- 调整JVM参数：`java -Xms512m -Xmx1024m -jar app.jar`
- 启用Gzip压缩：
  ```yaml
  server:
    compression:
      enabled: true
      mime-types: application/json,application/xml,text/html,text/xml,text/plain
  ```
- 配置数据库连接池

### 3. 部署优化

- 使用Nginx反向代理
- 配置HTTPS
- 启用缓存策略

---

## 验证部署

部署成功后，访问以下URL验证：

| 功能 | URL | 预期结果 |
|------|-----|---------|
| 前端首页 | `http://localhost:8080/` | 显示预约操作记录页面 |
| 系统配置 | `http://localhost:8080/#/system-config` | 显示系统配置页面 |
| API测试 | `http://localhost:8080/api/system-config` | 返回JSON配置数据 |
| Swagger文档 | `http://localhost:8080/swagger-ui.html` | 显示API文档 |

---

**文档更新时间**: 2025-01-22
