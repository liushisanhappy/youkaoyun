package com.jc.subject.application.convert;

import com.jc.subject.application.dto.SubjectCategoryDto;
import com.jc.subject.domain.entity.SubjectCategoryBo;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Generated;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-10T16:04:08+0800",
    comments = "version: 1.4.2.Final, compiler: javac, environment: Java 1.8.0_40 (Oracle Corporation)"
)
public class SubjectCategroyDTOConvertImpl implements SubjectCategroyDTOConvert {

    @Override
    public SubjectCategoryBo convertDTOToCategory(SubjectCategoryDto subjectCategoryDtO) {
        if ( subjectCategoryDtO == null ) {
            return null;
        }

        SubjectCategoryBo subjectCategoryBo = new SubjectCategoryBo();

        subjectCategoryBo.setId( subjectCategoryDtO.getId() );
        subjectCategoryBo.setCategoryName( subjectCategoryDtO.getCategoryName() );
        subjectCategoryBo.setCategoryType( subjectCategoryDtO.getCategoryType() );
        subjectCategoryBo.setImageUrl( subjectCategoryDtO.getImageUrl() );
        subjectCategoryBo.setParentId( subjectCategoryDtO.getParentId() );

        return subjectCategoryBo;
    }

    @Override
    public List<SubjectCategoryDto> convertCategoryToDTOList(List<SubjectCategoryBo> subjectCategoryBo) {
        if ( subjectCategoryBo == null ) {
            return null;
        }

        List<SubjectCategoryDto> list = new ArrayList<SubjectCategoryDto>( subjectCategoryBo.size() );
        for ( SubjectCategoryBo subjectCategoryBo1 : subjectCategoryBo ) {
            list.add( subjectCategoryBoToSubjectCategoryDto( subjectCategoryBo1 ) );
        }

        return list;
    }

    protected SubjectCategoryDto subjectCategoryBoToSubjectCategoryDto(SubjectCategoryBo subjectCategoryBo) {
        if ( subjectCategoryBo == null ) {
            return null;
        }

        SubjectCategoryDto subjectCategoryDto = new SubjectCategoryDto();

        subjectCategoryDto.setId( subjectCategoryBo.getId() );
        subjectCategoryDto.setCategoryName( subjectCategoryBo.getCategoryName() );
        subjectCategoryDto.setCategoryType( subjectCategoryBo.getCategoryType() );
        subjectCategoryDto.setImageUrl( subjectCategoryBo.getImageUrl() );
        subjectCategoryDto.setParentId( subjectCategoryBo.getParentId() );

        return subjectCategoryDto;
    }
}
