package org.wms.modules.crm.service;

import org.wms.common.utils.PageDTO;
import org.wms.modules.crm.domain.po.Customer;
import com.baomidou.mybatisplus.extension.service.IService;
import org.wms.modules.crm.domain.query.CustomerQuery;

/**
 * <p>
 * 客户表 服务类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
public interface ICustomerService extends IService<Customer> {

    PageDTO<Customer> pageQueryCustomer(CustomerQuery customerQuery);
}
