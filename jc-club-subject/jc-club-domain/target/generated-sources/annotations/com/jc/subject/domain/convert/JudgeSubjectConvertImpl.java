package com.jc.subject.domain.convert;

import com.jc.subject.domain.bo.SubjectAnswerBO;
import com.jc.subject.infra.basic.entity.SubjectJudge;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-10T16:04:02+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_40 (Oracle Corporation)"
)
public class JudgeSubjectConvertImpl implements JudgeSubjectConvert {

    @Override
    public SubjectJudge convertBoToCategory(SubjectAnswerBO subjectAnswerBO) {
        if ( subjectAnswerBO == null ) {
            return null;
        }

        SubjectJudge subjectJudge = new SubjectJudge();

        subjectJudge.setIsCorrect( subjectAnswerBO.getIsCorrect() );

        return subjectJudge;
    }

    @Override
    public List<SubjectAnswerBO> convertJudgeToBoList(List<SubjectJudge> subjectJudge) {
        if ( subjectJudge == null ) {
            return null;
        }

        List<SubjectAnswerBO> list = new ArrayList<SubjectAnswerBO>( subjectJudge.size() );
        for ( SubjectJudge subjectJudge1 : subjectJudge ) {
            list.add( subjectJudgeToSubjectAnswerBO( subjectJudge1 ) );
        }

        return list;
    }

    protected SubjectAnswerBO subjectJudgeToSubjectAnswerBO(SubjectJudge subjectJudge) {
        if ( subjectJudge == null ) {
            return null;
        }

        SubjectAnswerBO subjectAnswerBO = new SubjectAnswerBO();

        subjectAnswerBO.setIsCorrect( subjectJudge.getIsCorrect() );

        return subjectAnswerBO;
    }
}
