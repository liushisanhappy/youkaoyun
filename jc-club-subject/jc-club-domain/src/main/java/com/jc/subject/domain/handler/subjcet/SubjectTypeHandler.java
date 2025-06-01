package com.jc.subject.domain.handler.subjcet;

import com.jc.subject.common.enums.SubjectInfoTypeEnum;
import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.domain.bo.SubjectOptionBO;

public interface SubjectTypeHandler {
    /**
     * 枚举身份的识别
     * @return
     */
    SubjectInfoTypeEnum getSubjectInfoType();

    /**
     * 实际题目的插入
     * @param subjectInfoBO
     */
    void add(SubjectInfoBO subjectInfoBO);

    SubjectOptionBO query(int subjectId);
}
