package org.wms.modules.order.controller;


import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.bean.copier.CopyOptions;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.wms.common.result.SyncResult;
import org.wms.common.utils.PageDTO;
import org.wms.modules.order.domain.dto.OrderSyncDTO;
import org.wms.modules.order.domain.dto.OrderUpdateDTO;
import org.wms.modules.order.domain.dto.OrderUpdateRequest;
import org.wms.modules.order.domain.dto.SalesOrderDTO;
import org.wms.modules.order.domain.enums.OrderStatusEnum;
import org.wms.modules.order.domain.po.SalesOrder;
import org.wms.modules.order.domain.query.OrderQuery;
import org.wms.modules.order.domain.vo.SalesOrderVO;
import org.wms.modules.order.service.ISalesOrderService;
import org.wms.system.domain.po.User;

/**
 * <p>
 * 销售订单表 前端控制器
 * </p>
 *
 * @author 
 * @since 2026-05-09
 */
@RestController
@RequestMapping("/sales-order")
@RequiredArgsConstructor
public class SalesOrderController {
    // ✅ 创建订单（同时创建 order_item）
    public final ISalesOrderService iSalesOrderService;
    @PostMapping("/add")
    public void addOrder(@RequestBody OrderSyncDTO orderSyncDTO){
        iSalesOrderService.saveOrder(orderSyncDTO);
    }

    // ✅ 查询订单（同时返回 order_item）-内部人员
    @GetMapping("/{id}")
    public SalesOrderVO getOrder(@PathVariable("id") Long id){
        //商家查询返回SalesOrderVO，买家查询返回SalesOrderDetailVO
        return iSalesOrderService.getOrderWithItems(id);
    }

    // ✅ 更新订单（只更新订单主表）-内部人员发送请求

    @PutMapping("/{id}")
    public void updateOrder(@PathVariable Long id, @RequestBody OrderUpdateDTO orderUpdateDTO) {
        iSalesOrderService.updateOrderById(id,orderUpdateDTO);
    }
    // ✅ 更新订单（只更新订单主表）-客户更改，电商平台发送请求


    // ✅ 删除订单（逻辑删除）
    @DeleteMapping("/{id}")
    public void deleteOrder(@PathVariable("id") Long id){
        iSalesOrderService.removeOrderById(id);
    }

    // ✅ 列表查询-复杂查询 -内部人员
    @GetMapping("/list")
    public PageDTO<SalesOrderVO> PageQueryOrder(OrderQuery orderQuery){
        return iSalesOrderService.pageQueryOrder(orderQuery);
    }
    @PutMapping("/orders/{id}/status")
    public void updateOrderStatus(@PathVariable Long id,
                                  @RequestParam OrderStatusEnum status) {
        // 1. 先查询订单是否存在
        SalesOrder order = iSalesOrderService.getById(id);
        if (order != null) {
            // 2. 修改状态
            order.setOrderStatus(status);
            // 3. 更新到数据库
            iSalesOrderService.updateById(order);
        }
    }

    //客户下单到收货的全过程：
    //更新订单状态：支付/发货/退款

    //1.客户下单后，更新订单状态：待付款
    //1.1电商平台同步订单（未付款）

    //2.客户向支付平台发起支付请求，支付平台同步支付结果，更新订单状态：已付款/已取消
    //2.1电商平台同步支付结果

    //3.进入发货流程，更新订单状态：处理中
    //3.1向物流申请物流面单
    //3.2接收物流的面单+运单号
    //3.3通知仓库发货
    //3.4通知物流揽收
    //3.5物流发送确认揽收通知

    //4.物流公司同步发货信息后，更新订单状态：已发货
    //4.1同步状态会电商平台，平台发送通知给客户

    //5.包裹被送到客户、驿站或快递柜后，更新订单状态：已签收
    //5.1客户、驿站或快递柜签收后，物流公司发送“签收”通知

    //6.客户在设备上点击“确认收到”后，更新订单状态：已完成
    //6.1客户确认收货后，电商平台发送“确认”通知

    //7.其他：
    //7.1货物因某些原因取消，更新订单状态：已取消
    //7.2轨迹查询：ERP 定时调用物流 API，获取运输轨迹
    //7.3库存不足时，向供应商发送采购通知
    //7.4接收供应商“确认采购”通知
    //7.5对接翻译
    //7.6内部人员查询订单
    //7.7内部人员查询订单-列表/复杂
    //7.8更新订单状态
    //7.9更新订单-客户
    //7.10更新订单-内部人员
    //7.11从电商平台拉取订单数据
    //7.12从电商平台拉取商品信息
    //7.13将系统内的库存数据推送到电商平台
    //7.14计算订单总金额

    //统一回调入口:
    //物流相关的回调（面单、揽收、签收）可统一用一个入口，通过 event_type 区分
    //定时任务代替主动查询:
    //物流轨迹查询可用定时任务 + Webhook 替代，减少主动调用
    //除此之外，每个小点都要实现一个接口，共17个

    //平台状态 → ERP 状态映射


}