# 升级指南 - 从 v1.x 到 v2.0.0

## 概述

v2.0.0 版本对系统配置管理功能进行了重大升级，主要包括：
- 系统配置从多列表模式改为单配置模式
- 新增超期提醒功能
- 前端页面改为纵向表单展示

## 升级步骤

### 1. 数据库升级

#### 方式一：重新初始化（适用于全新安装）

直接执行 `sql/init.sql` 脚本即可，脚本已包含所有新字段。

#### 方式二：增量升级（适用于已有系统）

如果数据库中已有数据，请执行 `sql/alter_add_reminder_fields.sql` 脚本添加新字段：

```bash
psql -U postgres -d ambed_db -f sql/alter_add_reminder_fields.sql
```

该脚本会：
- 添加超期提醒相关字段
- 插入默认配置（如果不存在）

### 2. 后端代码更新

后端代码已自动更新，无需额外配置。主要变更：
- 实体类 `AmbedWebConfig` 新增5个字段
- Service 层改为单配置模式
- Controller 接口路径从 `/ambed-web-configs/*` 改为 `/system-config`

### 3. 前端代码更新

前端代码已自动更新，主要变更：
- API 接口调用更新
- 页面从表格列表改为纵向表单
- 新增超期提醒配置区块

### 4. 重启服务

```bash
# 后端
cd backend
mvn spring-boot:run

# 前端
cd frontend
npm run dev
```

## 数据迁移说明

如果之前系统中有多个配置记录，升级后系统会自动使用 ID 为 `default-config` 的配置。

如需保留旧配置数据，请提前备份：

```sql
-- 备份旧配置
CREATE TABLE ambed_web_config_backup AS SELECT * FROM ambed_web_config;

-- 查看旧配置
SELECT * FROM ambed_web_config;
```

## API 变更对照表

| 旧版本 | 新版本 | 说明 |
|--------|--------|------|
| GET `/api/ambed-web-configs/list` | GET `/api/system-config` | 获取系统配置 |
| GET `/api/ambed-web-configs/{id}` | - | 已移除 |
| PUT `/api/ambed-web-configs/update` | PUT `/api/system-config` | 更新系统配置 |

## 新增字段说明

| 字段 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| enable_reminder | boolean | false | 是否开启超期提醒 |
| remind_advance_minutes | int4 | 30 | 提前提醒时间（分钟） |
| remind_content | text | - | 提醒内容 |
| due_remind_content | text | - | 到时提醒内容 |
| overdue_remind_content | text | - | 超期提醒内容 |

## 回滚说明

如需回滚到旧版本：

1. 恢复数据库：
```sql
-- 删除新增字段
ALTER TABLE public.ambed_web_config DROP COLUMN IF EXISTS enable_reminder;
ALTER TABLE public.ambed_web_config DROP COLUMN IF EXISTS remind_advance_minutes;
ALTER TABLE public.ambed_web_config DROP COLUMN IF EXISTS remind_content;
ALTER TABLE public.ambed_web_config DROP COLUMN IF EXISTS due_remind_content;
ALTER TABLE public.ambed_web_config DROP COLUMN IF EXISTS overdue_remind_content;
```

2. 恢复代码到旧版本
3. 重启服务

## 注意事项

1. 升级前请务必备份数据库
2. 建议在测试环境先验证升级流程
3. 升级后前端页面会自动刷新，如遇缓存问题请清除浏览器缓存
4. 旧配置数据不会丢失，可以通过 SQL 查询查看

## 技术支持

如遇升级问题，请检查：
- PostgreSQL 版本是否为 11+
- Java 版本是否为 11+
- Node.js 版本是否为 16+
- 数据库连接配置是否正确
