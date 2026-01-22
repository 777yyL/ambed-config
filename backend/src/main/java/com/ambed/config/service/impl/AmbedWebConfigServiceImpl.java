package com.ambed.config.service.impl;

import ambed.config.dto.AmbedWebConfigUpdateDTO;
import ambed.config.vo.AmbedWebConfigVO;
import cn.hutool.core.bean.BeanUtil;
import com.ambed.config.entity.AmbedWebConfig;
import com.ambed.config.mapper.AmbedWebConfigMapper;
import com.ambed.config.service.AmbedWebConfigService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

/**
 * 系统配置信息Service实现类
 *
 * @author Claude Code
 * @since 2025-01-22
 */
@Service
public class AmbedWebConfigServiceImpl extends ServiceImpl<AmbedWebConfigMapper, AmbedWebConfig>
        implements AmbedWebConfigService {

    private static final String DEFAULT_CONFIG_ID = "default-config";

    @Override
    public AmbedWebConfigVO getSystemConfig() {
        AmbedWebConfig config = this.getById(DEFAULT_CONFIG_ID);
        if (config == null) {
            // 如果不存在，创建默认配置
            config = createDefaultConfig();
        }
        return BeanUtil.copyProperties(config, AmbedWebConfigVO.class);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean updateConfig(AmbedWebConfigUpdateDTO updateDTO) {
        AmbedWebConfig config = BeanUtil.copyProperties(updateDTO, AmbedWebConfig.class);
        config.setUpdateTime(OffsetDateTime.now());

        // 获取已存在的配置
        AmbedWebConfig existConfig = this.getById(DEFAULT_CONFIG_ID);
        if (existConfig != null) {
            config.setCreateTime(existConfig.getCreateTime());
            config.setId(DEFAULT_CONFIG_ID);
        } else {
            config.setCreateTime(OffsetDateTime.now());
            config.setId(DEFAULT_CONFIG_ID);
        }

        return this.saveOrUpdate(config);
    }

    /**
     * 创建默认配置
     */
    private AmbedWebConfig createDefaultConfig() {
        AmbedWebConfig defaultConfig = AmbedWebConfig.builder()
                .id(DEFAULT_CONFIG_ID)
                .refreshInterval(30)
                .titleName("系统配置")
                .lines(2)
                .step(new java.math.BigDecimal("0.5"))
                .delay(1000L)
                .enableReminder(false)
                .remindAdvanceMinutes(30)
                .remindContent("您的预约即将开始，请做好准备")
                .dueRemindContent("您的预约已到期，请及时处理")
                .overdueRemindContent("您的预约已超期，请尽快处理")
                .createTime(OffsetDateTime.now())
                .updateTime(OffsetDateTime.now())
                .createUser("system")
                .updateUser("system")
                .build();

        this.save(defaultConfig);
        return defaultConfig;
    }
}
