-- ==========================================
-- Ambed配置管理系统 - 数据库初始化脚本
-- ==========================================

-- 创建数据库（如果不存在）
-- CREATE DATABASE ambed_db;

-- ==========================================
-- 1. 预约操作记录表
-- ==========================================

DROP TABLE IF EXISTS public.reservation_operation_log;

CREATE TABLE public.reservation_operation_log (
    id bigserial NOT NULL,
    reservation_id varchar(255) NOT NULL,
    operation_type int4 NULL,
    operation_desc text NULL,
    create_time timestamptz DEFAULT CURRENT_TIMESTAMP NOT NULL,
    update_time timestamptz DEFAULT CURRENT_TIMESTAMP NOT NULL,
    create_user varchar(255) NOT NULL,
    update_user varchar(255) NOT NULL,
    remark text NULL,
    reason text NULL,
    operation_status int4 NOT NULL,
    failure_reason text NULL,
    CONSTRAINT reservation_operation_log_pkey PRIMARY KEY (id)
);

-- 创建索引
CREATE INDEX idx_create_time ON public.reservation_operation_log USING btree (create_time);
CREATE INDEX idx_operation_type ON public.reservation_operation_log USING btree (operation_type);
CREATE INDEX idx_reservation_id ON public.reservation_operation_log USING btree (reservation_id);

-- 表注释
COMMENT ON TABLE public.reservation_operation_log IS '预约操作记录表';

-- ==========================================
-- 2. 系统配置信息表（单配置模式 + 超期提醒功能）
-- ==========================================

DROP TABLE IF EXISTS public.ambed_web_config;

CREATE TABLE public.ambed_web_config (
    id varchar(255) NOT NULL,
    refresh_interval int4 DEFAULT 30 NULL,
    title_name varchar(255) NULL,
    lines int4 DEFAULT 2 NULL,
    step numeric(3, 2) DEFAULT 0.5 NULL,
    delay int8 DEFAULT 1000 NULL,
    enable_reminder boolean DEFAULT false NULL,
    remind_advance_minutes int4 DEFAULT 30 NULL,
    remind_content text NULL,
    due_remind_content text NULL,
    overdue_remind_content text NULL,
    create_time timestamptz DEFAULT CURRENT_TIMESTAMP NULL,
    update_time timestamptz DEFAULT CURRENT_TIMESTAMP NULL,
    create_user varchar(255) NULL,
    update_user varchar(255) NULL,
    CONSTRAINT ambed_web_config_pkey PRIMARY KEY (id)
);

-- 表注释
COMMENT ON TABLE public.ambed_web_config IS '系统配置信息表（单配置模式）';
COMMENT ON COLUMN public.ambed_web_config.refresh_interval IS '刷新间隔（秒）';
COMMENT ON COLUMN public.ambed_web_config.title_name IS '标题名称';
COMMENT ON COLUMN public.ambed_web_config.lines IS '行数';
COMMENT ON COLUMN public.ambed_web_config.step IS '步长';
COMMENT ON COLUMN public.ambed_web_config.delay IS '延迟（毫秒）';
COMMENT ON COLUMN public.ambed_web_config.enable_reminder IS '是否开启超期提醒';
COMMENT ON COLUMN public.ambed_web_config.remind_advance_minutes IS '提前提醒时间（分钟）';
COMMENT ON COLUMN public.ambed_web_config.remind_content IS '提醒内容';
COMMENT ON COLUMN public.ambed_web_config.due_remind_content IS '到时提醒内容';
COMMENT ON COLUMN public.ambed_web_config.overdue_remind_content IS '超期提醒内容';

-- ==========================================
-- 3. 插入默认配置
-- ==========================================

-- 插入系统默认配置（单配置模式，ID固定为 default-config）
INSERT INTO public.ambed_web_config (
    id,
    refresh_interval,
    title_name,
    lines,
    step,
    delay,
    enable_reminder,
    remind_advance_minutes,
    remind_content,
    due_remind_content,
    overdue_remind_content,
    create_user,
    update_user
)
VALUES (
    'default-config',
    30,
    '系统配置',
    2,
    0.5,
    1000,
    false,
    30,
    '您的预约即将开始，请做好准备',
    '您的预约已到期，请及时处理',
    '您的预约已超期，请尽快处理',
    'system',
    'system'
)
ON CONFLICT (id) DO NOTHING;

