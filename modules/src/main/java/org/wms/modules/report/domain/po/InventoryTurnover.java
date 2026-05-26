package org.wms.modules.report.domain.po;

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
 * 库存周转率表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("inventory_turnover")
@ApiModel(value="InventoryTurnover对象", description="库存周转率表")
public class InventoryTurnover implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long skuId;

    private String skuCode;

    private String productName;

    @ApiModelProperty(value = "年份")
    private Integer periodYear;

    @ApiModelProperty(value = "月份")
    private Integer periodMonth;

    @ApiModelProperty(value = "期初库存")
    private Integer beginningInventory;

    @ApiModelProperty(value = "期末库存")
    private Integer endingInventory;

    @ApiModelProperty(value = "平均库存")
    private BigDecimal avgInventory;

    @ApiModelProperty(value = "月销量")
    private Integer soldQuantity;

    @ApiModelProperty(value = "周转率")
    private BigDecimal turnoverRate;

    @ApiModelProperty(value = "库存天数")
    private BigDecimal daysInventory;

    private LocalDateTime createdTime;


}
