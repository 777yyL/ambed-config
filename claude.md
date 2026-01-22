## 需求说明
基于预约操作记录表和系统信息配置表，构建两个页面；
支持查询预约操作记录以及系统信息配置表。其中系统信息配置可以支持修改;

## 表格

### 预约操作记录表

```sql
-- public.reservation_operation_log definition

-- Drop table

-- DROP TABLE public.reservation_operation_log;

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
	operation_status int4 NOT NULL, -- /**
	failure_reason text NULL,
	CONSTRAINT reservation_operation_log_pkey PRIMARY KEY (id)
);
CREATE INDEX idx_create_time ON public.reservation_operation_log USING btree (create_time);
CREATE INDEX idx_operation_type ON public.reservation_operation_log USING btree (operation_type);
CREATE INDEX idx_reservation_id ON public.reservation_operation_log USING btree (reservation_id);

-- Column comments

COMMENT ON COLUMN public.reservation_operation_log.operation_status IS '/**';
```



### 系统配置信息表

```sql
-- public.ambed_web_config definition

-- Drop table

-- DROP TABLE public.ambed_web_config;

CREATE TABLE public.ambed_web_config (
	id varchar(255) NOT NULL,
	refresh_interval int4 DEFAULT 30 NULL,
	title_name varchar(255) NULL,
	lines int4 DEFAULT 2 NULL,
	step numeric(3, 2) DEFAULT 0.5 NULL,
	delay int8 DEFAULT 1000 NULL,
	create_time timestamptz DEFAULT CURRENT_TIMESTAMP NULL,
	update_time timestamptz DEFAULT CURRENT_TIMESTAMP NULL,
	create_user varchar(255) NULL,
	update_user varchar(255) NULL,
	CONSTRAINT ambed_web_config_pkey PRIMARY KEY (id)
);
```



## 代码规范

代码进行前后端分离；前端代码写在fronted；后端代码写在backend

前端代码技术框架不限制;

后端框架要求：springboot2.7.18 + openjdk 11 +    mybatis-plus3.5.11 + postgres11+lombok + hutool +spring-doc