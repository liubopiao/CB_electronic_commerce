package org.wms.modules.order.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import org.wms.modules.order.domain.dto.OrderItemDTO;
import org.wms.modules.order.domain.dto.SalesOrderDTO;
import org.wms.modules.order.domain.po.OrderItem;
import org.wms.modules.order.domain.po.SalesOrder;
import org.wms.modules.order.mapper.OrderItemMapper;
import org.wms.modules.order.service.IOrderItemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 订单商品明细表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-09
 */
@Service
public class OrderItemServiceImpl extends ServiceImpl<OrderItemMapper, OrderItem> implements IOrderItemService {

}
