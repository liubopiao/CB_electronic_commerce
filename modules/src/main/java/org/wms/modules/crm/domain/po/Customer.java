package org.wms.modules.crm.domain.po;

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

/**
 * <p>
 * 客户表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("customer")
@ApiModel(value="Customer对象", description="客户表")
public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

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
//
//    @ApiModelProperty(value = "积分")
//    private Integer points;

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

    @ApiModelProperty(value = "最后下单时间")
    private LocalDateTime lastOrderTime;

    @ApiModelProperty(value = "状态 0-禁用 1-启用")
    private Integer status;

    private LocalDateTime createdTime;

    private LocalDateTime updatedTime;


}
