package org.wms.modules.hrm.domain.po;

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
 * 绩效考核表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("performance")
@ApiModel(value="Performance对象", description="绩效考核表")
public class Performance implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long employeeId;

    @ApiModelProperty(value = "考核年份")
    private Integer reviewYear;

    @ApiModelProperty(value = "考核季度 1-2-3-4")
    private Integer reviewQuarter;

    @ApiModelProperty(value = "工作质量 0-10")
    private BigDecimal workQuality;

    @ApiModelProperty(value = "工作效率 0-10")
    private BigDecimal workEfficiency;

    @ApiModelProperty(value = "团队协作 0-10")
    private BigDecimal teamwork;

    @ApiModelProperty(value = "出勤率 0-10")
    private BigDecimal attendanceRate;

    @ApiModelProperty(value = "总分")
    private BigDecimal totalScore;

    @ApiModelProperty(value = "等级：A/B/C/D")
    private String grade;

    @ApiModelProperty(value = "考核人ID")
    private Long reviewerId;

    @ApiModelProperty(value = "评语")
    private String reviewComment;

    private LocalDateTime createdTime;


}
