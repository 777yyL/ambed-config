-- ==========================================
-- 系统配置表升级 - 添加超期提醒功能字段
-- ==========================================

-- 添加超期提醒相关字段
ALTER TABLE public.ambed_web_config
ADD COLUMN IF NOT EXISTS enable_reminder BOOLEAN DEFAULT false;

COMMENT ON COLUMN public.ambed_web_config.enable_reminder IS '是否开启超期提醒';

ALTER TABLE public.ambed_web_config
ADD COLUMN IF NOT EXISTS remind_advance_minutes INT4 DEFAULT 30;

COMMENT ON COLUMN public.ambed_web_config.remind_advance_minutes IS '提前提醒时间（分钟）';

ALTER TABLE public.ambed_web_config
ADD COLUMN IF NOT EXISTS remind_content TEXT;

COMMENT ON COLUMN public.ambed_web_config.remind_content IS '提醒内容';

ALTER TABLE public.ambed_web_config
ADD COLUMN IF NOT EXISTS due_remind_content TEXT;

COMMENT ON COLUMN public.ambed_web_config.due_remind_content IS '到时提醒内容';

ALTER TABLE public.ambed_web_config
ADD COLUMN IF NOT EXISTS overdue_remind_content TEXT;

COMMENT ON COLUMN public.ambed_web_config.overdue_remind_content IS '超期提醒内容';

-- 确保只有一条默认配置记录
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
ON CONFLICT (id) DO UPDATE SET
    refresh_interval = EXCLUDED.refresh_interval,
    title_name = EXCLUDED.title_name,
    lines = EXCLUDED.lines,
    step = EXCLUDED.step,
    delay = EXCLUDED.delay,
    enable_reminder = EXCLUDED.enable_reminder,
    remind_advance_minutes = EXCLUDED.remind_advance_minutes,
    remind_content = EXCLUDED.remind_content,
    due_remind_content = EXCLUDED.due_remind_content,
    overdue_remind_content = EXCLUDED.overdue_remind_content,
    update_user = EXCLUDED.update_user;
