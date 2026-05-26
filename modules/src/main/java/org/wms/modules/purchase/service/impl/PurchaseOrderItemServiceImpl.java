package org.wms.modules.purchase.service.impl;

import org.wms.modules.purchase.domain.po.PurchaseOrderItem;
import org.wms.modules.purchase.mapper.PurchaseOrderItemMapper;
import org.wms.modules.purchase.service.IPurchaseOrderItemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 采购订单明细表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class PurchaseOrderItemServiceImpl extends ServiceImpl<PurchaseOrderItemMapper, PurchaseOrderItem> implements IPurchaseOrderItemService {

}
