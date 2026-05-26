package org.wms.modules.crm.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.toolkit.Db;
import org.springframework.transaction.annotation.Transactional;
import org.wms.common.utils.PageDTO;
import org.wms.modules.crm.domain.po.Customer;
import org.wms.modules.crm.domain.query.CustomerQuery;
import org.wms.modules.crm.mapper.CustomerMapper;
import org.wms.modules.crm.service.ICustomerService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.wms.modules.order.domain.po.SalesOrder;
import org.wms.modules.order.domain.vo.SalesOrderVO;

/**
 * <p>
 * 客户表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements ICustomerService {

    @Override
    public PageDTO<Customer> pageQueryCustomer(CustomerQuery customerQuery) {
        Page<Customer> page = customerQuery.toMpPage();
        // 2. 构建查询条件
        String orderNo = customerQuery.getOrderNo();
        // 3. 分页查询
        Page<Customer> p = lambdaQuery()
                // ========== 基本信息查询 ==========
                .eq(StrUtil.isNotBlank(customerQuery.getCustomerNo()),
                        Customer::getCustomerNo, customerQuery.getCustomerNo())
                .like(StrUtil.isNotBlank(customerQuery.getEmail()),
                        Customer::getEmail, customerQuery.getEmail())
                .like(StrUtil.isNotBlank(customerQuery.getPhone()),
                        Customer::getPhone, customerQuery.getPhone())
                .like(StrUtil.isNotBlank(customerQuery.getFirstName()),
                        Customer::getFirstName, customerQuery.getFirstName())
                .like(StrUtil.isNotBlank(customerQuery.getLastName()),
                        Customer::getLastName, customerQuery.getLastName())

                // ========== 平台相关查询 ==========
                .eq(StrUtil.isNotBlank(customerQuery.getPlatform()),
                        Customer::getPlatform, customerQuery.getPlatform())
                .eq(StrUtil.isNotBlank(customerQuery.getPlatformCustomerId()),
                        Customer::getPlatformCustomerId, customerQuery.getPlatformCustomerId())

                // ========== 会员等级相关 ==========
                .eq(StrUtil.isNotBlank(customerQuery.getGrade()),
                        Customer::getGrade, customerQuery.getGrade())
                // ========== 地理位置查询 ==========
                .eq(StrUtil.isNotBlank(customerQuery.getCountry()),
                        Customer::getCountry, customerQuery.getCountry())
                .eq(StrUtil.isNotBlank(customerQuery.getCity()),
                        Customer::getCity, customerQuery.getCity())
                .like(StrUtil.isNotBlank(customerQuery.getAddress()),
                        Customer::getAddress, customerQuery.getAddress())

                // ========== 消费统计查询 ==========
                .ge(customerQuery.getMinTotalOrders() != null,
                        Customer::getTotalOrders, customerQuery.getMinTotalOrders())
                .le(customerQuery.getMaxTotalOrders() != null,
                        Customer::getTotalOrders, customerQuery.getMaxTotalOrders())
                .ge(customerQuery.getMinTotalAmount() != null,
                        Customer::getTotalAmount, customerQuery.getMinTotalAmount())
                .le(customerQuery.getMaxTotalAmount() != null,
                        Customer::getTotalAmount, customerQuery.getMaxTotalAmount())
                .ge(customerQuery.getStartLastOrderTime() != null,
                        Customer::getLastOrderTime, customerQuery.getStartLastOrderTime())
                .le(customerQuery.getEndLastOrderTime() != null,
                        Customer::getLastOrderTime, customerQuery.getEndLastOrderTime())

                // ========== 状态查询 ==========
                .eq(customerQuery.getStatus() != null,
                        Customer::getStatus, customerQuery.getStatus())

                // ========== 关键词搜索（多字段模糊匹配） ==========
                .and(StrUtil.isNotBlank(customerQuery.getKeyword()), wrapper -> wrapper
                        .like(Customer::getCustomerNo, customerQuery.getKeyword())
                        .or()
                        .like(Customer::getFirstName, customerQuery.getKeyword())
                        .or()
                        .like(Customer::getLastName, customerQuery.getKeyword())
                        .or()
                        .like(Customer::getEmail, customerQuery.getKeyword())
                        .or()
                        .like(Customer::getPhone, customerQuery.getKeyword())
                )

                // ========== 排序 ==========
                .orderByDesc(Customer::getCreatedTime)

                .page(page);

        // 4. 转换并返回
        return PageDTO.of(p, Customer.class);
    }
}
