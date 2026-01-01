package com.jichi.auth.domain.service.impl;

import com.jichi.auth.common.enums.IsDeletedEnum;
import com.jichi.auth.domain.convert.AuthRoleBOConvert;
import com.jichi.auth.domain.entity.AuthRoleBO;
import com.jichi.auth.domain.service.AuthRoleDomainService;
import com.jichi.auth.infra.basic.entity.AuthRole;
import com.jichi.auth.infra.basic.service.AuthRoleService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class AuthRoleDomainServiceImpl implements AuthRoleDomainService {

    @Resource
    private AuthRoleService authRoleService;




    @Override
    public Boolean add(AuthRoleBO authRoleBO) {
        AuthRole authRole = AuthRoleBOConvert.INSTANCE.convertBoOToEntity(authRoleBO);
        authRole.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        int count = authRoleService.insert(authRole);
        return count>0;
    }

    @Override
    public Boolean update(AuthRoleBO authRoleBO) {
        AuthRole authRole = AuthRoleBOConvert.INSTANCE.convertBoOToEntity(authRoleBO);
        int count = authRoleService.update(authRole);
        return count>0;
    }

    @Override
    public Boolean delete(AuthRoleBO authRoleBO) {
        AuthRole authRole = AuthRoleBOConvert.INSTANCE.convertBoOToEntity(authRoleBO);
        authRole.setId(authRoleBO.getId());
        authRole.setIsDeleted(IsDeletedEnum.Deleted.getCode());
        Integer delete = authRoleService.update(authRole);
        return delete>0;
    }
}
