package com.jc.subject.infra.basic.entity;

import lombok.Data;

import java.util.Date;
import java.io.Serializable;

/**
 * 题目标签表(SubjectLabel)实体类
 *
 * @author makejava
 * @since 2025-05-22 21:18:14
 */
@Data
public class SubjectLabel implements Serializable {
    private static final long serialVersionUID = -45744991962947743L;
/**
     * 主键
     */
    private Long id;
/**
     * 标签分类
     */
    private String labelName;

    private Long categoryId;
/**
     * 排序
     */
    private Integer sortNum;
/**
     * 创建人
     */
    private String createdBy;
/**
     * 创建时间
     */
    private Date createdTime;
/**
     * 更新人
     */
    private String updateBy;
/**
     * 更新时间
     */
    private Date updateTime;

    private Integer isDeleted;


}

