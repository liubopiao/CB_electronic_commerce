package org.wms.modules.order.domain.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

@ApiModel(description = "订单状态枚举")
public enum OrderStatusEnum {

    PENDING("待付款"),
    PAID("已付款"),
    PROCESSING("处理中"),
    SHIPPED("已发货"),
    DELIVERED("已签收"),
    COMPLETED("已完成"),
    CANCELLED("已取消"),
    REFUNDED("已退款");

    @EnumValue
    private final String description;

    OrderStatusEnum(String description) {
        this.description = description;
    }

    @ApiModelProperty(value = "状态描述")
    public String getDescription() {
        return description;
    }

    /**
     * 根据描述获取枚举
     */
    public static OrderStatusEnum fromDescription(String description) {
        for (OrderStatusEnum status : values()) {
            if (status.getDescription().equals(description)) {
                return status;
            }
        }
        return null;
    }
//
//    @Override
//    public String toString() {
//        return this.name();
//    }
}
