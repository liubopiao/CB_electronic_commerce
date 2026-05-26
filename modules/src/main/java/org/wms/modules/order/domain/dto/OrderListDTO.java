package org.wms.modules.order.domain.dto;

import io.swagger.annotations.ApiModel;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@ApiModel("订单列表DTO（内部人员-列表页）")
public class OrderListDTO {

    private Long id;                    // 订单ID
    private String orderNo;             // 订单编号
    private String externalOrderNo;     // 外部平台订单号
    private String customerName;        // 客户名称
    private String customerPhone;       // 客户电话（脱敏）
    private String orderStatus;         // 订单状态（中文展示）
    private BigDecimal grandTotal;      // 实付金额
    private String currency;            // 货币类型
    private String shippingCountry;     // 收货国家
    private LocalDateTime createdTime;  // 创建时间
    private LocalDateTime paidTime;     // 支付时间

    // 列表页不返回：地址详情、支付信息、备注、税费、汇率等
}
