package com.jichi.auth.domain.convert;


import com.jichi.auth.domain.entity.AuthUserBO;
import com.jichi.auth.infra.basic.entity.AuthUser;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface AuthUserBOConvert {
    AuthUserBOConvert INSTANCE = Mappers.getMapper(AuthUserBOConvert.class);

    AuthUser convertBoOToEntity(AuthUserBO authUserBO);


}
