package com.jc.subject.domain.convert;

import com.jc.subject.domain.entity.SubjectCategoryBo;
import com.jc.subject.infra.basic.entity.SubjectCategory;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectCategroyBoConvert {
    SubjectCategroyBoConvert INSTANCE = Mappers.getMapper(SubjectCategroyBoConvert.class);

    SubjectCategory convertBoToCategory(SubjectCategoryBo subjectCategoryBo);

    List<SubjectCategoryBo> convertBoToCategoryList(List<SubjectCategory> subjectCategory);

}
