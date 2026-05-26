package org.wms.modules.order.service.impl;

import org.wms.modules.order.domain.po.OrderStatusLog;
import org.wms.modules.order.mapper.OrderStatusLogMapper;
import org.wms.modules.order.service.IOrderStatusLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 订单状态变更日志 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-09
 */
@Service
public class OrderStatusLogServiceImpl extends ServiceImpl<OrderStatusLogMapper, OrderStatusLog> implements IOrderStatusLogService {

}
