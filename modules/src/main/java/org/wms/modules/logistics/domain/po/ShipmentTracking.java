package org.wms.modules.logistics.domain.po;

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
 * 物流轨迹表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("shipment_tracking")
@ApiModel(value="ShipmentTracking对象", description="物流轨迹表")
public class ShipmentTracking implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long shipmentId;

    private String trackingNumber;

    @ApiModelProperty(value = "状态码")
    private String statusCode;

    @ApiModelProperty(value = "状态描述")
    private String statusDescription;

    @ApiModelProperty(value = "当前位置")
    private String location;

    @ApiModelProperty(value = "事件时间")
    private LocalDateTime eventTime;

    @ApiModelProperty(value = "原始JSON数据（API返回）")
    private String rawData;

    private LocalDateTime createdTime;


}
