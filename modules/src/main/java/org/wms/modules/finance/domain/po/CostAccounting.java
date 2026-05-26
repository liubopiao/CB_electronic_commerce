package org.wms.modules.finance.domain.po;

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
 * 成本核算表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("cost_accounting")
@ApiModel(value="CostAccounting对象", description="成本核算表")
public class CostAccounting implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "订单ID")
    private Long orderId;

    private String orderNo;

    @ApiModelProperty(value = "商品成本")
    private BigDecimal productCost;

    @ApiModelProperty(value = "物流成本")
    private BigDecimal shippingCost;

    @ApiModelProperty(value = "平台佣金")
    private BigDecimal platformFee;

    @ApiModelProperty(value = "支付手续费")
    private BigDecimal paymentFee;

    @ApiModelProperty(value = "推广费用")
    private BigDecimal promotionCost;

    @ApiModelProperty(value = "税费")
    private BigDecimal taxCost;

    @ApiModelProperty(value = "其他成本")
    private BigDecimal otherCost;

    @ApiModelProperty(value = "总成本")
    private BigDecimal totalCost;

    @ApiModelProperty(value = "订单收入")
    private BigDecimal revenue;

    @ApiModelProperty(value = "利润")
    private BigDecimal profit;

    @ApiModelProperty(value = "利润率%")
    private BigDecimal profitMargin;

    @ApiModelProperty(value = "核算期间")
    private LocalDate accountingPeriod;

    private LocalDateTime createdTime;


}
