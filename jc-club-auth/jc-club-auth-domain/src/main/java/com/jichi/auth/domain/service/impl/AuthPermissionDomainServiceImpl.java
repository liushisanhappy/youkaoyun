package com.jichi.auth.domain.service.impl;

import com.jichi.auth.common.enums.IsDeletedEnum;
import com.jichi.auth.domain.convert.AuthPermissionBOConvert;
import com.jichi.auth.domain.entity.AuthPermissionBO;
import com.jichi.auth.domain.service.AuthPermissionDomainService;
import com.jichi.auth.infra.basic.entity.AuthPermission;
import com.jichi.auth.infra.basic.service.AuthPermissionService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class AuthPermissionDomainServiceImpl implements AuthPermissionDomainService {

    @Resource
    private AuthPermissionService authPermissionService;

    @Override
    public Boolean add(AuthPermissionBO authPermissionBO) {
        AuthPermission authPermission = AuthPermissionBOConvert.INSTANCE.convertBoOToEntity(authPermissionBO);
        authPermission.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        Integer count = authPermissionService.insert(authPermission);
        return count>0;
    }

    @Override
    public Boolean update(AuthPermissionBO authPermissionBO) {
        AuthPermission authPermission = AuthPermissionBOConvert.INSTANCE.convertBoOToEntity(authPermissionBO);
        Integer count = authPermissionService.update(authPermission);
        return count>0;
    }

    @Override
    public Boolean delete(AuthPermissionBO authPermissionBO) {
        AuthPermission authPermission = AuthPermissionBOConvert.INSTANCE.convertBoOToEntity(authPermissionBO);
        authPermission.setId(authPermissionBO.getId());
        authPermission.setIsDeleted(IsDeletedEnum.Deleted.getCode());
        Integer delete = authPermissionService.update(authPermission);
        return delete>0;
    }


}
