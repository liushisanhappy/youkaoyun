package com.jichi.auth.application.convert;


import com.jichi.auth.application.dto.AuthUserDTO;
import com.jichi.auth.domain.entity.AuthUserBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface AuthUserDTOConvert {
    AuthUserDTOConvert INSTANCE = Mappers.getMapper(AuthUserDTOConvert.class);

    AuthUserBO convertDTOToBo(AuthUserDTO authUserDTO);


}
