package org.wms.modules.inventory.domain.po;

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
 * 库存流水表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("inventory_transaction")
@ApiModel(value="InventoryTransaction对象", description="库存流水表")
public class InventoryTransaction implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long skuId;

    private String skuCode;

    @ApiModelProperty(value = "类型：PURCHASE_IN采购入库/SALE_OUT销售出库/RETURN_IN退货入库/RETURN_OUT退货出库/ADJUST调整/TRANSFER_IN调入/TRANSFER_OUT调出")
    private String transactionType;

    @ApiModelProperty(value = "变动数量（正数入库/负数出库）")
    private Integer changeQuantity;

    @ApiModelProperty(value = "变动前数量")
    private Integer beforeQuantity;

    @ApiModelProperty(value = "变动后数量")
    private Integer afterQuantity;

    @ApiModelProperty(value = "关联类型：PURCHASE_ORDER/SALES_ORDER/TRANSFER/INVENTORY_DELETE")
    private String referenceType;

    @ApiModelProperty(value = "关联单据ID")
    private Long referenceId;

    @ApiModelProperty(value = "备注")
    private String remark;

    @ApiModelProperty(value = "操作人")
    private String operator;

    private LocalDateTime createdTime;
}
