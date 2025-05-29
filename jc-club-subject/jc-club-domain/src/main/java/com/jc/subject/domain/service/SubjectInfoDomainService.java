package com.jc.subject.domain.service;

import com.jc.subject.common.entity.PageResult;
import com.jc.subject.domain.bo.SubjectInfoBO;

public interface SubjectInfoDomainService {

    void add(SubjectInfoBO subjectInfoBO);

    PageResult<SubjectInfoBO> getSubjectPage(SubjectInfoBO subjectInfoBO);

    SubjectInfoBO querySubjectInfo(SubjectInfoBO subjectInfoBO);
}
