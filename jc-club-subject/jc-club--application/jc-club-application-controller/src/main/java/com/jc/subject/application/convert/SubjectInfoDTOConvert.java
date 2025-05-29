package com.jc.subject.application.convert;

import com.jc.subject.application.dto.SubjectInfoDTO;
import com.jc.subject.application.dto.SubjectLabelDTO;
import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.domain.bo.SubjectLabelBO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface SubjectInfoDTOConvert {
    SubjectInfoDTOConvert INSTANCE = Mappers.getMapper(SubjectInfoDTOConvert.class);

    SubjectInfoBO convertDTOToBo(SubjectInfoDTO subjectInfoDTO);

    SubjectInfoDTO convertBoToDTO(SubjectInfoBO subjectInfoBO);

    List<SubjectInfoDTO> convertBoToDTOList(List<SubjectInfoBO> subjectInfoBOList);
}
