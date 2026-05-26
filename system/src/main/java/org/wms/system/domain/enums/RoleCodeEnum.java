package org.wms.system.domain.enums;

import com.baomidou.mybatisplus.annotation.EnumValue;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Getter;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@ApiModel(description = "角色编码枚举")
public enum RoleCodeEnum {

    @ApiModelProperty(value = "管理员")
    ADMIN("ADMIN", "管理员"),

    @ApiModelProperty(value = "销售经理")
    SALES_MANAGER("SALES_MANAGER", "销售经理"),

    @ApiModelProperty(value = "仓库管理员")
    WAREHOUSE_KEEPER("WAREHOUSE_KEEPER", "仓库管理员"),

    @ApiModelProperty(value = "客服专员")
    CS_AGENT("CS_AGENT", "客服专员");

//    @ApiModelProperty(value = "客户")
//    CUSTOMER("CUSTOMER", "客户");

    /**
     * 角色编码（存入数据库的值）
     */
    @EnumValue  // MyBatis-Plus 注解，标识枚举值存入数据库的字段
    private final String code;

    /**
     * 角色描述（前端展示用）
     */
    private final String description;

    RoleCodeEnum(String code, String description) {
        this.code = code;
        this.description = description;
    }

    /**
     * 根据编码获取枚举
     *
     * @param code 角色编码
     * @return 对应的枚举，找不到返回 null
     */
    public static RoleCodeEnum fromCode(String code) {
        if (code == null || code.isEmpty()) {
            return null;
        }
        for (RoleCodeEnum role : values()) {
            if (role.getCode().equals(code)) {
                return role;
            }
        }
        return null;
    }

    /**
     * 根据描述获取枚举
     *
     * @param description 角色描述
     * @return 对应的枚举，找不到返回 null
     */
    public static RoleCodeEnum fromDescription(String description) {
        if (description == null || description.isEmpty()) {
            return null;
        }
        for (RoleCodeEnum role : values()) {
            if (role.getDescription().equals(description)) {
                return role;
            }
        }
        return null;
    }

    /**
     * 判断是否包含某个编码
     *
     * @param code 角色编码
     * @return true-存在，false-不存在
     */
    public static boolean contains(String code) {
        return fromCode(code) != null;
    }

    /**
     * 获取所有角色编码列表
     *
     * @return 角色编码列表
     */
    public static List<String> getCodes() {
        return Arrays.stream(values())
                .map(RoleCodeEnum::getCode)
                .collect(Collectors.toList());
    }

    /**
     * 获取所有角色描述列表
     *
     * @return 角色描述列表
     */
    public static List<String> getDescriptions() {
        return Arrays.stream(values())
                .map(RoleCodeEnum::getDescription)
                .collect(Collectors.toList());
    }

    /**
     * 是否为管理员角色
     */
    public boolean isAdmin() {
        return this == ADMIN;
    }

    /**
     * 是否为销售相关角色
     */
    public boolean isSalesRole() {
        return this == SALES_MANAGER;
    }

    /**
     * 是否有数据权限（控制台判断用）
     */
    public boolean hasDataPermission() {
        return this == ADMIN || this == SALES_MANAGER;
    }

    @Override
    public String toString() {
        return this.code;
    }
}