package org.wms.modules.crm.service;

import org.wms.common.utils.PageDTO;
import org.wms.modules.crm.domain.po.CustomerAnalysis;
import com.baomidou.mybatisplus.extension.service.IService;
import org.wms.modules.crm.domain.query.CustomerAnalysisQuery;

/**
 * <p>
 * 客户分析统计表 服务类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
public interface ICustomerAnalysisService extends IService<CustomerAnalysis> {

    PageDTO<CustomerAnalysis> pageQueryCustomerAnalysis(CustomerAnalysisQuery query);

    CustomerAnalysis getByCustomerId(Long customerId);

    PageDTO<CustomerAnalysis> getByChurnRisk(String high, Integer pageNum, Integer pageSize);

    PageDTO<CustomerAnalysis> getHighValueCustomers(Integer pageNum, Integer pageSize);
}
