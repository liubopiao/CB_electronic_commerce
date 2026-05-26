package org.wms.modules.order.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.wms.common.result.SyncResult;
import org.wms.modules.order.domain.dto.*;
import org.wms.common.utils.PageDTO;
import org.wms.modules.order.domain.enums.OrderStatusEnum;
import org.wms.modules.order.domain.po.OrderItem;
import org.wms.modules.order.domain.po.SalesOrder;
import org.wms.modules.order.domain.query.OrderQuery;
import org.wms.modules.order.domain.vo.OrderItemVO;
import org.wms.modules.order.domain.vo.SalesOrderVO;
import org.wms.modules.order.mapper.SalesOrderMapper;
import org.wms.modules.order.service.ISalesOrderService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.wms.system.domain.enums.RoleCodeEnum;
import org.wms.system.domain.po.Role;
import org.wms.system.domain.po.User;
import org.wms.system.domain.po.UserRole;
import org.wms.system.mapper.UserMapper;

import javax.swing.plaf.basic.BasicTreeUI;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * <p>
 * 销售订单表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-09
 */
@RequiredArgsConstructor
@Service
public class SalesOrderServiceImpl extends ServiceImpl<SalesOrderMapper, SalesOrder> implements ISalesOrderService {

    public final UserMapper userMapper;
    @Override
    public PageDTO<SalesOrderVO> pageQueryOrder(OrderQuery orderQuery) {
        Page<SalesOrder> page = orderQuery.toMpPage();
        // 2. 构建查询条件
        String orderNo = orderQuery.getOrderNo();
        String externalOrderNo = orderQuery.getExternalOrderNo();
        Long customerId = orderQuery.getCustomerId();
        String customerName = orderQuery.getCustomerName();
        String customerEmail = orderQuery.getCustomerEmail();
        String customerPhone = orderQuery.getCustomerPhone();
        OrderStatusEnum orderStatus = orderQuery.getOrderStatus();
        String currency = orderQuery.getCurrency();
        String shippingCountry = orderQuery.getShippingCountry();
        String paymentMethod = orderQuery.getPaymentMethod();
        LocalDateTime createdTimeStart = orderQuery.getCreatedTimeStart();
        LocalDateTime createdTimeEnd = orderQuery.getCreatedTimeEnd();
        LocalDateTime paidTimeStart = orderQuery.getPaidTimeStart();
        LocalDateTime paidTimeEnd = orderQuery.getPaidTimeEnd();
        // 3. 分页查询
        Page<SalesOrder> p = lambdaQuery()
                // 订单编号（精确）
                .eq(orderNo != null && !orderNo.isEmpty(), SalesOrder::getOrderNo, orderNo)
                // 外部平台单号（精确）
                .eq(externalOrderNo != null && !externalOrderNo.isEmpty(), SalesOrder::getExternalOrderNo, externalOrderNo)
                // 客户ID（精确）
                .eq(customerId != null, SalesOrder::getCustomerId, customerId)
                // 客户名称（模糊）
                .like(customerName != null && !customerName.isEmpty(), SalesOrder::getCustomerName, customerName)
                // 客户邮箱（精确）
                .eq(customerEmail != null && !customerEmail.isEmpty(), SalesOrder::getCustomerEmail, customerEmail)
                // 客户电话（精确）
                .eq(customerPhone != null && !customerPhone.isEmpty(), SalesOrder::getCustomerPhone, customerPhone)
                // 订单状态（精确）
                .eq(orderStatus != null, SalesOrder::getOrderStatus, orderStatus)
                // 货币类型（精确）
                .eq(currency != null && !currency.isEmpty(), SalesOrder::getCurrency, currency)
                // 国家（精确）
                .eq(shippingCountry != null && !shippingCountry.isEmpty(), SalesOrder::getShippingCountry, shippingCountry)
                // 支付方式（精确）
                .eq(paymentMethod != null && !paymentMethod.isEmpty(), SalesOrder::getPaymentMethod, paymentMethod)
                // 创建时间范围（开始）
                .ge(createdTimeStart != null, SalesOrder::getCreatedTime, createdTimeStart)
                // 创建时间范围（结束）
                .le(createdTimeEnd != null, SalesOrder::getCreatedTime, createdTimeEnd)
                // 支付时间范围（开始）
                .ge(paidTimeStart != null, SalesOrder::getPaidTime, paidTimeStart)
                // 支付时间范围（结束）
                .le(paidTimeEnd != null, SalesOrder::getPaidTime, paidTimeEnd)
                // 逻辑删除（只查未删除的）
                .eq(SalesOrder::getIsDeleted, 0)
                // 按创建时间倒序
                .page(page);
        // 4. 转换并返回
        return PageDTO.of(p, SalesOrderVO.class);
    }

    @Override
    @Transactional
    public void saveOrder(OrderSyncDTO orderSyncDTO) {
        SalesOrder salesOrder = BeanUtil.copyProperties(orderSyncDTO, SalesOrder.class);
        salesOrder.setOrderNo(generateOrderNo());
        this.save(salesOrder);

        if (CollUtil.isNotEmpty(orderSyncDTO.getOrderItems())) {
            List<OrderItem> orderItems = new ArrayList<>();
            for (OrderItemDTO itemDTO : orderSyncDTO.getOrderItems()) {
                OrderItem orderItem = BeanUtil.copyProperties(itemDTO, OrderItem.class);
                orderItem.setOrderId(salesOrder.getId()); // 关联订单ID

                // 计算小计
                if (itemDTO.getTotalPrice() == null && itemDTO.getUnitPrice() != null && itemDTO.getQuantity() != null) {
                    orderItem.setTotalPrice(itemDTO.getUnitPrice().multiply(BigDecimal.valueOf(itemDTO.getQuantity())));
                }

                orderItems.add(orderItem);
            }
            Db.saveBatch(orderItems);
        }
    }

