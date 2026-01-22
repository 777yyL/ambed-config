package ambed.config.vo;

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
 * 系统配置信息VO
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "系统配置信息返回对象")
public class AmbedWebConfigVO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Schema(description = "配置ID")
    private String id;

    @Schema(description = "刷新间隔（秒）")
    private Integer refreshInterval;

    @Schema(description = "标题名称")
    private String titleName;

    @Schema(description = "行数")
    private Integer lines;

    @Schema(description = "步长")
    private BigDecimal step;

    @Schema(description = "延迟（毫秒）")
    private Long delay;

    @Schema(description = "是否开启超期提醒")
    private Boolean enableReminder;

    @Schema(description = "提前提醒时间（分钟）")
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
