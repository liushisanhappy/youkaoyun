package com.jc.subject.domain.convert;

import com.jc.subject.domain.bo.SubjectAnswerBO;
import com.jc.subject.infra.basic.entity.SubjectMapping;
import com.jc.subject.infra.basic.entity.SubjectMultiple;
import com.jc.subject.infra.basic.entity.SubjectRadio;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface MultipleSubjectConvert {
    MultipleSubjectConvert INSTANCE = Mappers.getMapper(MultipleSubjectConvert.class);

    SubjectMultiple convertBoToCategory(SubjectAnswerBO subjectAnswerBO);

    List<SubjectAnswerBO> convertEntityToBo(List<SubjectMultiple> subjectMultipleList);


}
