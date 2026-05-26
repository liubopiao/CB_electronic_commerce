package org.wms.modules.inventory.domain.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class InventoryDTO {
    @ApiModelProperty(value = "SKU ID")
    private Long skuId;

    @ApiModelProperty(value = "SKU编码")
    private String skuCode;

    @ApiModelProperty(value = "现有库存")
    private Integer quantityOnHand;

//    虚拟列，不参与 INSERT/UPDATE
//    @ApiModelProperty(value = "可用库存（虚拟列）")
//    private Integer quantityAvailable;

    @ApiModelProperty(value = "最低库存预警")
    private Integer minStock;

    @ApiModelProperty(value = "最高库存预警")
    private Integer maxStock;

    @ApiModelProperty(value = "仓库ID")
    private Integer warehouseId;

    @ApiModelProperty(value = "变动之后的数量")
    private Integer afterQuantity;

    @ApiModelProperty(value = "类型：PURCHASE_IN采购入库/SALE_OUT销售出库/RETURN_IN退货入库/RETURN_OUT退货出库/ADJUST调整/TRANSFER_IN调入/TRANSFER_OUT调出")
    private String transactionType;

    @ApiModelProperty(value = "关联类型：PURCHASE_ORDER/SALES_ORDER/TRANSFER")
    private String referenceType;

}
