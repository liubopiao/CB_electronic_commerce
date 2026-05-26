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
 * 应收账款表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("accounts_receivable")
@ApiModel(value="AccountsReceivable对象", description="应收账款表")
public class AccountsReceivable implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "应收账单号")
    private String arNo;

    @ApiModelProperty(value = "关联订单ID")
    private Long orderId;

    @ApiModelProperty(value = "订单编号")
    private String orderNo;

    @ApiModelProperty(value = "客户ID")
    private Long customerId;

    @ApiModelProperty(value = "客户名称")
    private String customerName;

    @ApiModelProperty(value = "应收金额")
    private BigDecimal amount;

    @ApiModelProperty(value = "已收金额")
    private BigDecimal paidAmount;

    @ApiModelProperty(value = "剩余金额")
    private BigDecimal remainingAmount;

    @ApiModelProperty(value = "状态：UNPAID未付/PARTIAL部分付款/PAID已付/BAD_DEBT坏账")
    private String status;

    @ApiModelProperty(value = "到期日")
    private LocalDate dueDate;

    @ApiModelProperty(value = "付清时间")
    private LocalDateTime paidTime;

    @ApiModelProperty(value = "备注")
    private String remark;

    private LocalDateTime createdTime;


}
