package org.wms.modules.logistics.service.impl;

import org.wms.modules.logistics.domain.po.Shipment;
import org.wms.modules.logistics.mapper.ShipmentMapper;
import org.wms.modules.logistics.service.IShipmentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 发货单表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class ShipmentServiceImpl extends ServiceImpl<ShipmentMapper, Shipment> implements IShipmentService {

}
