package com.ambed.config.controller;

import ambed.config.common.Result;
import ambed.config.dto.AmbedWebConfigUpdateDTO;
import ambed.config.vo.AmbedWebConfigVO;
import com.ambed.config.service.AmbedWebConfigService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 系统配置信息Controller
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Tag(name = "系统配置信息", description = "系统配置信息查询与更新接口（单配置模式）")
@RestController
@RequestMapping("/api/system-config")
@RequiredArgsConstructor
public class AmbedWebConfigController {

    private final AmbedWebConfigService ambedWebConfigService;

    /**
     * 获取系统配置
     */
    @Operation(summary = "获取系统配置")
    @GetMapping
    public Result<AmbedWebConfigVO> getSystemConfig() {
        AmbedWebConfigVO config = ambedWebConfigService.getSystemConfig();
        return Result.success(config);
    }

    /**
     * 更新系统配置
     */
    @Operation(summary = "更新系统配置")
    @PutMapping
    public Result<Boolean> updateConfig(@Validated @RequestBody AmbedWebConfigUpdateDTO updateDTO) {
        boolean success = ambedWebConfigService.updateConfig(updateDTO);
        if (success) {
            return Result.success("配置更新成功", true);
        } else {
            return Result.error("配置更新失败");
        }
    }
}
