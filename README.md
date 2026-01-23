# Ambed配置管理系统

基于预约操作记录表和系统信息配置表的前后端分离管理系统。

## 技术栈

### 后端
- Spring Boot 2.7.18
- OpenJDK 11
- MyBatis-Plus 3.5.11
- PostgreSQL 11
- Lombok
- Hutool 5.8.32
- SpringDoc OpenAPI 1.7.0

### 前端
- Vue 3.4.0
- Vite 5.0.11
- Element Plus 2.5.2
- Vue Router 4.2.5
- Pinia 2.1.7
- Axios 1.6.5

## 项目结构

```
ambed-config/
├── frontend/              # 前端Vue3项目
│   ├── src/
│   │   ├── api/          # API接口
│   │   ├── views/        # 页面组件
│   │   ├── router/       # 路由配置
│   │   └── utils/        # 工具类
│   ├── package.json
│   └── vite.config.js
└── backend/              # 后端Spring Boot项目
    ├── src/
    │   └── main/
    │       ├── java/
    │       │   └── com/ambed/config/
    │       │       ├── controller/    # 控制器
    │       │       ├── service/       # 服务层
    │       │       ├── mapper/        # 数据访问层
    │       │       ├── entity/        # 实体类
    │       │       └── config/        # 配置类
    │       └── resources/
    │           └── application.yml    # 配置文件
    └── pom.xml
```

## 数据库表结构

### 1. 预约操作记录表 (reservation_operation_log)

| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| reservation_id | varchar(255) | 预约ID |
| operation_type | int4 | 操作类型 |
| operation_desc | text | 操作描述 |
| operation_status | int4 | 操作状态 |
| failure_reason | text | 失败原因 |
| create_time | timestamptz | 创建时间 |
| create_user | varchar(255) | 创建用户 |

### 2. 系统配置信息表 (ambed_web_config)

**单配置模式**：系统只存在一份配置，ID固定为 `default-config`

| 字段 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| id | varchar(255) | - | 主键（固定值：default-config） |
| refresh_interval | int4 | 30 | 刷新间隔(秒) |
| title_name | varchar(255) | - | 标题名称 |
| lines | int4 | 2 | 行数 |
| step | numeric(3,2) | 0.5 | 步长 |
| delay | int8 | 1000 | 延迟(毫秒) |
| enable_reminder | boolean | false | 是否开启超期提醒 |
| remind_advance_minutes | int4 | 30 | 提前提醒时间(分钟) |
| remind_content | text | - | 提醒内容 |
| due_remind_content | text | - | 到时提醒内容 |
| overdue_remind_content | text | - | 超期提醒内容 |
| update_time | timestamptz | CURRENT_TIMESTAMP | 更新时间 |

### 3. 超期提醒表 (reminder)

| 字段 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| reminder_id | varchar(50) | - | 提醒ID（主键） |
| reservation_id | varchar(50) | - | 预约ID |
| type | varchar(50) | - | 提醒类型（提前提醒/到时提醒/超期提醒） |
| message | text | - | 提醒消息内容 |
| target_user_id | varchar(50) | - | 目标用户ID |
| target_user_name | varchar(100) | - | 目标用户姓名 |
| remind_time | timestamp | - | 提醒时间 |
| reminded | boolean | false | 是否已提醒 |
| created_time | timestamptz | CURRENT_TIMESTAMP | 创建时间 |
| updated_time | timestamptz | CURRENT_TIMESTAMP | 更新时间 |

## 快速开始

### 开发模式（前后端分离）

**适用场景**：开发调试阶段

#### 前置条件
- JDK 11+
- Node.js 16+
- PostgreSQL 11+
- Maven 3.6+

#### 数据库初始化

1. 创建数据库：
```sql
CREATE DATABASE ambed_db;
```

2. 执行初始化脚本：
```bash
psql -U postgres -d ambed_db -f sql/init.sql
```

#### 启动后端

```bash
cd backend
mvn spring-boot:run
```

后端API：`http://localhost:8080/api/*`

#### 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端地址：`http://localhost:3000`

---

### 生产模式（合并部署）⭐

**适用场景**：生产环境、单一部署包

#### 一键打包部署

**Windows**:
```bash
build.bat
```

**Linux/Mac**:
```bash
chmod +x build.sh
./build.sh
```

#### 手动打包

如果需要手动操作，请参考 [部署指南](DEPLOYMENT.md)

#### 运行JAR包

```bash
java -jar backend/target/ambed-config-1.0.0.jar
```

访问地址：`http://localhost:8080`

#### 部署优势

