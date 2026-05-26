package org.wms.modules.order.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@ApiModel("订单更新请求DTO（内部人员用）")
public class OrderUpdateDTO {

    // ========== 必填字段 ==========
    @ApiModelProperty(value = "订单ID", required = true, example = "1001")
    @NotNull(message = "订单ID不能为空")
    private Long id;

    // ========== 收货信息（可改） ==========
    @ApiModelProperty(value = "收货国家")
    private String shippingCountry;

    @ApiModelProperty(value = "收货城市")
    private String shippingCity;

    @ApiModelProperty(value = "街道")
    private String street;

    @ApiModelProperty(value = "详细地址")
    private String shippingAddress;

    @ApiModelProperty(value = "邮编")
    private String shippingZip;

    // ========== 客户信息（可改） ==========
    @ApiModelProperty(value = "客户姓名")
    private String customerName;

    @ApiModelProperty(value = "客户电话")
    private String customerPhone;

    @ApiModelProperty(value = "客户邮箱")
    private String customerEmail;

    // ========== 备注（可改） ==========
    @ApiModelProperty(value = "客户备注")
    private String customerNote;

    @ApiModelProperty(value = "管理员备注")
    private String adminNote;

    // ========== 金额调整（需要权限，谨慎操作） ==========
    @ApiModelProperty(value = "优惠金额（需权限）")
    private BigDecimal discountAmount;

    @ApiModelProperty(value = "运费（需权限）")
    private BigDecimal shippingFee;
}
