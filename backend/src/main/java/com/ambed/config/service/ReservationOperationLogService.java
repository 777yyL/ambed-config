package com.ambed.config.service;

import ambed.config.common.PageResult;
import ambed.config.dto.ReservationOperationLogQueryDTO;
import ambed.config.vo.ReservationOperationLogVO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ambed.config.entity.ReservationOperationLog;

/**
 * 预约操作记录Service接口
 *
 * @author Claude Code
 * @since 2025-01-22
 */
public interface ReservationOperationLogService extends IService<ReservationOperationLog> {

    /**
     * 分页查询预约操作记录
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    PageResult<ReservationOperationLogVO> queryPage(ReservationOperationLogQueryDTO queryDTO);
}
