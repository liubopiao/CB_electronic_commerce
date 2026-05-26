package org.wms.modules.order.domain.po;

import java.math.BigDecimal;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import java.io.Serializable;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.experimental.Accessors;

/**
 * <p>
 * 
 * </p>
 *
 * @author 
 * @since 2026-05-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("head_trip_item")
@ApiModel(value="HeadTripItem对象", description="")
public class HeadTripItem implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "头程单号")
    private String tripOrderNo;

    @ApiModelProperty(value = "SKU编码")
    private String skuCode;

    @ApiModelProperty(value = "商品名称")
    private String productName;

    @ApiModelProperty(value = "计划发货数量")
    private Integer planQuantity;

    @ApiModelProperty(value = "实际发货数量（入库时确认）")
    private Integer actualQuantity;

    @ApiModelProperty(value = "单品重量（kg）")
    private BigDecimal unitWeightKg;

    @ApiModelProperty(value = "单品体积（m³）")
    private BigDecimal unitVolumeM3;

    @ApiModelProperty(value = "分摊的头程运费（元/件）")
    private BigDecimal unitShippingCost;

    @ApiModelProperty(value = "该SKU总头程成本")
    private BigDecimal totalCost;

    @ApiModelProperty(value = "已入库数量")
    private Integer receivedQuantity;

    @ApiModelProperty(value = "破损数量")
    private Integer damagedQuantity;


}
