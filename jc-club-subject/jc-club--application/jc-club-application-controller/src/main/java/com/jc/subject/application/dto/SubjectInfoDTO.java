package com.jc.subject.application.dto;

import com.jc.subject.common.entity.PageInfo;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

/**
 * 题目信息表(SubjectInfo)实体类
 *
 * @author makejava
 * @since 2025-05-23 21:52:52
 */
@Data
public class SubjectInfoDTO extends PageInfo implements Serializable {
    private static final long serialVersionUID = 432555197873319301L;
/**
     * 主键
     */
    private Long id;
/**
     * 题目名称
     */
    private String subjectName;
/**
     * 题目难度
     */
    private Integer subjectDifficult;
/**
     * 出题人名
     */
    private String settleName;
/**
     * 题目类型 1单选 2多选 3判断 4简答
     */
    private Integer subjectType;
/**
     * 题目分数
     */
    private Integer subjectScore;
/**
     * 题目解析
     */
    private String subjectParse;

    private String subjectAnswer;

    private List<Integer> categoryIds;

    private List<Integer> labelIds;

    private List<SubjectAnswerDTO> optionList;

    private Long categoryId;

    private Long labelId;

    private Integer pageNo;

    private Integer pageSize;

    private List<String> labelName;
}

