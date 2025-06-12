package com.jc.subject.domain.convert;

import com.jc.subject.domain.bo.SubjectLabelBO;
import com.jc.subject.domain.entity.SubjectCategoryBo;
import com.jc.subject.infra.basic.entity.SubjectCategory;
import com.jc.subject.infra.basic.entity.SubjectLabel;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectLabelBoConvert {
    SubjectLabelBoConvert INSTANCE = Mappers.getMapper(SubjectLabelBoConvert.class);

    SubjectLabel convertBoToCategory(SubjectLabelBO subjectLabelBO);

    List<SubjectLabelBO> convertLabelListToLabelBoList(List<SubjectLabel> subjectLabelList);

}
