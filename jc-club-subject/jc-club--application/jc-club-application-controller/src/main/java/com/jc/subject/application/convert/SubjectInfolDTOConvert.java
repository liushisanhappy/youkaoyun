package com.jc.subject.application.convert;

import com.jc.subject.application.dto.SubjectInfoDTO;
import com.jc.subject.application.dto.SubjectLabelDTO;
import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.domain.bo.SubjectLabelBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectInfolDTOConvert {
    SubjectInfolDTOConvert INSTANCE = Mappers.getMapper(SubjectInfolDTOConvert.class);

    SubjectInfoBO convertDTOToBo(SubjectInfoDTO subjectInfoDTO);

    List<SubjectInfoDTO> convertBoToDTOList(List<SubjectInfoBO> subjectInfoBOList);
}
