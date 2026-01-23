package com.ambed.config.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;

/**
 * 超期提醒实体类
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("reminder")
@Schema(description = "超期提醒")
public class Reminder implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "提醒ID（主键）")
    @TableId(value = "reminder_id")
    private String reminderId;

    @Schema(description = "预约ID")
    private String reservationId;

    @Schema(description = "提醒类型")
    private String type;

    @Schema(description = "提醒消息内容")
    private String message;

    @Schema(description = "目标用户ID")
    private String targetUserId;

    @Schema(description = "目标用户姓名")
    private String targetUserName;

    @Schema(description = "提醒时间")
    private LocalDateTime remindTime;

    @Schema(description = "是否已提醒")
    private Boolean reminded;

    @Schema(description = "创建时间")
    private OffsetDateTime createTime;

    @Schema(description = "更新时间")
    private OffsetDateTime updateTime;
}
