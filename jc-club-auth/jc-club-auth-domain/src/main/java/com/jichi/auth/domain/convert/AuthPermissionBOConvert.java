package com.jichi.auth.domain.convert;


import com.jichi.auth.domain.entity.AuthPermissionBO;
import com.jichi.auth.domain.entity.AuthRoleBO;
import com.jichi.auth.infra.basic.entity.AuthPermission;
import com.jichi.auth.infra.basic.entity.AuthRole;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthPermissionBOConvert {

    AuthPermissionBOConvert INSTANCE = Mappers.getMapper(AuthPermissionBOConvert.class);

    AuthPermission convertBoOToEntity(AuthPermissionBO authPermissionBO);


}
