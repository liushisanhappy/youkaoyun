package com.jc.subject.domain.convert;

import com.jc.subject.domain.bo.SubjectAnswerBO;
import com.jc.subject.domain.bo.SubjectOptionBO;
import com.jc.subject.infra.basic.entity.SubjectJudge;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface JudgeSubjectConvert {
    JudgeSubjectConvert INSTANCE = Mappers.getMapper(JudgeSubjectConvert.class);

    SubjectJudge convertBoToCategory(SubjectAnswerBO subjectAnswerBO);

    List<SubjectAnswerBO> convertJudgeToBoList(List<SubjectJudge> subjectJudge);


}
