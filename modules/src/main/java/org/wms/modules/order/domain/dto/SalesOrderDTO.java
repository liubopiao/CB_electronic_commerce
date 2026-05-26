package org.wms.modules.order.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 销售订单DTO
 *
 * @author WMS System
 * @date 2025-01-XX
 */
@Data
public class SalesOrderDTO {

    /**
     * 订单ID（更新时需要）
     */
    private Long id;

    /**
     * 订单编号
     */
    private String orderNo;

    /**
     * 外部订单号（如Shopify订单号）
     */
    private String externalOrderNo;

    /**
     * 客户ID
     */
    private Long customerId;

    /**
     * 客户姓名
     */
    private String customerName;

    /**
     * 客户邮箱
     */
    private String customerEmail;

    /**
     * 订单状态（如：PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELLED）
     */
    private String orderStatus;

    /**
     * 订单总金额（不含运费、税费）
     */
    private BigDecimal totalAmount;

    /**
     * 订单应付总额（含运费、税费）
     */
    private BigDecimal grandTotal;

    /**
     * 货币类型（如：USD, CNY, EUR）
     */
    private String currency;

    /**
     * 收货国家
     */
    private String shippingCountry;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createdTime;

    /**
     * 更新时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updatedTime;

    /**
     * 订单商品明细列表
     */
    private List<OrderItemDTO> orderItems;
}