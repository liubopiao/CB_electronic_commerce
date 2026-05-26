package org.wms.modules.crm.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.wms.common.utils.PageDTO;
import org.wms.modules.crm.domain.po.CustomerAnalysis;
import org.wms.modules.crm.domain.query.CustomerAnalysisQuery;
import org.wms.modules.crm.mapper.CustomerAnalysisMapper;
import org.wms.modules.crm.service.ICustomerAnalysisService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 客户分析统计表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class CustomerAnalysisServiceImpl extends ServiceImpl<CustomerAnalysisMapper, CustomerAnalysis>
        implements ICustomerAnalysisService {

    @Override
    public PageDTO<CustomerAnalysis> pageQueryCustomerAnalysis(CustomerAnalysisQuery query) {
        Page<CustomerAnalysis> page = query.toMpPage();
        LambdaQueryWrapper<CustomerAnalysis> wrapper = query.toQueryWrapper();
        Page<CustomerAnalysis> result = this.page(page, wrapper);
        return PageDTO.of(result, CustomerAnalysis.class);
    }

    @Override
    public CustomerAnalysis getByCustomerId(Long customerId) {
        return this.lambdaQuery()
                .eq(CustomerAnalysis::getCustomerId, customerId)
                .orderByDesc(CustomerAnalysis::getCreatedTime)
                .last("limit 1")
                .one();
    }

    @Override
    public PageDTO<CustomerAnalysis> getByChurnRisk(String churnRisk, Integer pageNum, Integer pageSize) {
        Page<CustomerAnalysis> page = new Page<>(pageNum, pageSize);
        Page<CustomerAnalysis> result = lambdaQuery()
                .eq(CustomerAnalysis::getChurnRisk, churnRisk)
                .orderByDesc(CustomerAnalysis::getCreatedTime)
                .page(page);
        return PageDTO.of(result, CustomerAnalysis.class);
    }

    @Override
    public PageDTO<CustomerAnalysis> getHighValueCustomers(Integer pageNum, Integer pageSize) {
        Page<CustomerAnalysis> page = new Page<>(pageNum, pageSize);
        Page<CustomerAnalysis> result = lambdaQuery()
                .eq(CustomerAnalysis::getRfmScore, "HIGH")
                .or()
                .ge(CustomerAnalysis::getMonetary90d, 10000)
                .page(page);
        return PageDTO.of(result, CustomerAnalysis.class);
    }
}
