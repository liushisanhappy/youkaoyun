package com.jichi.auth.application.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * 角色表(AuthRole)实体类
 *
 * @author makejava
 * @since 2025-10-10 19:45:22
 */
@Data
public class AuthRoleDTO implements Serializable {
    private static final long serialVersionUID = 294903847824553914L;
/**
     * 主键
     */
    private Long id;
/**
     * 角色名称
     */
    private String roleName;
/**
     * 唯一标识
     */
    private String roleKey;



}

