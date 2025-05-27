package com.jc.subject.domain.service;

import com.jc.subject.domain.bo.SubjectLabelBO;

import java.util.List;

public interface SubjectLabelDomainService {
    Boolean add(SubjectLabelBO subjectLabelBO);

    Boolean update(SubjectLabelBO subjectLabelBO);

    Boolean delete(SubjectLabelBO subjectLabelBO);

    List<SubjectLabelBO> queryCategoryById(SubjectLabelBO subjectLabelBO);
}
