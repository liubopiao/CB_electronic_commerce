package org.wms.modules.hrm.domain.po;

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
 * 薪资表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("salary")
@ApiModel(value="Salary对象", description="薪资表")
public class Salary implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long employeeId;

    private String employeeNo;

    private String employeeName;

    @ApiModelProperty(value = "年份")
    private Integer salaryYear;

    @ApiModelProperty(value = "月份")
    private Integer salaryMonth;

    @ApiModelProperty(value = "基本工资")
    private BigDecimal baseSalary;

    @ApiModelProperty(value = "加班费")
    private BigDecimal overtimePay;

    @ApiModelProperty(value = "奖金")
    private BigDecimal bonus;

    @ApiModelProperty(value = "提成")
    private BigDecimal commission;

    @ApiModelProperty(value = "津贴")
    private BigDecimal allowance;

    @ApiModelProperty(value = "总收入")
    private BigDecimal totalIncome;

    @ApiModelProperty(value = "个税")
    private BigDecimal taxDeduction;

    @ApiModelProperty(value = "社保")
    private BigDecimal socialSecurity;

    @ApiModelProperty(value = "公积金")
    private BigDecimal housingFund;

    @ApiModelProperty(value = "缺勤扣款")
    private BigDecimal absenceDeduction;

    @ApiModelProperty(value = "总扣除")
    private BigDecimal totalDeduction;

    @ApiModelProperty(value = "实发工资")
    private BigDecimal netPay;

    @ApiModelProperty(value = "发放状态：PENDING待发/PAID已发")
    private String paymentStatus;

    @ApiModelProperty(value = "发放日期")
    private LocalDate paymentDate;

    private LocalDateTime createdTime;


}
