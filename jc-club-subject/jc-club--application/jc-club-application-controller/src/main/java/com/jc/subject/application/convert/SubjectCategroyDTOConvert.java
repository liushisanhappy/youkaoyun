package com.jc.subject.application.convert;

import com.jc.subject.application.dto.SubjectCategoryDto;
import com.jc.subject.domain.entity.SubjectCategoryBo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectCategroyDTOConvert {
    SubjectCategroyDTOConvert INSTANCE = Mappers.getMapper(SubjectCategroyDTOConvert.class);

    SubjectCategoryBo convertDTOToCategory(SubjectCategoryDto subjectCategoryDtO);

    List<SubjectCategoryDto> convertCategoryToDTOList(List<SubjectCategoryBo> subjectCategoryBo);
}
