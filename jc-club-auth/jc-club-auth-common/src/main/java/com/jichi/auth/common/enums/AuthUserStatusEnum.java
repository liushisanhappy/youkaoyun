package com.jichi.auth.common.enums;

import lombok.Getter;

@Getter
public enum AuthUserStatusEnum {

    OPEN(0, "启用"),
    CLOSE(1, "禁用");

    public Integer code;
    public String desc;

    AuthUserStatusEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static AuthUserStatusEnum getIsDeletedEnum(Integer code) {
        for (AuthUserStatusEnum resultCodeEnum : AuthUserStatusEnum.values()) {
            if (resultCodeEnum.code.equals(code)) {
                return resultCodeEnum;
            }
        }
        return null;
    }
}
