package com.ambed.config.service;

import ambed.config.common.PageResult;
import ambed.config.dto.ReminderQueryDTO;
import ambed.config.vo.ReminderVO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ambed.config.entity.Reminder;

/**
 * 超期提醒Service接口
 *
 * @author Claude Code
 * @since 2025-01-22
 */
public interface ReminderService extends IService<Reminder> {

    /**
     * 分页查询超期提醒记录
     *
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    PageResult<ReminderVO> queryPage(ReminderQueryDTO queryDTO);
}
