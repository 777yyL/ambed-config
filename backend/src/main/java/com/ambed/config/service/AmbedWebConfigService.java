package com.ambed.config.service;

import ambed.config.vo.AmbedWebConfigVO;
import ambed.config.dto.AmbedWebConfigUpdateDTO;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ambed.config.entity.AmbedWebConfig;

/**
 * 系统配置信息Service接口
 *
 * @author Claude Code
 * @since 2025-01-22
 */
public interface AmbedWebConfigService extends IService<AmbedWebConfig> {

    /**
     * 获取系统配置（单例模式）
     * 系统只存在一份配置，ID为 'default-config'
     *
     * @return 配置信息
     */
    AmbedWebConfigVO getSystemConfig();

    /**
     * 更新系统配置
     *
     * @param updateDTO 更新DTO
     * @return 是否成功
     */
    boolean updateConfig(AmbedWebConfigUpdateDTO updateDTO);
}
