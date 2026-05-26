package org.wms.modules.order.domain.query;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.wms.common.utils.PageQuery;
import org.wms.modules.order.domain.enums.OrderStatusEnum;

import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "订单查询对象", description = "订单分页查询条件")
public class OrderQuery extends PageQuery {

    @ApiModelProperty(value = "订单编号")
    private String orderNo;

    @ApiModelProperty(value = "外部平台订单号")
    private String externalOrderNo;

    @ApiModelProperty(value = "客户ID")
    private Long customerId;

    @ApiModelProperty(value = "客户名称（模糊查询）")
    private String customerName;

    @ApiModelProperty(value = "客户邮箱")
    private String customerEmail;

    @ApiModelProperty(value = "客户电话")
    private String customerPhone;

    @ApiModelProperty(value = "订单状态：PENDING/PAID/PROCESSING/SHIPPED/COMPLETED/CANCELLED/REFUNDED")
    private OrderStatusEnum orderStatus;

    @ApiModelProperty(value = "货币类型", example = "USD")
    private String currency;

    @ApiModelProperty(value = "国家", example = "United States")
    private String shippingCountry;

    @ApiModelProperty(value = "支付方式", example = "PAYPAL")
    private String paymentMethod;

    @ApiModelProperty(value = "创建时间-开始", example = "2025-01-01 00:00:00")
    private LocalDateTime createdTimeStart;

    @ApiModelProperty(value = "创建时间-结束", example = "2025-12-31 23:59:59")
    private LocalDateTime createdTimeEnd;

    @ApiModelProperty(value = "支付时间-开始")
    private LocalDateTime paidTimeStart;

    @ApiModelProperty(value = "支付时间-结束")
    private LocalDateTime paidTimeEnd;

    @ApiModelProperty(value = "逻辑删除", hidden = true)
    private Integer isDeleted = 0;
}
