package com.jichi.auth.application.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 角色权限关系表(AuthRolePermission)实体类
 *
 * @author makejava
 * @since 2025-10-13 19:28:26
 */
@Data
public class AuthRolePermissionDTO implements Serializable {
    private static final long serialVersionUID = 441337210950979141L;
/**
     * 主键
     */
    private Long id;
/**
     * 角色id
     */
    private Long roleId;
/**
     * 权限id
     */
    private Long permissionId;

    private List<Long> permissionIdList;


}

