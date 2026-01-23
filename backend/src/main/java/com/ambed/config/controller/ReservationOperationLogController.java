package com.ambed.config.controller;

import ambed.config.common.PageResult;
import ambed.config.common.Result;
import ambed.config.dto.ReservationOperationLogQueryDTO;
import ambed.config.vo.ReservationOperationLogVO;
import com.ambed.config.service.ReservationOperationLogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 预约操作记录Controller
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Tag(name = "预约操作记录", description = "预约操作记录查询接口")
@RestController
@RequestMapping("/api/reservation-operation-logs")
@RequiredArgsConstructor
public class ReservationOperationLogController {

    private final ReservationOperationLogService reservationOperationLogService;

    /**
     * 分页查询预约操作记录
     */
    @Operation(summary = "分页查询预约操作记录")
    @PostMapping("/page")
    public Result<PageResult<ReservationOperationLogVO>> queryPage(
            @Validated @RequestBody ReservationOperationLogQueryDTO queryDTO) {
        PageResult<ReservationOperationLogVO> result = reservationOperationLogService.queryPage(queryDTO);
        return Result.success(result);
    }
}
