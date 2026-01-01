package com.jichi.auth.application.convert;


import com.jichi.auth.application.dto.AuthPermissionDTO;
import com.jichi.auth.application.dto.AuthRolePermissionDTO;
import com.jichi.auth.domain.entity.AuthPermissionBO;
import com.jichi.auth.domain.entity.AuthRolePermissionBO;
import com.jichi.auth.infra.basic.entity.AuthRolePermission;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthRolePermissionDTOConvert {

    AuthRolePermissionDTOConvert INSTANCE = Mappers.getMapper(AuthRolePermissionDTOConvert.class);

    AuthRolePermissionBO convertDTOToBo(AuthRolePermissionDTO authRolePermissionDTO);

}
