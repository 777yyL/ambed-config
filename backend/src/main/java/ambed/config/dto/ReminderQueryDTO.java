package ambed.config.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 超期提醒查询DTO
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Data
@Schema(description = "超期提醒查询条件")
public class ReminderQueryDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "当前页码", example = "1")
    private Long current = 1L;

    @Schema(description = "每页大小", example = "10")
    private Long size = 10L;

    @Schema(description = "预约ID")
    private String reservationId;

    @Schema(description = "提醒类型")
    private String type;

    @Schema(description = "目标用户ID")
    private String targetUserId;

    @Schema(description = "目标用户姓名")
    private String targetUserName;

    @Schema(description = "是否已提醒")
    private Boolean reminded;

    @Schema(description = "提醒时间-开始")
    private LocalDateTime remindTimeStart;

    @Schema(description = "提醒时间-结束")
    private LocalDateTime remindTimeEnd;
}
