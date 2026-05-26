package org.wms.modules.order.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel("客户更新订单请求")
public class OrderUpdateRequest {

    @ApiModelProperty("收货国家")
    private String shippingCountry;

    @ApiModelProperty("收货城市")
    private String shippingCity;

    @ApiModelProperty("街道")
    private String street;

    @ApiModelProperty("详细地址")
    private String shippingAddress;

    @ApiModelProperty("邮编")
    private String shippingZip;

    @ApiModelProperty("客户备注")
    private String customerNote;
}