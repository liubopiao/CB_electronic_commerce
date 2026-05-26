package org.wms.system.mapper;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.wms.system.domain.enums.RoleCodeEnum;
import org.wms.system.domain.po.Role;
import org.wms.system.domain.po.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * <p>
 * 用户表 Mapper 接口
 * </p>
 *
 * @author 
 * @since 2026-05-11
 */
public interface UserMapper extends BaseMapper<User> {
    // 联查用户和角色信息
    @Select("SELECT u.id AS userId, u.username, r.id AS roleId, r.role_code, r.role_name " +
            "FROM user u " +
            "LEFT JOIN user_role ur ON u.id = ur.user_id " +
            "LEFT JOIN role r ON ur.role_id = r.id " +
            "WHERE u.id = #{userId}")
    Role getUserWithRole(@Param("userId") Long userId);
}
