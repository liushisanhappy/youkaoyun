package com.jc.subject.domain.handler.subjcet;

import com.jc.subject.common.enums.SubjectInfoTypeEnum;
import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.domain.convert.BriefSubjectConvert;
import com.jc.subject.infra.basic.entity.SubjectBrief;
import com.jc.subject.infra.basic.service.SubjectBriefService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.LinkedList;
import java.util.List;

@Component
public class BriefTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectBriefService  subjectBriefService;

    @Override
    public SubjectInfoTypeEnum getSubjectInfoType() {
        return SubjectInfoTypeEnum.BRIEF;
    }

    @Override
    public void add(SubjectInfoBO subjectInfoBO) {
        List<SubjectBrief> subjectBriefList =new LinkedList<>();
        subjectInfoBO.getOptionList().forEach(item->{
            SubjectBrief subjectBrief = BriefSubjectConvert.INSTANCE.convertBoToCategory(item);
            subjectBrief.setId(subjectInfoBO.getId());
            subjectBriefList.add(subjectBrief);
        });
        subjectBriefService.batchInsert(subjectBriefList);
    }
}
