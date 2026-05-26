package org.wms.modules.inventory.domain.query;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.wms.common.utils.PageQuery;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value = "SKU查询对象", description = "用于分页查询SKU")
public class SkuQuery extends PageQuery {

    @ApiModelProperty(value = "SKU编码（模糊查询）")
    private String skuCode;

    @ApiModelProperty(value = "商品名称（模糊查询）")
    private String productName;

    @ApiModelProperty(value = "分类ID")
    private Long categoryId;

    @ApiModelProperty(value = "品牌")
    private String brand;

    @ApiModelProperty(value = "状态 0-下架 1-上架")
    private Integer status;

    @ApiModelProperty(value = "最低价格")
    private BigDecimal minPrice;

    @ApiModelProperty(value = "最高价格")
    private BigDecimal maxPrice;

    @ApiModelProperty(value = "开始时间")
    private LocalDateTime startTime;

    @ApiModelProperty(value = "结束时间")
    private LocalDateTime endTime;
}