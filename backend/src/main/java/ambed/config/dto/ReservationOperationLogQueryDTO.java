package ambed.config.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 预约操作记录查询DTO
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Data
@Schema(description = "预约操作记录查询条件")
public class ReservationOperationLogQueryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "当前页码", example = "1")
    private Long current = 1L;

    @Schema(description = "每页大小", example = "10")
    private Long size = 10L;

    @Schema(description = "预约ID")
    private String reservationId;

    @Schema(description = "操作类型")
    private Integer operationType;

    @Schema(description = "操作状态")
    private Integer operationStatus;

    @Schema(description = "创建时间-开始")
    private LocalDateTime createTimeStart;

    @Schema(description = "创建时间-结束")
    private LocalDateTime createTimeEnd;

    @Schema(description = "创建用户")
    private String createUser;
}
