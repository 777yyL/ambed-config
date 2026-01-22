package com.ambed.config.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

/**
 * 系统配置信息实体类
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("ambed_web_config")
@Schema(description = "系统配置信息")
public class AmbedWebConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "配置ID（主键）")
    @TableId(value = "id")
    private String id;

    @Schema(description = "刷新间隔（秒），默认30")
    private Integer refreshInterval;

    @Schema(description = "标题名称")
    private String titleName;

    @Schema(description = "行数，默认2")
    private Integer lines;

    @Schema(description = "步长，默认0.5")
    private BigDecimal step;

    @Schema(description = "延迟（毫秒），默认1000")
    private Long delay;

    @Schema(description = "是否开启超期提醒，默认false")
    private Boolean enableReminder;

    @Schema(description = "提前提醒时间（分钟），默认30")
    private Integer remindAdvanceMinutes;

    @Schema(description = "提醒内容")
    private String remindContent;

    @Schema(description = "到时提醒内容")
    private String dueRemindContent;

    @Schema(description = "超期提醒内容")
    private String overdueRemindContent;

    @Schema(description = "创建时间")
    private OffsetDateTime createTime;

    @Schema(description = "更新时间")
    private OffsetDateTime updateTime;

    @Schema(description = "创建用户")
    private String createUser;

    @Schema(description = "更新用户")
    private String updateUser;
}
