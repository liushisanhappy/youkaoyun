package com.jc.subject.domain.convert;

import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.domain.bo.SubjectLabelBO;
import com.jc.subject.domain.bo.SubjectOptionBO;
import com.jc.subject.infra.basic.entity.SubjectInfo;
import com.jc.subject.infra.basic.entity.SubjectLabel;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectInfoBoConvert {
    SubjectInfoBoConvert INSTANCE = Mappers.getMapper(SubjectInfoBoConvert.class);

    SubjectInfo convertBoToCategory(SubjectInfoBO subjectInfoBO);

    SubjectInfoBO convertOptionToBo(SubjectOptionBO subjectOptionBO,SubjectInfo subjectInfo);

    List<SubjectInfoBO> convertBoToLabelList(List<SubjectInfo> subjectInfoList);

}
