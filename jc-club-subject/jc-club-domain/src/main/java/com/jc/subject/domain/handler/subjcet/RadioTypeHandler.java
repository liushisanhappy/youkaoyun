package com.jc.subject.domain.handler.subjcet;

import com.jc.subject.common.enums.IsDeletedEnum;
import com.jc.subject.common.enums.SubjectInfoTypeEnum;
import com.jc.subject.domain.bo.SubjectAnswerBO;
import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.domain.bo.SubjectOptionBO;
import com.jc.subject.domain.convert.MultipleSubjectConvert;
import com.jc.subject.domain.convert.RadioSubjectConvert;
import com.jc.subject.infra.basic.entity.SubjectMultiple;
import com.jc.subject.infra.basic.entity.SubjectRadio;
import com.jc.subject.infra.basic.service.SubjectRadioService;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.LinkedList;
import java.util.List;

@Component
public class RadioTypeHandler implements SubjectTypeHandler {

    @Resource
    private SubjectRadioService  subjectRadioService;

    @Override
    public SubjectInfoTypeEnum getSubjectInfoType() {
        return SubjectInfoTypeEnum.RADIO;
    }

    @Override
    public void add(SubjectInfoBO subjectInfoBO) {
        List<SubjectRadio> subjectRadioList=new LinkedList<>();
        subjectInfoBO.getOptionList().forEach(item->{
            SubjectRadio subjectRadio = RadioSubjectConvert.INSTANCE.convertBoToCategory(item);
            subjectRadio.setSubjectId(subjectInfoBO.getId());
            subjectRadio.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
            subjectRadioList.add(subjectRadio);
        });
        subjectRadioService.batchInsert(subjectRadioList);
    }

    @Override
    public SubjectOptionBO query(int subjectId) {
        SubjectRadio subjectRadio = new SubjectRadio();
        subjectRadio.setSubjectId(Long.valueOf(subjectId));
        subjectRadio.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        List<SubjectRadio> result = subjectRadioService.queryByCondition(subjectRadio);
        List<SubjectAnswerBO> subjectAnswerBOS = RadioSubjectConvert.INSTANCE.convertBoToList(result);
        SubjectOptionBO subjectOptionBO = new SubjectOptionBO();
        subjectOptionBO.setOptionList(subjectAnswerBOS);
        return subjectOptionBO;
    }
}
