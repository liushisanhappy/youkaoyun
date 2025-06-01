package com.jc.subject.domain.convert;

import com.jc.subject.domain.bo.SubjectAnswerBO;
import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.infra.basic.entity.SubjectInfo;
import com.jc.subject.infra.basic.entity.SubjectRadio;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface RadioSubjectConvert {
    RadioSubjectConvert INSTANCE = Mappers.getMapper(RadioSubjectConvert.class);

    SubjectRadio convertBoToCategory(SubjectAnswerBO subjectAnswerBO);


    List<SubjectAnswerBO> convertBoToList(List<SubjectRadio> subjectRadioList);

}
