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
 * 库存预警记录表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("inventory_alert")
@ApiModel(value="InventoryAlert对象", description="库存预警记录表")
public class InventoryAlert implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long skuId;

    private String skuCode;

    private String productName;

    @ApiModelProperty(value = "预警类型：LOW_STOCK低库存/HIGH_STOCK高库存/EXPIRY即将过期")
    private String alertType;

    @ApiModelProperty(value = "当前数量")
    private Integer currentQuantity;

    @ApiModelProperty(value = "阈值")
    private Integer thresholdValue;

    @ApiModelProperty(value = "状态：PENDING待处理/PROCESSED已处理")
    private String status;

    @ApiModelProperty(value = "处理时间")
    private LocalDateTime processedTime;

    @ApiModelProperty(value = "处理人")
    private String processedBy;

    @ApiModelProperty(value = "处理备注")
    private String remark;

    private LocalDateTime createdTime;


}
