package org.wms.modules.crm.domain.query;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.wms.modules.order.domain.query.OrderQuery;

import java.math.BigDecimal;
import java.time.LocalDateTime;
@ApiModel
@Data
public class CustomerQuery extends OrderQuery {
    @ApiModelProperty(value = "客户编号")
    private String customerNo;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "电话")
    private String phone;

    @ApiModelProperty(value = "名")
    private String firstName;

    @ApiModelProperty(value = "姓")
    private String lastName;

    @ApiModelProperty(value = "来源平台：SHOPIFY/AMAZON/ALIEXPRESS/独立站")
    private String platform;

    @ApiModelProperty(value = "平台客户ID")
    private String platformCustomerId;

    @ApiModelProperty(value = "客户等级：REGULAR普通/SILVER白银/GOLD黄金/PLATINUM铂金/VIP")
    private String grade;

    @ApiModelProperty(value = "积分")
    private Integer points;

    @ApiModelProperty(value = "国家")
    private String country;

    @ApiModelProperty(value = "城市")
    private String city;

    @ApiModelProperty(value = "详细地址")
    private String address;

    @ApiModelProperty(value = "累计订单数")
    private Integer totalOrders;

    @ApiModelProperty(value = "累计消费金额")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "状态 0-禁用 1-启用")
    private Integer status;

    @ApiModelProperty(value = "最小累计订单数")
    private Integer minTotalOrders;

    @ApiModelProperty(value = "最大累计订单数")
    private Integer maxTotalOrders;

    @ApiModelProperty(value = "最小累计消费金额")
    private BigDecimal minTotalAmount;

    @ApiModelProperty(value = "最大累计消费金额")
    private BigDecimal maxTotalAmount;

    @ApiModelProperty(value = "最后下单开始时间")
    private LocalDateTime startLastOrderTime;

    @ApiModelProperty(value = "最后下单结束时间")
    private LocalDateTime endLastOrderTime;

    @ApiModelProperty(value = "关键词搜索")
    private String keyword;

}
