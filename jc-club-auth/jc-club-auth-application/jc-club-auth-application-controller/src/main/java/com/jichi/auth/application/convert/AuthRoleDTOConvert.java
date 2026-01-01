package com.jichi.auth.application.convert;


import com.jichi.auth.application.dto.AuthRoleDTO;
import com.jichi.auth.application.dto.AuthUserDTO;
import com.jichi.auth.domain.entity.AuthRoleBO;
import com.jichi.auth.domain.entity.AuthUserBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthRoleDTOConvert {

    AuthRoleDTOConvert INSTANCE = Mappers.getMapper(AuthRoleDTOConvert.class);

    AuthRoleBO convertDTOToBo(AuthRoleDTO authRoleDTO);

}
