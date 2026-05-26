package org.wms.modules.order.domain.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;
import org.wms.modules.order.domain.vo.OrderItemVO;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ApiModel("订单详情DTO（内部人员-详情页）")
public class OrderDetailDTO {

    // ========== 基础信息 ==========
    private Long id;
    private String orderNo;
    private String externalOrderNo;
    private String orderStatus;
    private String customerName;
    private String customerEmail;
    private String customerPhone;

    // ========== 金额信息 ==========
    private BigDecimal totalAmount;
    private BigDecimal discountAmount;
    private BigDecimal shippingFee;
    private BigDecimal taxAmount;
    private BigDecimal grandTotal;
    private String currency;
    private BigDecimal exchangeRate;

    // ========== 收货信息 ==========
    private String shippingCountry;
    private String shippingCity;
    private String street;
    private String shippingAddress;
    private String shippingZip;

    // ========== 支付信息 ==========
    private String paymentMethod;
    private String paymentTransactionId;
    private LocalDateTime paidTime;

    // ========== 备注 ==========
    private String customerNote;
    private String adminNote;           // 管理员备注（客服/运营可见）

    // ========== 时间信息 ==========
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;

    // ========== 关联信息 ==========
    private List<OrderItemVO> orderItems;  // 订单商品列表
//    private List<OrderLogVO> orderLogs;    // 订单操作日志（可选）

    // 不返回：isDeleted（逻辑删除字段）
}
