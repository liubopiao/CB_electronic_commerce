package org.wms.modules.hrm.service.impl;

import org.wms.modules.hrm.domain.po.Employee;
import org.wms.modules.hrm.mapper.EmployeeMapper;
import org.wms.modules.hrm.service.IEmployeeService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 员工表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class EmployeeServiceImpl extends ServiceImpl<EmployeeMapper, Employee> implements IEmployeeService {

}
