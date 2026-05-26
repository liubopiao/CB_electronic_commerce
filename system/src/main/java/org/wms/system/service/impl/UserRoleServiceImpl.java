package org.wms.system.service.impl;

import org.wms.system.domain.po.UserRole;
import org.wms.system.mapper.UserRoleMapper;
import org.wms.system.service.IUserRoleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户角色关联表 服务实现类
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
@Service
public class UserRoleServiceImpl extends ServiceImpl<UserRoleMapper, UserRole> implements IUserRoleService {

}
