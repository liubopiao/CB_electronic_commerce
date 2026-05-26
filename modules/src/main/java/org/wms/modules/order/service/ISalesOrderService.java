package org.wms.modules.order.service;

import org.wms.common.result.SyncResult;
import org.wms.common.utils.PageDTO;
import org.wms.modules.order.domain.dto.OrderSyncDTO;
import org.wms.modules.order.domain.dto.OrderUpdateDTO;
import org.wms.modules.order.domain.dto.OrderUpdateRequest;
import org.wms.modules.order.domain.dto.SalesOrderDTO;
import org.wms.modules.order.domain.po.SalesOrder;
import com.baomidou.mybatisplus.extension.service.IService;
import org.wms.modules.order.domain.query.OrderQuery;
import org.wms.modules.order.domain.vo.SalesOrderVO;

import java.util.UUID;

/**
 * <p>
 * 销售订单表 服务类
 * </p>
 *
 * @author 
 * @since 2026-05-09
 */
public interface ISalesOrderService extends IService<SalesOrder> {

    PageDTO<SalesOrderVO> pageQueryOrder(OrderQuery orderQuery);

    void saveOrder(OrderSyncDTO orderSyncDTO);

    SalesOrderVO getOrderWithItems(Long id);

    void removeOrderById(Long id);

    void updateOrderById(Long id, OrderUpdateDTO orderUpdateDTO);
}
