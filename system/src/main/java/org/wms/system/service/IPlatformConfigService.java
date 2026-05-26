package org.wms.system.service;

import org.wms.common.result.SyncResult;
import org.wms.system.domain.po.PlatformConfig;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.UUID;

/**
 * <p>
 * 电商平台配置表 服务类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
public interface IPlatformConfigService extends IService<PlatformConfig> {

    SyncResult syncOrders(UUID platformId);     // 拉订单（含支付状态）
    SyncResult syncProducts(UUID platformId);   // 拉商品
    SyncResult syncInventory(UUID platformId);  // 推库存

}
