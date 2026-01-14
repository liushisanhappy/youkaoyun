package com.jc.subject.domain.convert;

import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.infra.basic.entity.SubjectBrief;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-10T16:04:02+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_40 (Oracle Corporation)"
)
public class BriefSubjectConvertImpl implements BriefSubjectConvert {

    @Override
    public SubjectBrief convertBoToCategory(SubjectInfoBO subjectInfoBO) {
        if ( subjectInfoBO == null ) {
            return null;
        }

        SubjectBrief subjectBrief = new SubjectBrief();

        subjectBrief.setId( subjectInfoBO.getId() );
        subjectBrief.setSubjectAnswer( subjectInfoBO.getSubjectAnswer() );

        return subjectBrief;
    }

    @Override
    public List<SubjectInfoBO> convertBoToList(List<SubjectBrief> subjectBriefList) {
        if ( subjectBriefList == null ) {
            return null;
        }

        List<SubjectInfoBO> list = new ArrayList<SubjectInfoBO>( subjectBriefList.size() );
        for ( SubjectBrief subjectBrief : subjectBriefList ) {
            list.add( subjectBriefToSubjectInfoBO( subjectBrief ) );
        }

        return list;
    }

    protected SubjectInfoBO subjectBriefToSubjectInfoBO(SubjectBrief subjectBrief) {
        if ( subjectBrief == null ) {
            return null;
        }

        SubjectInfoBO subjectInfoBO = new SubjectInfoBO();

        subjectInfoBO.setId( subjectBrief.getId() );
        subjectInfoBO.setSubjectAnswer( subjectBrief.getSubjectAnswer() );

        return subjectInfoBO;
    }
}
