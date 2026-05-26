package org.wms.modules.purchase.domain.po;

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
 * 采购订单表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("purchase_order")
@ApiModel(value="PurchaseOrder对象", description="采购订单表")
public class PurchaseOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "采购订单号")
    private String poNo;

    @ApiModelProperty(value = "供应商ID")
    private Long supplierId;

    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @ApiModelProperty(value = "来源类型：SALES_ORDER销售订单/REPLENISHMENT补货")
    private String sourceOrderType;

    @ApiModelProperty(value = "来源订单ID")
    private Long sourceOrderId;

    @ApiModelProperty(value = "状态：DRAFT草稿/SUBMITTED已提交/CONFIRMED已确认/SHIPPED已发货/RECEIVED已收货/CANCELLED已取消")
    private String poStatus;

    @ApiModelProperty(value = "采购总金额")
    private BigDecimal totalAmount;

    @ApiModelProperty(value = "税额")
    private BigDecimal taxAmount;

    @ApiModelProperty(value = "运费")
    private BigDecimal shippingFee;

    @ApiModelProperty(value = "应付总额")
    private BigDecimal grandTotal;

    @ApiModelProperty(value = "预计到货日期")
    private LocalDate expectedDate;

    @ApiModelProperty(value = "实际收货日期")
    private LocalDate actualReceiveDate;

    @ApiModelProperty(value = "创建人")
    private String createdBy;

    private LocalDateTime createdTime;

    @ApiModelProperty(value = "审批人")
    private String approvedBy;

    @ApiModelProperty(value = "审批时间")
    private LocalDateTime approvedTime;

    private LocalDateTime updatedTime;


}
