package org.wms.modules.inventory.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ApiModel(value = "SKU视图对象", description = "用于返回SKU信息")
public class SkuVO {

    @ApiModelProperty(value = "SKU ID")
    private Long id;

    @ApiModelProperty(value = "SKU编码")
    private String skuCode;

    @ApiModelProperty(value = "商品名称")
    private String productName;

    @ApiModelProperty(value = "英文名称")
    private String productNameEn;

    @ApiModelProperty(value = "分类ID")
    private Long categoryId;

    @ApiModelProperty(value = "分类名称")
    private String categoryName;

    @ApiModelProperty(value = "品牌")
    private String brand;

    @ApiModelProperty(value = "型号")
    private String model;

    @ApiModelProperty(value = "颜色")
    private String color;

    @ApiModelProperty(value = "尺寸")
    private String size;

    @ApiModelProperty(value = "重量(kg)")
    private BigDecimal weight;

    @ApiModelProperty(value = "默认供应商ID")
    private Long supplierId;

    @ApiModelProperty(value = "采购价")
    private BigDecimal purchasePrice;

    @ApiModelProperty(value = "销售价")
    private BigDecimal salePrice;

    @ApiModelProperty(value = "建议零售价")
    private BigDecimal msrp;

    @ApiModelProperty(value = "主图")
    private String mainImage;

    @ApiModelProperty(value = "多图片JSON数组")
    private String images;

    @ApiModelProperty(value = "状态 0-下架 1-上架")
    private Integer status;

    @ApiModelProperty(value = "状态描述")
    private String statusDesc;

    @ApiModelProperty(value = "创建时间")
    private LocalDateTime createdTime;

    @ApiModelProperty(value = "更新时间")
    private LocalDateTime updatedTime;
}