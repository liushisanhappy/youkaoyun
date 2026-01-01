package com.jichi.auth.domain.service;

import com.jichi.auth.domain.entity.AuthRoleBO;

public interface AuthRoleDomainService {

    Boolean add(AuthRoleBO authRoleBO);

    Boolean update(AuthRoleBO authRoleBO);

    Boolean delete(AuthRoleBO authRoleBO);
}
