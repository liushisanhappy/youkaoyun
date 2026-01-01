package com.jichi.auth.application.controller;


import com.alibaba.fastjson.JSON;
import com.google.common.base.Preconditions;
import com.jichi.auth.application.convert.AuthRoleDTOConvert;
import com.jichi.auth.application.dto.AuthRoleDTO;
import com.jichi.auth.common.entity.Result;
import com.jichi.auth.domain.entity.AuthRoleBO;
import com.jichi.auth.domain.service.AuthRoleDomainService;
import com.jichi.auth.infra.basic.entity.AuthRole;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/role/")
@Slf4j
public class RoleController {

    @Resource
    private AuthRoleDomainService authRoleDomainService;

    @RequestMapping("add")
    public Result<Boolean> add(@RequestBody AuthRoleDTO authRoleDTO){
        try {
            if (log.isInfoEnabled()){
                log.info("RoleController.add.dto:{}", JSON.toJSONString(authRoleDTO));
            }
            Preconditions.checkArgument(!StringUtils.isBlank(authRoleDTO.getRoleName()),"角色名称不能为空");
            Preconditions.checkArgument(!StringUtils.isBlank(authRoleDTO.getRoleKey()),"角色标识不能为空");
            AuthRoleBO authRoleBO = AuthRoleDTOConvert.INSTANCE.convertDTOToBo(authRoleDTO);
            return Result.ok(authRoleDomainService.add(authRoleBO));
        } catch (Exception e) {
            log.error("RoleController.add.error:{}",e.getMessage(),e);
            return Result.fail("角色增加失败");
        }
    }

    @RequestMapping("update")
    public Result<Boolean> update(@RequestBody AuthRoleDTO authRoleDTO){
        try {
            if (log.isInfoEnabled()){
                log.info("RoleController.update.dto:{}", JSON.toJSONString(authRoleDTO));
            }
            Preconditions.checkNotNull(authRoleDTO.getId(),"角色ID不能为空");
            AuthRoleBO authRoleBO = AuthRoleDTOConvert.INSTANCE.convertDTOToBo(authRoleDTO);
            return Result.ok(authRoleDomainService.update(authRoleBO));
        } catch (Exception e) {
            log.error("RoleController.add.error:{}",e.getMessage(),e);
            return Result.fail("角色更新失败");
        }
    }

    @RequestMapping("delete")
    public Result<Boolean> delete(@RequestBody AuthRoleDTO authRoleDTO){
        try {
            if (log.isInfoEnabled()){
                log.info("RoleController.delete.dto:{}", JSON.toJSONString(authRoleDTO));
            }
            Preconditions.checkNotNull(authRoleDTO.getId(),"角色ID不能为空");
            AuthRoleBO authRoleBO = AuthRoleDTOConvert.INSTANCE.convertDTOToBo(authRoleDTO);
            return Result.ok(authRoleDomainService.delete(authRoleBO));
        } catch (Exception e) {
            log.error("RoleController.add.error:{}",e.getMessage(),e);
            return Result.fail("角色删除失败");
        }
    }
}
