package org.wms.modules.inventory.domain.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class InventoryVO {
    @ApiModelProperty(value = "SKU ID")
    private Long skuId;

    @ApiModelProperty(value = "现有库存")
    private Integer quantityOnHand;

    @ApiModelProperty(value = "预留库存（已下单未发货）")
    private Integer quantityReserved;

    @ApiModelProperty(value = "可用库存（虚拟列）")
    private Integer quantityAvailable;

    @ApiModelProperty(value = "最低库存预警")
    private Integer minStock;

    @ApiModelProperty(value = "最高库存预警")
    private Integer maxStock;

    @ApiModelProperty(value = "仓库ID")
    private Integer warehouseId;
}
