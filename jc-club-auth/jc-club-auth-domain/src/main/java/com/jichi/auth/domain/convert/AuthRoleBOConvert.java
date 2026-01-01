package com.jichi.auth.domain.convert;


import com.jichi.auth.domain.entity.AuthRoleBO;
import com.jichi.auth.domain.entity.AuthUserBO;
import com.jichi.auth.infra.basic.entity.AuthRole;
import com.jichi.auth.infra.basic.entity.AuthUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthRoleBOConvert {

    AuthRoleBOConvert INSTANCE = Mappers.getMapper(AuthRoleBOConvert.class);

    AuthRole convertBoOToEntity(AuthRoleBO authRoleBO);


}
