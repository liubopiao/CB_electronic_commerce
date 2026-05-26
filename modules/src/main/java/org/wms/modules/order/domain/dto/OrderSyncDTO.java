package org.wms.modules.order.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@ApiModel("订单同步请求DTO（平台→ERP）")
public class OrderSyncDTO {

    // ========== 平台提供（必填） ==========
    @ApiModelProperty(value = "外部平台订单号", required = true, example = "ORDER-123456789")
    @NotBlank(message = "外部订单号不能为空")
    private String externalOrderNo;

    @ApiModelProperty(value = "客户姓名", example = "John Smith")
    private String customerName;

    @ApiModelProperty(value = "客户邮箱", example = "john@gmail.com")
    private String customerEmail;

    @ApiModelProperty(value = "客户电话", example = "+1234567890")
    private String customerPhone;

    @ApiModelProperty(value = "订单状态", required = true, example = "PAID")
    @NotBlank(message = "订单状态不能为空")
    private String platformOrderStatus;  // 平台原始状态，ERP 需要映射

    @ApiModelProperty(value = "商品总金额", required = true, example = "299.99")
    @NotNull(message = "商品总金额不能为空")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "优惠金额", example = "20.00")
    private BigDecimal discountAmount;

    @ApiModelProperty(value = "运费", example = "0.00")
    private BigDecimal shippingFee;

    @ApiModelProperty(value = "税费", example = "0.00")
    private BigDecimal taxAmount;

    @ApiModelProperty(value = "实付金额", required = true, example = "279.99")
    @NotNull(message = "实付金额不能为空")
    private BigDecimal grandTotal;

    @ApiModelProperty(value = "货币类型", required = true, example = "USD")
    @NotBlank(message = "货币类型不能为空")
    private String currency;

    // ========== 收货地址 ==========
    @ApiModelProperty(value = "收货国家", required = true, example = "United States")
    @NotBlank(message = "收货国家不能为空")
    private String shippingCountry;

    @ApiModelProperty(value = "收货城市", required = true, example = "Los Angeles")
    @NotBlank(message = "收货城市不能为空")
    private String shippingCity;

    @ApiModelProperty(value = "街道", example = "123 Main St")
    private String street;

    @ApiModelProperty(value = "详细地址", required = true, example = "123 Main St, Apt 4B")
    @NotBlank(message = "详细地址不能为空")
    private String shippingAddress;

    @ApiModelProperty(value = "邮编", required = true, example = "90210")
    @NotBlank(message = "邮编不能为空")
    private String shippingZip;

    // ========== 支付信息 ==========
    @ApiModelProperty(value = "支付方式", example = "PAYPAL")
    private String paymentMethod;

    @ApiModelProperty(value = "支付交易ID", example = "PAYID-1234567890")
    private String paymentTransactionId;

    @ApiModelProperty(value = "支付时间", example = "2025-01-15 10:30:00")
    private LocalDateTime paidTime;

    // ========== 备注 ==========
    @ApiModelProperty(value = "客户备注", example = "Please leave at the door")
    private String customerNote;

    // ========== 订单商品列表 ==========
    @ApiModelProperty(value = "订单商品列表", required = true)
    @NotEmpty(message = "订单商品不能为空")
    private List<OrderItemDTO> orderItems;
}