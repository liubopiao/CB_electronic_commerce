package org.wms.modules.order.domain.po;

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
 * 
 * </p>
 *
 * @author 
 * @since 2026-05-20
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("head_trip_order")
@ApiModel(value="HeadTripOrder对象", description="")
public class HeadTripOrder implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "头程单号（唯一）")
    private String tripOrderNo;

    @ApiModelProperty(value = "类型：SEA海运/AIR空运/LAND陆运")
    private String tripType;

    @ApiModelProperty(value = "承运商（马士基/菜鸟/德铁）")
    private String carrier;

    @ApiModelProperty(value = "船次/航班号")
    private String voyageNo;

    @ApiModelProperty(value = "集装箱号（海运必填）")
    private String containerNo;

    @ApiModelProperty(value = "离港时间（船开走/飞机起飞）")
    private LocalDateTime departureTime;

    @ApiModelProperty(value = "预计到达时间（ETA）")
    private LocalDateTime estimatedArrivalTime;

    @ApiModelProperty(value = "实际到达时间")
    private LocalDateTime actualArrivalTime;

    @ApiModelProperty(value = "发出仓库ID（国内仓）")
    private Long fromWarehouseId;

    @ApiModelProperty(value = "目标仓库ID（海外仓）")
    private Long toWarehouseId;

    @ApiModelProperty(value = "总SKU种类数")
    private Integer totalSkuCount;

    @ApiModelProperty(value = "总件数")
    private Integer totalQuantity;

    @ApiModelProperty(value = "总重量（kg）")
    private BigDecimal totalWeightKg;

    @ApiModelProperty(value = "总体积（m³）")
    private BigDecimal totalVolumeM3;

    @ApiModelProperty(value = "头程运费")
    private BigDecimal shippingFee;

    @ApiModelProperty(value = "清关费用")
    private BigDecimal customsFee;

    @ApiModelProperty(value = "保险费")
    private BigDecimal insuranceFee;

    @ApiModelProperty(value = "总成本（运费+清关+保险）")
    private BigDecimal totalCost;

    @ApiModelProperty(value = "清关行")
    private String customsBroker;

    @ApiModelProperty(value = "报关单号")
    private String declarationNo;

    @ApiModelProperty(value = "清关状态：PENDING/ING/DONE/FAILED")
    private String customsStatus;

    @ApiModelProperty(value = "头程状态：PENDING/COLLECTING/SHIPPED/IN_TRANSIT/CUSTOMS/ARRIVED/STORAGE/DONE")
    private String tripStatus;

    @ApiModelProperty(value = "关联的采购单ID列表（JSON数组）")
    private String purchaseOrderIds;

    @ApiModelProperty(value = "备注")
    private String remark;

    private String createdBy;

    private LocalDateTime createdTime;

    private String updatedBy;

    private LocalDateTime updatedTime;


}
