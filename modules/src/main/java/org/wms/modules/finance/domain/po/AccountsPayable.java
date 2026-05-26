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
 * 应付账款表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("accounts_payable")
@ApiModel(value="AccountsPayable对象", description="应付账款表")
public class AccountsPayable implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "应付账单号")
    private String apNo;

    @ApiModelProperty(value = "关联采购订单ID")
    private Long purchaseOrderId;

    @ApiModelProperty(value = "采购订单号")
    private String poNo;

    @ApiModelProperty(value = "供应商ID")
    private Long supplierId;

    @ApiModelProperty(value = "供应商名称")
    private String supplierName;

    @ApiModelProperty(value = "应付金额")
    private BigDecimal amount;

    @ApiModelProperty(value = "已付金额")
    private BigDecimal paidAmount;

    @ApiModelProperty(value = "未付金额")
    private BigDecimal remainingAmount;

    @ApiModelProperty(value = "状态：UNPAID未付/PARTIAL部分付款/PAID已付")
    private String status;

    @ApiModelProperty(value = "付款到期日")
    private LocalDate dueDate;

    @ApiModelProperty(value = "付清时间")
    private LocalDateTime paidTime;

    @ApiModelProperty(value = "备注")
    private String remark;

    private LocalDateTime createdTime;


}
