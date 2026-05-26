package org.wms.modules.purchase.service.impl;

import org.wms.modules.purchase.domain.po.PurchaseOrder;
import org.wms.modules.purchase.mapper.PurchaseOrderMapper;
import org.wms.modules.purchase.service.IPurchaseOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 采购订单表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class PurchaseOrderServiceImpl extends ServiceImpl<PurchaseOrderMapper, PurchaseOrder> implements IPurchaseOrderService {

}
