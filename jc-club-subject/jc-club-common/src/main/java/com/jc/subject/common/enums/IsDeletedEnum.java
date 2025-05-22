package com.jc.subject.common.enums;

import lombok.Getter;

@Getter
public enum IsDeletedEnum {
    Deleted(1, "已删除"),
    UN_Deleted(0, "未删除");

    public Integer code;
    public String desc;

    IsDeletedEnum(Integer code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public static IsDeletedEnum getIsDeletedEnum(Integer code) {
        for (IsDeletedEnum resultCodeEnum : IsDeletedEnum.values()) {
            if (resultCodeEnum.code.equals(code)) {
                return resultCodeEnum;
            }
        }
        return null;
    }
}
