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
 * 考勤表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("attendance")
@ApiModel(value="Attendance对象", description="考勤表")
public class Attendance implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long employeeId;

    private LocalDate attendanceDate;

    @ApiModelProperty(value = "上班打卡时间")
    private LocalDateTime checkInTime;

    @ApiModelProperty(value = "下班打卡时间")
    private LocalDateTime checkOutTime;

    @ApiModelProperty(value = "工作小时数")
    private BigDecimal workHours;

    @ApiModelProperty(value = "类型：NORMAL正常/OVERTIME加班/ABSENT缺勤/LEAVE请假/BUSINESS_TRAVEL出差")
    private String attendanceType;

    @ApiModelProperty(value = "请假类型：ANNUAL年假/SICK病假/PERSONAL事假")
    private String leaveType;

    @ApiModelProperty(value = "状态：NORMAL/PENDING/LATE/EARLY_LEAVE")
    private String status;

    @ApiModelProperty(value = "备注")
    private String remark;

    private LocalDateTime createdTime;


}
