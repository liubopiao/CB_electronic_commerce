package org.wms.modules.report.domain.po;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import java.time.LocalDate;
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
 * 销售日报表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("sales_daily_report")
@ApiModel(value="SalesDailyReport对象", description="销售日报表")
public class SalesDailyReport implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "报表日期")
    private LocalDate reportDate;

    @ApiModelProperty(value = "订单数量")
    private Integer orderCount;

    @ApiModelProperty(value = "订单总额")
    private BigDecimal orderTotal;

    @ApiModelProperty(value = "平均客单价")
    private BigDecimal avgOrderValue;

    @ApiModelProperty(value = "新增客户数")
    private Integer newCustomerCount;

    @ApiModelProperty(value = "复购率%")
    private BigDecimal returningCustomerRate;

    @ApiModelProperty(value = "销售商品数量")
    private Integer itemsSold;

    @ApiModelProperty(value = "畅销SKU")
    private String topSellingSku;

    @ApiModelProperty(value = "退款订单数")
    private Integer refundCount;

    @ApiModelProperty(value = "退款金额")
    private BigDecimal refundAmount;

    @ApiModelProperty(value = "收入")
    private BigDecimal revenue;

    @ApiModelProperty(value = "利润")
    private BigDecimal profit;

    private LocalDateTime createdTime;


}
