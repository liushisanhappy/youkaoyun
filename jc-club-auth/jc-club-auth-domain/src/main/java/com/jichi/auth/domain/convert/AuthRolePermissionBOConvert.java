package com.jichi.auth.domain.convert;


import com.jichi.auth.domain.entity.AuthPermissionBO;
import com.jichi.auth.domain.entity.AuthRolePermissionBO;
import com.jichi.auth.infra.basic.entity.AuthPermission;
import com.jichi.auth.infra.basic.entity.AuthRolePermission;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthRolePermissionBOConvert {

    AuthRolePermissionBOConvert INSTANCE = Mappers.getMapper(AuthRolePermissionBOConvert.class);

    AuthRolePermission convertBoOToEntity(AuthRolePermissionBO authRolePermissionBO);


}
