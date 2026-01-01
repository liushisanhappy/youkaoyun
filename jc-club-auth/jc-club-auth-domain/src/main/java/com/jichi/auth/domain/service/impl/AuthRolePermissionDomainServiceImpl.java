package com.jichi.auth.domain.service.impl;

import com.jichi.auth.common.enums.IsDeletedEnum;
import com.jichi.auth.domain.convert.AuthRolePermissionBOConvert;
import com.jichi.auth.domain.entity.AuthRolePermissionBO;
import com.jichi.auth.domain.service.AuthRolePermissionDomainService;
import com.jichi.auth.infra.basic.entity.AuthRolePermission;
import com.jichi.auth.infra.basic.service.AuthRolePermissionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.LinkedList;
import java.util.List;

@Service
public class AuthRolePermissionDomainServiceImpl implements AuthRolePermissionDomainService {

    @Resource
    private AuthRolePermissionService authRolePermissionService;

    @Override
    public Boolean add(AuthRolePermissionBO authRolePermissionBO) {
        List<AuthRolePermission> authRolePermissionList=new LinkedList<>();
        Long roleId = authRolePermissionBO.getRoleId();
        authRolePermissionBO.getPermissionIdList().forEach(permissionId -> {
            AuthRolePermission authRolePermission=new AuthRolePermission();
            authRolePermission.setRoleId(roleId);
            authRolePermission.setPermissionId(permissionId);
            authRolePermission.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
            authRolePermissionList.add(authRolePermission);
        });
        Integer count = authRolePermissionService.batchInsert(authRolePermissionList);
        return count>0;
    }
}
