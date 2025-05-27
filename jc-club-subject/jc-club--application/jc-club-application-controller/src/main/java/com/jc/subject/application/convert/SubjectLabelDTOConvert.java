package com.jc.subject.application.convert;

import com.jc.subject.application.dto.SubjectCategoryDto;
import com.jc.subject.application.dto.SubjectLabelDTO;
import com.jc.subject.domain.bo.SubjectLabelBO;
import com.jc.subject.domain.entity.SubjectCategoryBo;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectLabelDTOConvert {
    SubjectLabelDTOConvert INSTANCE = Mappers.getMapper(SubjectLabelDTOConvert.class);

    SubjectLabelBO convertDTOToCategory(SubjectLabelDTO subjectLabelDTO);

    List<SubjectLabelDTO> convertLabelToDTOList(List<SubjectLabelBO> subjectLabelBOList);
}
