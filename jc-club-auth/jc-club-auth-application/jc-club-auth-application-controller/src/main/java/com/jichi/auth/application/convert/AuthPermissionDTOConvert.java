package com.jichi.auth.application.convert;


import com.jichi.auth.application.dto.AuthPermissionDTO;
import com.jichi.auth.application.dto.AuthRoleDTO;
import com.jichi.auth.domain.entity.AuthPermissionBO;
import com.jichi.auth.domain.entity.AuthRoleBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthPermissionDTOConvert {

    AuthPermissionDTOConvert INSTANCE = Mappers.getMapper(AuthPermissionDTOConvert.class);

    AuthPermissionBO convertDTOToBo(AuthPermissionDTO authPermissionDTO);

}
