package org.wms.modules.crm.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.wms.common.utils.PageQuery;
import org.wms.modules.crm.domain.po.CustomerAnalysis;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "客户分析查询对象")
public class CustomerAnalysisQuery extends PageQuery {

    @ApiModelProperty(value = "客户ID")
    private Long customerId;

    @ApiModelProperty(value = "统计日期")
    private LocalDate statDate;

    @ApiModelProperty(value = "最近购买天数范围-最小")
    private Integer minRecencyDays;

    @ApiModelProperty(value = "最近购买天数范围-最大")
    private Integer maxRecencyDays;

    @ApiModelProperty(value = "90天内购买次数-最小")
    private Integer minFrequency90d;

    @ApiModelProperty(value = "90天内购买次数-最大")
    private Integer maxFrequency90d;

    @ApiModelProperty(value = "90天内消费金额-最小")
    private BigDecimal minMonetary90d;

    @ApiModelProperty(value = "90天内消费金额-最大")
    private BigDecimal maxMonetary90d;

    @ApiModelProperty(value = "RFM评分")
    private String rfmScore;

    @ApiModelProperty(value = "偏好品类")
    private String favoriteCategory;

    @ApiModelProperty(value = "平均客单价-最小")
    private BigDecimal minAvgOrderValue;

    @ApiModelProperty(value = "平均客单价-最大")
    private BigDecimal maxAvgOrderValue;

    @ApiModelProperty(value = "流失风险：LOW/MEDIUM/HIGH")
    private String churnRisk;

    @ApiModelProperty(value = "创建开始时间")
    private LocalDateTime startCreatedTime;

    @ApiModelProperty(value = "创建结束时间")
    private LocalDateTime endCreatedTime;

    public LambdaQueryWrapper<CustomerAnalysis> toQueryWrapper() {
        LambdaQueryWrapper<CustomerAnalysis> wrapper = new LambdaQueryWrapper<>();

        wrapper.eq(customerId != null, CustomerAnalysis::getCustomerId, customerId)
                .eq(statDate != null, CustomerAnalysis::getStatDate, statDate)
                .ge(minRecencyDays != null, CustomerAnalysis::getRecencyDays, minRecencyDays)
                .le(maxRecencyDays != null, CustomerAnalysis::getRecencyDays, maxRecencyDays)
                .ge(minFrequency90d != null, CustomerAnalysis::getFrequency90d, minFrequency90d)
                .le(maxFrequency90d != null, CustomerAnalysis::getFrequency90d, maxFrequency90d)
                .ge(minMonetary90d != null, CustomerAnalysis::getMonetary90d, minMonetary90d)
                .le(maxMonetary90d != null, CustomerAnalysis::getMonetary90d, maxMonetary90d)
                .eq(StrUtil.isNotBlank(rfmScore), CustomerAnalysis::getRfmScore, rfmScore)
                .like(StrUtil.isNotBlank(favoriteCategory), CustomerAnalysis::getFavoriteCategory, favoriteCategory)
                .ge(minAvgOrderValue != null, CustomerAnalysis::getAvgOrderValue, minAvgOrderValue)
                .le(maxAvgOrderValue != null, CustomerAnalysis::getAvgOrderValue, maxAvgOrderValue)
                .eq(StrUtil.isNotBlank(churnRisk), CustomerAnalysis::getChurnRisk, churnRisk)
                .ge(startCreatedTime != null, CustomerAnalysis::getCreatedTime, startCreatedTime)
                .le(endCreatedTime != null, CustomerAnalysis::getCreatedTime, endCreatedTime)
                .orderByDesc(CustomerAnalysis::getCreatedTime);

        return wrapper;
    }
}
