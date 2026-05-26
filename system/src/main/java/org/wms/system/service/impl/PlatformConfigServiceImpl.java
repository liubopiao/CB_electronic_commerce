package org.wms.system.service.impl;

import org.wms.common.result.SyncResult;
import org.wms.system.domain.po.PlatformConfig;
import org.wms.system.mapper.PlatformConfigMapper;
import org.wms.system.service.IPlatformConfigService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.util.UUID;

/**
 * <p>
 * 电商平台配置表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class PlatformConfigServiceImpl extends ServiceImpl<PlatformConfigMapper, PlatformConfig> implements IPlatformConfigService {

    @Override
    public SyncResult syncOrders(UUID platformId) {
        return null;
    }

    @Override
    public SyncResult syncProducts(UUID platformId) {
        return null;
    }

    @Override
    public SyncResult syncInventory(UUID platformId) {
        return null;
    }
}
