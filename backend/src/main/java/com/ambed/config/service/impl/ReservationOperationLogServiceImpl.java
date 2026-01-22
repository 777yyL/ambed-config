package com.ambed.config.service.impl;

import ambed.config.common.PageResult;
import ambed.config.dto.ReservationOperationLogQueryDTO;
import ambed.config.vo.ReservationOperationLogVO;
import ambed.config.vo.ReservationOperationLogVO;
import cn.hutool.core.bean.BeanUtil;
import com.ambed.config.entity.ReservationOperationLog;
import com.ambed.config.mapper.ReservationOperationLogMapper;
import com.ambed.config.service.ReservationOperationLogService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 预约操作记录Service实现类
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Service
public class ReservationOperationLogServiceImpl extends ServiceImpl<ReservationOperationLogMapper, ReservationOperationLog>
        implements ReservationOperationLogService {

    @Override
    public PageResult<ReservationOperationLogVO> queryPage(ReservationOperationLogQueryDTO queryDTO) {
        // 构建查询条件
        LambdaQueryWrapper<ReservationOperationLog> wrapper = new LambdaQueryWrapper<>();

        // 预约ID
        if (StringUtils.hasText(queryDTO.getReservationId())) {
            wrapper.eq(ReservationOperationLog::getReservationId, queryDTO.getReservationId());
        }

        // 操作类型
        if (queryDTO.getOperationType() != null) {
            wrapper.eq(ReservationOperationLog::getOperationType, queryDTO.getOperationType());
        }

        // 操作状态
        if (queryDTO.getOperationStatus() != null) {
            wrapper.eq(ReservationOperationLog::getOperationStatus, queryDTO.getOperationStatus());
        }

        // 创建用户
        if (StringUtils.hasText(queryDTO.getCreateUser())) {
            wrapper.eq(ReservationOperationLog::getCreateUser, queryDTO.getCreateUser());
        }

        // 创建时间范围
        if (queryDTO.getCreateTimeStart() != null) {
            wrapper.ge(ReservationOperationLog::getCreateTime, queryDTO.getCreateTimeStart());
        }
        if (queryDTO.getCreateTimeEnd() != null) {
            wrapper.le(ReservationOperationLog::getCreateTime, queryDTO.getCreateTimeEnd());
        }

        // 按创建时间倒序
        wrapper.orderByDesc(ReservationOperationLog::getCreateTime);

        // 分页查询
        Page<ReservationOperationLog> page = new Page<>(queryDTO.getCurrent(), queryDTO.getSize());
        Page<ReservationOperationLog> resultPage = this.page(page, wrapper);

        // 转换为VO
        PageResult<ReservationOperationLogVO> pageResult = PageResult.<ReservationOperationLogVO>builder()
                .current(resultPage.getCurrent())
                .size(resultPage.getSize())
                .total(resultPage.getTotal())
                .pages(resultPage.getPages())
                .records(BeanUtil.copyToList(resultPage.getRecords(), ReservationOperationLogVO.class))
                .build();

        return pageResult;
    }
}
