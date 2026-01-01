package com.jichi.auth.domain.service;

import com.jichi.auth.domain.entity.AuthPermissionBO;

public interface AuthPermissionDomainService {
    Boolean add(AuthPermissionBO authPermissionBO);

    Boolean update(AuthPermissionBO authPermissionBO);

    Boolean delete(AuthPermissionBO authPermissionBO);
}
