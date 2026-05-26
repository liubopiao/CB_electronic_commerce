package org.wms.modules.order.domain.po;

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
import org.wms.modules.order.domain.enums.OrderStatusEnum;

/**
 * <p>
 * 订单状态变更日志
 * </p>
 *
 * @author 
 * @since 2026-05-09
 */
@Data
@EqualsAndHashCode(callSuper = false)
@Accessors(chain = true)
@TableName("order_status_log")
@ApiModel(value="OrderStatusLog对象", description="订单状态变更日志")
public class OrderStatusLog implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @ApiModelProperty(value = "订单ID")
    private Long orderId;

    @ApiModelProperty(value = "原状态")
    private OrderStatusEnum fromStatus;

    @ApiModelProperty(value = "新状态")
    private OrderStatusEnum  toStatus;

    @ApiModelProperty(value = "变更原因/备注")
    private String remark;

    @ApiModelProperty(value = "操作人")
    private String operator;

    private LocalDateTime createdTime;


}