-- ==========================================
-- 4. 插入预约操作记录测试数据（可选）
-- ==========================================

INSERT INTO public.reservation_operation_log (
    reservation_id, operation_type, operation_desc, operation_status,
    create_user, update_user, remark, reason, failure_reason
)
VALUES
    ('RES-001', 1, '创建预约', 1, 'admin', 'admin', '测试记录', '正常', NULL),
    ('RES-002', 2, '修改预约', 1, 'user1', 'user1', '测试记录', '正常', NULL),
    ('RES-003', 3, '取消预约', 0, 'user2', 'user2', '测试记录', '异常', '资源不可用'),
    ('RES-004', 1, '创建预约', 1, 'admin', 'admin', '测试记录', '正常', NULL),
    ('RES-005', 2, '修改预约', 1, 'user1', 'user1', '测试记录', '正常', NULL)
ON CONFLICT DO NOTHING;

-- ==========================================
-- 5. 超期提醒表
-- ==========================================

DROP TABLE IF EXISTS public.reminder;

CREATE TABLE public.reminder (
    reminder_id varchar(50) NOT NULL,
    reservation_id varchar(50) NOT NULL,
    "type" varchar(50) NOT NULL,
    message text NOT NULL,
    target_user_id varchar(50) NOT NULL,
    target_user_name varchar(100) NOT NULL,
    remind_time timestamp NOT NULL,
    reminded bool DEFAULT false NULL,
    created_time timestamptz DEFAULT CURRENT_TIMESTAMP NULL,
    updated_time timestamptz DEFAULT CURRENT_TIMESTAMP NULL,
    CONSTRAINT reminder_pkey PRIMARY KEY (reminder_id)
);

-- 创建索引
CREATE INDEX idx_reminder_remind_time ON public.reminder USING btree (remind_time);
CREATE INDEX idx_reminder_reminded ON public.reminder USING btree (reminded);
CREATE INDEX idx_reminder_reservation_id ON public.reminder USING btree (reservation_id);
CREATE INDEX idx_reminder_target_user_id ON public.reminder USING btree (target_user_id);

-- 表注释
COMMENT ON TABLE public.reminder IS '超期提醒表';
COMMENT ON COLUMN public.reminder.reminder_id IS '提醒ID（主键）';
COMMENT ON COLUMN public.reminder.reservation_id IS '预约ID';
COMMENT ON COLUMN public.reminder.type IS '提醒类型（提前提醒/到时提醒/超期提醒）';
COMMENT ON COLUMN public.reminder.message IS '提醒消息内容';
COMMENT ON COLUMN public.reminder.target_user_id IS '目标用户ID';
COMMENT ON COLUMN public.reminder.target_user_name IS '目标用户姓名';
COMMENT ON COLUMN public.reminder.remind_time IS '提醒时间';
COMMENT ON COLUMN public.reminder.reminded IS '是否已提醒';
COMMENT ON COLUMN public.reminder.created_time IS '创建时间';
COMMENT ON COLUMN public.reminder.updated_time IS '更新时间';

-- ==========================================
-- 6. 插入提醒测试数据（可选）
-- ==========================================

INSERT INTO public.reminder (
    reminder_id, reservation_id, "type", message,
    target_user_id, target_user_name, remind_time, reminded
)
VALUES
    ('REM-001', 'RES-001', '提前提醒', '您的预约还有30分钟，请准时到达',
     'U001', '张三', '2025-01-22 09:30:00', true),
    ('REM-002', 'RES-002', '到时提醒', '您的预约已到期，请及时处理',
     'U002', '李四', '2025-01-22 10:00:00', true),
    ('REM-003', 'RES-003', '超期提醒', '您的预约已超期，请尽快处理',
     'U003', '王五', '2025-01-22 08:00:00', false),
    ('REM-004', 'RES-004', '提前提醒', '您的预约还有15分钟，请做好准备',
     'U001', '张三', '2025-01-22 11:45:00', false),
    ('REM-005', 'RES-005', '超期提醒', '您的预约已超期，请尽快联系工作人员',
     'U004', '赵六', '2025-01-22 07:00:00', false)
ON CONFLICT DO NOTHING;

