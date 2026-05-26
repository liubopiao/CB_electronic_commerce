package org.wms.modules.inventory.domain.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@ApiModel(value = "SKU数据传输对象", description = "用于新增/修改SKU")
public class SkuDTO {

    @ApiModelProperty(value = "SKU编码")
    @NotBlank(message = "SKU编码不能为空")
    private String skuCode;

    @ApiModelProperty(value = "商品名称")
    @NotBlank(message = "商品名称不能为空")
    private String productName;

    @ApiModelProperty(value = "英文名称")
    private String productNameEn;

    @ApiModelProperty(value = "分类ID")
    @NotNull(message = "分类ID不能为空")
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
    @NotNull(message = "销售价不能为空")
    private BigDecimal salePrice;

    @ApiModelProperty(value = "建议零售价")
    private BigDecimal msrp;

    @ApiModelProperty(value = "主图")
    private String mainImage;

    @ApiModelProperty(value = "多图片JSON数组")
    private String images;

    @ApiModelProperty(value = "状态 0-下架 1-上架")
    private Integer status;
}