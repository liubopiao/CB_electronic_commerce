package org.wms.modules.purchase.domain.query;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.wms.common.utils.PageQuery;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ApiModel("供应商查询条件")
public class SuppilerQuery extends PageQuery {
    // 精确匹配
    @ApiModelProperty("供应商编号")
    private String supplierNo;

    @ApiModelProperty("供应商名称（精确）")
    private String supplierNameExact;

    @ApiModelProperty("联系电话")
    private String contactPhone;

    @ApiModelProperty("合作状态")
    private String cooperationStatus;

    @ApiModelProperty("付款条件")
    private String paymentTerms;

    @ApiModelProperty("国家")
    private String country;

    // 模糊匹配
    @ApiModelProperty("供应商名称（模糊）")
    private String supplierName;

    @ApiModelProperty("联系人")
    private String contactPerson;

    @ApiModelProperty("联系邮箱")
    private String contactEmail;

    @ApiModelProperty("地址")
    private String address;

    // 范围查询
    @ApiModelProperty("最低评分")
    private BigDecimal minRating;

    @ApiModelProperty("最高评分")
    private BigDecimal maxRating;

    @ApiModelProperty("注册开始时间")
    private LocalDateTime startTime;

    @ApiModelProperty("注册结束时间")
    private LocalDateTime endTime;

}
