package org.wms.system.service.impl;

import org.wms.system.domain.po.OperationLog;
import org.wms.system.mapper.OperationLogMapper;
import org.wms.system.service.IOperationLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 操作日志表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class OperationLogServiceImpl extends ServiceImpl<OperationLogMapper, OperationLog> implements IOperationLogService {

}
