package com.jichi.auth.domain.convert;

import com.jichi.auth.domain.entity.AuthPermissionBO;
import com.jichi.auth.infra.basic.entity.AuthPermission;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-12-04T17:42:55+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_40 (Oracle Corporation)"
)
public class AuthPermissionBOConvertImpl implements AuthPermissionBOConvert {

    @Override
    public AuthPermission convertBoOToEntity(AuthPermissionBO authPermissionBO) {
        if ( authPermissionBO == null ) {
            return null;
        }

        AuthPermission authPermission = new AuthPermission();

        authPermission.setId( authPermissionBO.getId() );
        authPermission.setName( authPermissionBO.getName() );
        authPermission.setParentId( authPermissionBO.getParentId() );
        authPermission.setType( authPermissionBO.getType() );
        authPermission.setMenuUrl( authPermissionBO.getMenuUrl() );
        authPermission.setStatus( authPermissionBO.getStatus() );
        authPermission.setShow( authPermissionBO.getShow() );
        authPermission.setIcon( authPermissionBO.getIcon() );
        authPermission.setPermissionKey( authPermissionBO.getPermissionKey() );
        authPermission.setCreatedBy( authPermissionBO.getCreatedBy() );
        authPermission.setCreatedTime( authPermissionBO.getCreatedTime() );
        authPermission.setUpdateBy( authPermissionBO.getUpdateBy() );
        authPermission.setUpdateTime( authPermissionBO.getUpdateTime() );
        authPermission.setIsDeleted( authPermissionBO.getIsDeleted() );

        return authPermission;
    }
}
