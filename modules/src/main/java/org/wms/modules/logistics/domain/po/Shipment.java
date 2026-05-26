package org.wms.modules.logistics.domain.po;

import java.math.BigDecimal;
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

/**
 * <p>
 * 发货单表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("shipment")
@ApiModel(value="Shipment对象", description="发货单表")
public class Shipment implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "发货单号")
    private String shipmentNo;

    @ApiModelProperty(value = "订单ID")
    private Long orderId;

    @ApiModelProperty(value = "订单编号")
    private String orderNo;

    @ApiModelProperty(value = "物流公司：DHL/FEDEX/UPS/USPS/EMS")
    private String carrier;

    @ApiModelProperty(value = "运单号")
    private String trackingNumber;

    @ApiModelProperty(value = "物流跟踪链接")
    private String trackingUrl;

    @ApiModelProperty(value = "发货时间")
    private LocalDateTime shippedTime;

    @ApiModelProperty(value = "预计送达日期")
    private LocalDate estimatedDeliveryDate;

    @ApiModelProperty(value = "实际送达日期")
    private LocalDate actualDeliveryDate;

    @ApiModelProperty(value = "状态：PENDING待发货/SHIPPED已发货/IN_TRANSIT运输中/DELIVERED已送达/DELAYED延迟")
    private String shipmentStatus;

    @ApiModelProperty(value = "实际运费")
    private BigDecimal shippingFee;

    @ApiModelProperty(value = "收货地址")
    private String shippingAddress;

    @ApiModelProperty(value = "备注")
    private String remark;

    private LocalDateTime createdTime;

    private LocalDateTime updatedTime;


}
