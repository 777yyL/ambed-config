package com.ambed.config.service.impl;

import ambed.config.common.PageResult;
import ambed.config.dto.ReminderQueryDTO;
import ambed.config.vo.ReminderVO;
import cn.hutool.core.bean.BeanUtil;
import com.ambed.config.entity.Reminder;
import com.ambed.config.mapper.ReminderMapper;
import com.ambed.config.service.ReminderService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

/**
 * 超期提醒Service实现类
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Service
public class ReminderServiceImpl extends ServiceImpl<ReminderMapper, Reminder>
        implements ReminderService {

    @Override
    public PageResult<ReminderVO> queryPage(ReminderQueryDTO queryDTO) {
        // 构建查询条件
        LambdaQueryWrapper<Reminder> wrapper = new LambdaQueryWrapper<>();

        // 预约ID
        if (StringUtils.hasText(queryDTO.getReservationId())) {
            wrapper.eq(Reminder::getReservationId, queryDTO.getReservationId());
        }

        // 提醒类型
        if (StringUtils.hasText(queryDTO.getType())) {
            wrapper.eq(Reminder::getType, queryDTO.getType());
        }

        // 目标用户ID
        if (StringUtils.hasText(queryDTO.getTargetUserId())) {
            wrapper.eq(Reminder::getTargetUserId, queryDTO.getTargetUserId());
        }

        // 目标用户姓名（模糊查询）
        if (StringUtils.hasText(queryDTO.getTargetUserName())) {
            wrapper.like(Reminder::getTargetUserName, queryDTO.getTargetUserName());
        }

        // 是否已提醒
        if (queryDTO.getReminded() != null) {
            wrapper.eq(Reminder::getReminded, queryDTO.getReminded());
        }

        // 提醒时间范围
        if (queryDTO.getRemindTimeStart() != null) {
            wrapper.ge(Reminder::getRemindTime, queryDTO.getRemindTimeStart());
        }
        if (queryDTO.getRemindTimeEnd() != null) {
            wrapper.le(Reminder::getRemindTime, queryDTO.getRemindTimeEnd());
        }

        // 按提醒时间倒序
        wrapper.orderByDesc(Reminder::getRemindTime);

        // 分页查询
        Page<Reminder> page = new Page<>(queryDTO.getCurrent(), queryDTO.getSize());
        Page<Reminder> resultPage = this.page(page, wrapper);

        // 转换为VO
        PageResult<ReminderVO> pageResult = PageResult.<ReminderVO>builder()
                .current(resultPage.getCurrent())
                .size(resultPage.getSize())
                .total(resultPage.getTotal())
                .pages(resultPage.getPages())
                .records(BeanUtil.copyToList(resultPage.getRecords(), ReminderVO.class))
                .build();

        return pageResult;
    }
}
