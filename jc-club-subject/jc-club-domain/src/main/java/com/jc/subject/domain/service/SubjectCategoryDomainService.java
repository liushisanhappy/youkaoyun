package com.jc.subject.domain.service;

import com.jc.subject.domain.entity.SubjectCategoryBo;
import com.jc.subject.infra.basic.entity.SubjectCategory;

import java.util.List;

public interface SubjectCategoryDomainService {
    void add(SubjectCategoryBo subjectCategoryBo);


    List<SubjectCategoryBo> queryCategory(SubjectCategoryBo subjectCategoryBo);

    Boolean update(SubjectCategoryBo subjectCategoryBo);

    Boolean delete(SubjectCategoryBo subjectCategoryBo);
}
