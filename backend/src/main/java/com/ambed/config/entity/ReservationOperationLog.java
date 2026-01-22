package com.ambed.config.entity;

import com.baomidou.mybatisplus.annotation.IdType;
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
 * 预约操作记录实体类
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@TableName("reservation_operation_log")
@Schema(description = "预约操作记录")
public class ReservationOperationLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "预约ID")
    private String reservationId;

    @Schema(description = "操作类型")
    private Integer operationType;

    @Schema(description = "操作描述")
    private String operationDesc;

    @Schema(description = "创建时间")
    private OffsetDateTime createTime;

    @Schema(description = "更新时间")
    private OffsetDateTime updateTime;

    @Schema(description = "创建用户")
    private String createUser;

    @Schema(description = "更新用户")
    private String updateUser;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "原因")
    private String reason;

    @Schema(description = "操作状态")
    private Integer operationStatus;

    @Schema(description = "失败原因")
    private String failureReason;
}
