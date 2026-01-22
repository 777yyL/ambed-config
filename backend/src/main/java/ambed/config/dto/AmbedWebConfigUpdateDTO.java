package ambed.config.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.DecimalMax;
import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 系统配置信息更新DTO
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Data
@Schema(description = "系统配置信息更新请求")
public class AmbedWebConfigUpdateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "配置ID", required = true, example = "default-config")
    @NotBlank(message = "配置ID不能为空")
    private String id;

    @Schema(description = "看板标题", example = "留置看板", required = true)
    @NotBlank(message = "看板标题不能为空")
    private String titleName;

    @Schema(description = "看板刷新间隔（秒），默认30秒", example = "30", required = true)
    @NotNull(message = "刷新间隔不能为空")
    @Min(value = 1, message = "刷新间隔不能小于1秒")
    @Max(value = 3600, message = "刷新间隔不能大于3600秒")
    private Integer refreshInterval;

    @Schema(description = "每次滚动的行数，默认2行", example = "2", required = true)
    @NotNull(message = "滚动行数不能为空")
    @Min(value = 1, message = "滚动行数不能小于1")
    @Max(value = 100, message = "滚动行数不能大于100")
    private Integer lines;

    @Schema(description = "滚动速度（0-1），值越大滚动越快，默认0.5", example = "0.5", required = true)
    @NotNull(message = "滚动速度不能为空")
    @DecimalMin(value = "0.01", message = "滚动速度不能小于0.01")
    @DecimalMax(value = "1.0", message = "滚动速度不能大于1.0")
    private BigDecimal step;

    @Schema(description = "滚动后的停顿时间（毫秒），默认1000", example = "1000", required = true)
    @NotNull(message = "停顿时间不能为空")
    @Min(value = 0, message = "停顿时间不能小于0")
    @Max(value = 60000, message = "停顿时间不能大于60000毫秒")
    private Long delay;

    @Schema(description = "是否开启超期提醒", example = "false")
    private Boolean enableReminder;

    @Schema(description = "提前提醒时间（分钟），默认30分钟", example = "30")
    @Min(value = 1, message = "提前提醒时间不能小于1分钟")
    @Max(value = 1440, message = "提前提醒时间不能大于1440分钟（24小时）")
    private Integer remindAdvanceMinutes;

    @Schema(description = "提醒内容（预约到期前）", example = "您的预约即将开始，请做好准备")
    private String remindContent;

    @Schema(description = "到时提醒内容（预约刚好到期时）", example = "您的预约已到期，请及时处理")
    private String dueRemindContent;

    @Schema(description = "超期提醒内容（预约已超期时）", example = "您的预约已超期，请尽快处理")
    private String overdueRemindContent;

    @Schema(description = "更新用户", example = "admin")
    private String updateUser;
}
