package org.wms.modules.inventory.domain.po;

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
 * SKU主表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("sku")
@ApiModel(value="Sku对象", description="SKU主表")
public class Sku implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "SKU ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "SKU编码")
    private String skuCode;

    @ApiModelProperty(value = "商品名称")
    private String productName;

    @ApiModelProperty(value = "英文名称（用于翻译）")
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

    private LocalDateTime createdTime;

    private LocalDateTime updatedTime;


}
