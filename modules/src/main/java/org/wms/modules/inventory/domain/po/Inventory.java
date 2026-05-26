package org.wms.modules.inventory.domain.po;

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
import org.wms.common.utils.PageQuery;

import javax.validation.groups.Default;

/**
 * <p>
 * 库存表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("inventory")
@ApiModel(value="Inventory对象", description="库存表")
public class Inventory implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "SKU ID")
    private Long skuId;

    @ApiModelProperty(value = "SKU编码")
    private String skuCode;

    @ApiModelProperty(value = "现有库存")
    private Integer quantityOnHand;

    @ApiModelProperty(value = "预留库存（已下单未发货）")
    private Integer quantityReserved;

//    虚拟列，不参与 INSERT/UPDATE
    @ApiModelProperty(value = "可用库存（虚拟列）")
    private Integer quantityAvailable;

    @ApiModelProperty(value = "最低库存预警")
    private Integer minStock;

    @ApiModelProperty(value = "最高库存预警")
    private Integer maxStock;

    @ApiModelProperty(value = "仓库ID")
    private Integer warehouseId;

    @ApiModelProperty(value = "货位编码")
    private String locationCode;

    @ApiModelProperty(value = "批次号")
    private String batchNo;

    @ApiModelProperty(value = "过期日期")
    private LocalDate expiryDate;

    private LocalDateTime lastUpdatedTime;
}
