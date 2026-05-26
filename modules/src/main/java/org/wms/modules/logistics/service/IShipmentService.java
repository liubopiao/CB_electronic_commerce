package org.wms.modules.logistics.service;

import org.wms.modules.logistics.domain.po.Shipment;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.UUID;

/**
 * <p>
 * 发货单表 服务类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
public interface IShipmentService extends IService<Shipment> {
//    // 申请面单并通知发货
//    DeliveryOrder applyDelivery(UUID orderId, DeliveryRequest request);
//
//    // 统一回调入口（物流公司调用）
//    void logisticsCallback(LogisticsWebhook webhook);  // 用 event_type 区分：pickup/sign/...
//
//    // 轨迹查询
//    List<TrackInfo> getTrackInfo(String trackingNumber);
}
