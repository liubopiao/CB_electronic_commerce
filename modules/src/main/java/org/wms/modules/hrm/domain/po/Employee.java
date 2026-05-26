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
 * 员工表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("employee")
@ApiModel(value="Employee对象", description="员工表")
public class Employee implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "员工编号")
    private String employeeNo;

    @ApiModelProperty(value = "名")
    private String firstName;

    @ApiModelProperty(value = "姓")
    private String lastName;

    @ApiModelProperty(value = "邮箱")
    private String email;

    @ApiModelProperty(value = "电话")
    private String phone;

    @ApiModelProperty(value = "性别")
    private String gender;

    @ApiModelProperty(value = "出生日期")
    private LocalDate birthDate;

    @ApiModelProperty(value = "部门：SALES销售/OPERATIONS运营/CUSTOMER_SERVICE客服/WAREHOUSE仓储/FINANCE财务/HR人力资源")
    private String department;

    @ApiModelProperty(value = "职位")
    private String position;

    @ApiModelProperty(value = "上级ID")
    private Long supervisorId;

    @ApiModelProperty(value = "入职日期")
    private LocalDate hireDate;

    @ApiModelProperty(value = "状态：ACTIVE在职/ON_LEAVE休假/RESIGNED离职")
    private String employmentStatus;

    @ApiModelProperty(value = "离职日期")
    private LocalDate resignationDate;

    @ApiModelProperty(value = "基本工资")
    private BigDecimal baseSalary;

    @ApiModelProperty(value = "银行卡号")
    private String bankAccount;

    private LocalDateTime createdTime;

    private LocalDateTime updatedTime;


}
