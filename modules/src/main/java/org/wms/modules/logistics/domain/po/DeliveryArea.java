package org.wms.modules.logistics.domain.po;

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
 * 配送区域表
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("delivery_area")
@ApiModel(value="DeliveryArea对象", description="配送区域表")
public class DeliveryArea implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "国家代码")
    private String countryCode;

    @ApiModelProperty(value = "国家名称")
    private String countryName;

    @ApiModelProperty(value = "区域名称")
    private String regionName;

    @ApiModelProperty(value = "预计配送天数（最小）")
    private Integer estimatedDaysMin;

    @ApiModelProperty(value = "预计配送天数（最大）")
    private Integer estimatedDaysMax;

    @ApiModelProperty(value = "基础运费")
    private BigDecimal baseFee;

    @ApiModelProperty(value = "包邮门槛")
    private BigDecimal freeShippingThreshold;

    @ApiModelProperty(value = "是否可配送")
    private Integer isAvailable;

    private LocalDateTime createdTime;

    private LocalDateTime updatedTime;


}