- ✅ 单一JAR包，简化部署
- ✅ 前后端统一端口，减少配置
- ✅ 支持传统服务器部署
- ✅ 支持Docker容器化部署

---

## 数据库初始化

### 创建数据库

```sql
CREATE DATABASE ambed_db;
```

### 执行初始化脚本

```bash
psql -U postgres -d ambed_db -f sql/init.sql
```

或使用数据库工具执行 `sql/init.sql` 中的SQL语句。

---

## API接口

### 预约操作记录接口

- `POST /api/reservation-operation-logs/page` - 分页查询预约操作记录

### 超期提醒接口

- `POST /api/reminders/page` - 分页查询超期提醒记录

### 系统配置接口（单配置模式）

- `GET /api/system-config` - 获取系统配置
- `PUT /api/system-config` - 更新系统配置

---

## 功能说明

### 1. 预约操作记录查询页面
- 支持按预约ID、操作类型、操作状态、创建用户、创建时间范围等条件查询
- 分页展示查询结果
- 显示操作状态标签（成功/失败）

### 2. 超期提醒查询页面
- 支持按预约ID、提醒类型、目标用户姓名、提醒状态、提醒时间范围等条件查询
- 分页展示查询结果
- 提醒类型标签：提前提醒（蓝色）、到时提醒（橙色）、超期提醒（红色）
- 提醒状态标签：已提醒（绿色）、未提醒（灰色）
- 显示完整的提醒消息内容

### 3. 系统配置管理页面
- **单配置模式**：系统只存在一份配置，ID固定为 `default-config`
- **纵向表单展示**：采用表单布局，更直观清晰
- **基础配置项**（看板相关）：
  | 参数 | 说明 | 默认值 |
  |------|------|--------|
  | 看板标题 | 留置看板的显示标题 | 系统配置 |
  | 刷新间隔 | 看板数据自动刷新的时间间隔 | 30秒 |
  | 滚动行数 | 每次滚动的行数 | 2行 |
  | 滚动速度 | 滚动速度（0-1），值越大速度越快 | 0.5 |
  | 停顿时间 | 滚动后的停顿时间 | 1000毫秒（1秒） |
- **超期提醒功能**：
  - 是否开启超期提醒（开关）
  - 提前提醒时间（分钟）
  - 提醒内容（预约到期前的提醒消息）
  - 到时提醒内容（预约刚好到期时的提醒消息）
  - 超期提醒内容（预约已超期时的提醒消息）
- 显示最后更新信息（创建时间、更新时间、创建用户）
- 实时保存修改
- 每个字段都有详细的说明文字，便于理解

## 开发说明

### 后端
- 使用MyBatis-Plus简化CRUD操作
- 集成Swagger自动生成API文档
- 统一返回结果封装（Result、PageResult）
- 支持跨域配置（CORS）

### 前端
- 使用Vue 3 Composition API
- Element Plus组件库提供UI支持
- Axios封装统一请求处理
- 响应式布局设计

## 注意事项

1. 确保PostgreSQL服务已启动并可连接
2. 首次运行需要创建数据库表
3. 后端默认端口：8080
4. 前端默认端口：3000
5. 前端通过代理访问后端API（已配置vite proxy）

## 构建部署

### 后端打包
```bash
cd backend
mvn clean package
java -jar target/ambed-config-1.0.0.jar
```

### 前端打包
```bash
cd frontend
npm run build
```

构建产物在 `frontend/dist` 目录，可部署到Nginx等Web服务器。

---

## 更新日志

### v2.0.0 (2025-01-22)
**重大更新**：系统配置管理功能升级

#### 新增功能
- ✨ **超期提醒功能**：
  - 支持开启/关闭超期提醒
  - 可配置提前提醒时间（分钟）
  - 自定义提醒内容、到时提醒内容、超期提醒内容

#### 优化改进
- 🎯 **单配置模式**：系统配置从多列表改为单配置模式，ID固定为 `default-config`
- 🎨 **纵向表单展示**：系统配置页面改为纵向表单布局，更加直观清晰
- 🔧 **API简化**：从 `/ambed-web-configs/*` 简化为 `/system-config`

#### 数据库变更
- 新增字段：
  - `enable_reminder` (boolean) - 是否开启超期提醒
  - `remind_advance_minutes` (int4) - 提前提醒时间（分钟）
  - `remind_content` (text) - 提醒内容
  - `due_remind_content` (text) - 到时提醒内容
  - `overdue_remind_content` (text) - 超期提醒内容

#### 升级说明
如果是旧版本升级，请执行 `sql/alter_add_reminder_fields.sql` 脚本添加新字段。

---

**开发时间**: 2025-01-22
**开发者**: Claude Code
