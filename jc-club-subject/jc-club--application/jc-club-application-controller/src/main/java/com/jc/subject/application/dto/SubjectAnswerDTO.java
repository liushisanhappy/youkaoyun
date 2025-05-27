package com.jc.subject.application.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 题目信息表(SubjectInfo)实体类
 *
 * @author makejava
 * @since 2025-05-23 21:52:52
 */
@Data
public class SubjectAnswerDTO implements Serializable {
    private static final long serialVersionUID = 432555197873319301L;

    private Integer optionType;

    private String optionContent;

    private Integer isCorrect;


}

