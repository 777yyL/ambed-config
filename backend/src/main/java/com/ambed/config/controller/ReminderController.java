package com.ambed.config.controller;

import ambed.config.common.PageResult;
import ambed.config.common.Result;
import ambed.config.dto.ReminderQueryDTO;
import ambed.config.vo.ReminderVO;
import com.ambed.config.service.ReminderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 超期提醒Controller
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Tag(name = "超期提醒", description = "超期提醒查询接口")
@RestController
@RequestMapping("/api/reminders")
@RequiredArgsConstructor
public class ReminderController {

    private final ReminderService reminderService;

    /**
     * 分页查询超期提醒记录
     */
    @Operation(summary = "分页查询超期提醒记录")
    @PostMapping("/page")
    public Result<PageResult<ReminderVO>> queryPage(
            @Validated @RequestBody ReminderQueryDTO queryDTO) {
        PageResult<ReminderVO> result = reminderService.queryPage(queryDTO);
        return Result.success(result);
    }
}