    private String generateOrderNo() {
        String today = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        // 查询今天的订单数量
        LambdaQueryWrapper<SalesOrder> wrapper = new LambdaQueryWrapper<>();
        wrapper.likeRight(SalesOrder::getOrderNo, "ORD-" + today);
        long count = count(wrapper);

        // 生成订单号：ORD-202501120001
        return String.format("ORD-%s%04d", today, count + 1);
    }

    @Override
    public SalesOrderVO getOrderWithItems(Long id) {
        // 1. 查询订单
        SalesOrder order = this.getById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }

        // 2. 转换为 VO
        SalesOrderVO vo = new SalesOrderVO();
        BeanUtil.copyProperties(order, vo);

        // 3. 查询明细
        List<OrderItem> items = Db.lambdaQuery(OrderItem.class)
                .eq(OrderItem::getOrderId, id)
                .list();

        // 4. 转换明细
        if (CollUtil.isNotEmpty(items)) {
            List<OrderItemVO> itemVOs = BeanUtil.copyToList(items, OrderItemVO.class);
            vo.setOrderItems(itemVOs);
        } else {
            vo.setOrderItems(new ArrayList<>()); // 返回空列表而不是null
        }

        return vo;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeOrderById(Long id) {
        SalesOrder order = this.getById(id);
        if (order == null) {
            throw new RuntimeException("订单不存在");
        }

        Db.lambdaUpdate(OrderItem.class)
                .eq(OrderItem::getOrderId,id)
                .remove();

        this.removeById(id);

    }

    @Override
    public void updateOrderById(Long id, OrderUpdateDTO orderUpdateDTO) {
        // 1. 获取当前登录用户
        Role role = userMapper.getUserWithRole(orderUpdateDTO.getId());

        if(role.getStatus()==1||role==null){
            throw new RuntimeException("用户状态异常");
        }
        SalesOrder order = this.getById(id);
        if(order==null){
            throw new RuntimeException("订单不存在");
        }
        // 2. 权限校验
        OrderUpdateDTO filteredDTO = filterByRole(orderUpdateDTO, role.getRoleCode());


        SalesOrder salesOrder = new SalesOrder();
        salesOrder.setId(id);
        //查询总金额和税费

        BigDecimal totalAmount = order.getTotalAmount();
        BigDecimal taxAmount = order.getTaxAmount();

        BigDecimal grandTotal = totalAmount
                .subtract(filteredDTO.getDiscountAmount() != null ? filteredDTO.getDiscountAmount() : BigDecimal.ZERO)
                .add(taxAmount != null ? taxAmount : BigDecimal.ZERO)
                .add(filteredDTO.getShippingFee() != null ? filteredDTO.getShippingFee() : BigDecimal.ZERO);

        salesOrder.setGrandTotal(grandTotal);
        BeanUtil.copyProperties(orderUpdateDTO, salesOrder, CopyOptions.create()
                .setIgnoreNullValue(true));
        this.updateById(salesOrder);


    }

    private OrderUpdateDTO filterByRole(OrderUpdateDTO dto, RoleCodeEnum roleCode) {
        OrderUpdateDTO filtered = new OrderUpdateDTO();
        filtered.setId(dto.getId());  // ID 必须保留

        if (roleCode == RoleCodeEnum.ADMIN) {
            // 管理员：所有字段都能改
            return dto;

        } else if (roleCode == RoleCodeEnum.SALES_MANAGER) {
            // 销售经理：可以改收货信息、客户信息、备注、优惠金额
            filtered.setShippingCountry(dto.getShippingCountry());
            filtered.setShippingCity(dto.getShippingCity());
            filtered.setStreet(dto.getStreet());
            filtered.setShippingAddress(dto.getShippingAddress());
            filtered.setShippingZip(dto.getShippingZip());
            filtered.setCustomerName(dto.getCustomerName());
            filtered.setCustomerPhone(dto.getCustomerPhone());
            filtered.setCustomerEmail(dto.getCustomerEmail());
            filtered.setCustomerNote(dto.getCustomerNote());
            filtered.setAdminNote(dto.getAdminNote());
            filtered.setDiscountAmount(dto.getDiscountAmount());  // 可以给优惠
            // 不能改运费
            return filtered;

        } else if (roleCode == RoleCodeEnum.WAREHOUSE_KEEPER) {
            // 仓库管理员：只能改运费、发货信息（DTO中没有，需要补充）
            filtered.setShippingFee(dto.getShippingFee());  // 可以改运费
            // 注意：trackingNumber、shipmentStatus 等字段需要在 DTO 中补充
            return filtered;

        } else if (roleCode == RoleCodeEnum.CS_AGENT) {
            // 客服专员：可以改收货信息、客户信息
            filtered.setShippingCountry(dto.getShippingCountry());
            filtered.setShippingCity(dto.getShippingCity());
            filtered.setStreet(dto.getStreet());
            filtered.setShippingAddress(dto.getShippingAddress());
            filtered.setShippingZip(dto.getShippingZip());
            filtered.setCustomerName(dto.getCustomerName());
            filtered.setCustomerPhone(dto.getCustomerPhone());
            filtered.setCustomerEmail(dto.getCustomerEmail());
            filtered.setCustomerNote(dto.getCustomerNote());
            return filtered;

        } else {
            throw new RuntimeException("无权限修改订单");
        }
    }
}
