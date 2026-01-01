package com.jichi.auth.domain.service.impl;

import cn.dev33.satoken.stp.SaTokenInfo;
import cn.dev33.satoken.stp.StpUtil;
import com.google.gson.Gson;
import com.jichi.auth.common.enums.AuthUserStatusEnum;
import com.jichi.auth.common.enums.IsDeletedEnum;
import com.jichi.auth.domain.constants.AuthConstants;
import com.jichi.auth.domain.convert.AuthUserBOConvert;
import com.jichi.auth.domain.entity.AuthUserBO;
import com.jichi.auth.domain.redis.RedisUtil;
import com.jichi.auth.domain.service.AuthUserDomainService;
import com.jichi.auth.infra.basic.entity.*;
import com.jichi.auth.infra.basic.service.*;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AuthUserDomainServiceImpl implements AuthUserDomainService {

    @Resource
    private RedisUtil redisUtil;

    @Resource
    private AuthUserService authUserService;

    @Resource
    private AuthRoleService authRoleService;

    @Resource
    private AuthUserRoleService authUserRoleService;

    @Resource
    private AuthPermissionService authPermissionService;

    @Resource
    private AuthRolePermissionService authRolePermissionService;

    private String salt="chicken";

    private String authPermissionPrefix = "auth.permission:";

    private String authRolePrefix = "auth.role:";

    private static final String LOGIN_PREFIX = "loginCode";


    @Transactional(rollbackFor = Exception.class)
    @Override
    public Boolean register(AuthUserBO authUserBO) {
        AuthUser authUser = AuthUserBOConvert.INSTANCE.convertBoOToEntity(authUserBO);
        authUser.setStatus(AuthUserStatusEnum.OPEN.getCode());
        authUser.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        Integer count = authUserService.insert(authUser);

        AuthRole authRole= new AuthRole();
        authRole.setRoleKey(AuthConstants.NORMAL_USER);
        AuthRole resultRole = authRoleService.queryByCondition(authRole);
        AuthUserRole authUserRole = new AuthUserRole();
        Long roleId = resultRole.getId();
        Long userId = authUser.getId();
        authUserRole.setUserId(authUser.getId());
        authUserRole.setRoleId(resultRole.getId());
        authUserRole.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        authUserRoleService.insert(authUserRole);

        String roleKey = redisUtil.buildKey(authRolePrefix, authUser.getUserName());
        List<AuthRole> roleList = new LinkedList<>();
        roleList.add(authRole);
        redisUtil.set(roleKey, new Gson().toJson(roleList));

        AuthRolePermission authRolePermission = new AuthRolePermission();
        authRolePermission.setRoleId(roleId);
        List<AuthRolePermission> rolePermissionList = authRolePermissionService.
                queryByCondition(authRolePermission);

        List<Long> permissionIdList = rolePermissionList.stream()
                .map(AuthRolePermission::getPermissionId).collect(Collectors.toList());
        
        // 根据roleId查权限
        List<AuthPermission> permissionList;
        if (permissionIdList.isEmpty()) {
            permissionList = Collections.emptyList();
        } else {
            permissionList = authPermissionService.queryByRoleList(permissionIdList);
        }
        
        String permissionKey = redisUtil.buildKey(authPermissionPrefix, authUser.getUserName());
        redisUtil.set(permissionKey, new Gson().toJson(permissionList));

        return count>0;
    }

    @Override
    public Boolean update(AuthUserBO authUserBO) {
        AuthUser authUser = AuthUserBOConvert.INSTANCE.convertBoOToEntity(authUserBO);
        Integer count = authUserService.update(authUser);
        return count>0;
    }

    @Override
    public Boolean delete(AuthUserBO authUserBO) {
        AuthUser authUser = AuthUserBOConvert.INSTANCE.convertBoOToEntity(authUserBO);
        authUser.setId(authUserBO.getId());
        authUser.setIsDeleted(IsDeletedEnum.Deleted.getCode());
        Integer delete = authUserService.update(authUser);
        return delete>0;
    }

    @Override
    public SaTokenInfo doLogin(String validCode) {
        String loginKey = redisUtil.buildKey(LOGIN_PREFIX, validCode);
        String openId = redisUtil.get(loginKey);
        if (StringUtils.isBlank(openId)){
            return null;
        }
        AuthUserBO authUserBO = new AuthUserBO();
        authUserBO.setUserName(openId);
        this.register(authUserBO);
        StpUtil.login(openId);
        SaTokenInfo saTokenInfo = StpUtil.getTokenInfo();
        return saTokenInfo;
    }
}
