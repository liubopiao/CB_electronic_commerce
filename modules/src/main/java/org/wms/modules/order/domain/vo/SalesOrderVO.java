package org.wms.modules.order.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.wms.modules.order.domain.dto.OrderItemDTO;
import org.wms.modules.order.domain.enums.OrderStatusEnum;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 销售订单VO（简化版）
 */
@Data
@ApiModel(value = "销售订单VO", description = "销售订单详情响应对象")
public class SalesOrderVO {

    @ApiModelProperty(value = "订单ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "订单编号")
    private String orderNo;

    @ApiModelProperty(value = "外部平台订单号（淘宝/京东/Shopify）")
    private String externalOrderNo;

    @ApiModelProperty(value = "客户ID")
    private Long customerId;

    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @ApiModelProperty(value = "客户邮箱")
    private String customerEmail;

    @ApiModelProperty(value = "客户电话")
    private String customerPhone;

    @ApiModelProperty(value = "订单状态：PENDING待付款/PAID已付款/PROCESSING处理中/SHIPPED已发货/COMPLETED已完成/CANCELLED已取消/REFUNDED已退款")
    private OrderStatusEnum orderStatus;

    @ApiModelProperty(value = "订单总金额")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "优惠金额")
    private BigDecimal discountAmount;

    @ApiModelProperty(value = "运费")
    private BigDecimal shippingFee;

    @ApiModelProperty(value = "税费")
    private BigDecimal taxAmount;

    @ApiModelProperty(value = "实付金额")
    private BigDecimal grandTotal;

    @ApiModelProperty(value = "货币类型")
    private String currency;

    @ApiModelProperty(value = "汇率")
    private BigDecimal exchangeRate;

    @ApiModelProperty(value = "国家")
    private String shippingCountry;

    @ApiModelProperty(value = "城市")
    private String shippingCity;

    @ApiModelProperty(value = "街道")
    private String street;

    @ApiModelProperty(value = "详细地址")
    private String shippingAddress;

    @ApiModelProperty(value = "邮编")
    private String shippingZip;

    @ApiModelProperty(value = "支付方式：PAYPAL/STRIPE/ALIPAY/WECHAT")
    private String paymentMethod;

    @ApiModelProperty(value = "支付交易ID")
    private String paymentTransactionId;

    @ApiModelProperty(value = "支付时间")
    private LocalDateTime paidTime;

    @ApiModelProperty(value = "客户备注")
    private String customerNote;

    @ApiModelProperty(value = "管理员备注")
    private String adminNote;

    @ApiModelProperty(value = "创建时间", example = "2025-01-15 10:25:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createdTime;

    @ApiModelProperty(value = "更新时间", example = "2025-01-16 14:20:00")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updatedTime;

    @ApiModelProperty(value = "订单商品列表")
    private List<OrderItemVO> orderItems;
}
