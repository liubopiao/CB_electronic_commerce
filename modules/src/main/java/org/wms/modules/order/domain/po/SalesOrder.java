package org.wms.modules.order.domain.po;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.time.LocalDateTime;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;
import org.wms.modules.order.domain.enums.OrderStatusEnum;

/**
 * <p>
 * 销售订单表
 * </p>
 *
 * @author 
 * @since 2026-05-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("sales_order")
@ApiModel(value="SalesOrder对象", description="销售订单表")
public class SalesOrder implements Serializable {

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

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createdTime;

    @ApiModelProperty(value = "更新时间")
    private LocalDateTime updatedTime;

    @ApiModelProperty(value = "逻辑删除 0-否 1-是")
    private Integer isDeleted;


}
