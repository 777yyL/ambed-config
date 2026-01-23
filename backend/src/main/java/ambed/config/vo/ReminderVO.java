package ambed.config.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.OffsetDateTime;

/**
 * 超期提醒VO
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "超期提醒返回对象")
public class ReminderVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "提醒ID")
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
    private OffsetDateTime remindTime;

    @Schema(description = "是否已提醒")
    private Boolean reminded;

    @Schema(description = "创建时间")
    private OffsetDateTime createdTime;

    @Schema(description = "更新时间")
    private OffsetDateTime updatedTime;
}
