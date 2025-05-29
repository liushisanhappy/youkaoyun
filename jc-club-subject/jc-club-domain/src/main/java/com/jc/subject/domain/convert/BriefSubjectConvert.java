package com.jc.subject.domain.convert;

import com.jc.subject.domain.bo.SubjectAnswerBO;
import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.infra.basic.entity.SubjectBrief;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface BriefSubjectConvert {
    BriefSubjectConvert INSTANCE = Mappers.getMapper(BriefSubjectConvert.class);

    SubjectBrief convertBoToCategory(SubjectInfoBO subjectInfoBO);

    List<SubjectInfoBO> convertBoToList(List<SubjectBrief> subjectBriefList);

}
