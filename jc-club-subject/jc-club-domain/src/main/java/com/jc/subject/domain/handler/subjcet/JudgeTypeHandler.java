package com.jc.subject.domain.handler.subjcet;

import com.jc.subject.common.enums.IsDeletedEnum;
import com.jc.subject.common.enums.SubjectInfoTypeEnum;
import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.domain.convert.JudgeSubjectConvert;
import com.jc.subject.infra.basic.entity.SubjectJudge;
import com.jc.subject.infra.basic.service.SubjectJudgeService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.LinkedList;
import java.util.List;

@Component
public class JudgeTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectJudgeService subjectJudgeService;

    @Override
    public SubjectInfoTypeEnum getSubjectInfoType() {
        return SubjectInfoTypeEnum.JUDGE;
    }

    @Override
    public void add(SubjectInfoBO subjectInfoBO) {
        List<SubjectJudge> subjectJudgeList=new LinkedList<>();
        subjectInfoBO.getOptionList().forEach(item->{
            SubjectJudge subjectJudge = JudgeSubjectConvert.INSTANCE.convertBoToCategory(item);
            subjectJudge.setSubjectId(subjectInfoBO.getId());
            subjectJudge.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
            subjectJudgeList.add(subjectJudge);
        });
        subjectJudgeService.batchInsert(subjectJudgeList);
    }
}
