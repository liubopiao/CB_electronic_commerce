package org.wms.modules.crm.domain.po;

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
 * 客户分析统计表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("customer_analysis")
@ApiModel(value="CustomerAnalysis对象", description="客户分析统计表")
public class CustomerAnalysis implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long customerId;

    private LocalDate statDate;

    @ApiModelProperty(value = "最近购买天数")
    private Integer recencyDays;

    @ApiModelProperty(value = "90天内购买次数")
    private Integer frequency90d;

    @ApiModelProperty(value = "90天内消费金额")
    private BigDecimal monetary90d;

    @ApiModelProperty(value = "RFM评分")
    private String rfmScore;

    @ApiModelProperty(value = "偏好品类")
    private String favoriteCategory;

    @ApiModelProperty(value = "平均客单价")
    private BigDecimal avgOrderValue;

    @ApiModelProperty(value = "流失风险：LOW低/MEDIUM中/HIGH高")
    private String churnRisk;

    private LocalDateTime createdTime;


}
