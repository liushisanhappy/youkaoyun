package com.jc.subject.domain.service.impl;

import com.jc.subject.common.enums.CategoryTypeEnum;
import com.jc.subject.common.enums.IsDeletedEnum;
import com.jc.subject.domain.bo.SubjectLabelBO;
import com.jc.subject.domain.convert.SubjectLabelBoConvert;
import com.jc.subject.domain.service.SubjectLabelDomainService;
import com.jc.subject.infra.basic.entity.SubjectCategory;
import com.jc.subject.infra.basic.entity.SubjectLabel;
import com.jc.subject.infra.basic.entity.SubjectMapping;
import com.jc.subject.infra.basic.service.SubjectCategoryService;
import com.jc.subject.infra.basic.service.SubjectLabelService;
import com.jc.subject.infra.basic.service.SubjectMappingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SubjectLabelDomainServiceImpl implements SubjectLabelDomainService {

    @Resource
    private SubjectLabelService  subjectLabelService;
    @Resource
    private SubjectMappingService subjectMappingService;
    @Resource
    private SubjectCategoryService subjectCategoryService;

    @Override
    public Boolean add(SubjectLabelBO subjectLabelBO) {
        SubjectLabel subjectLabel = SubjectLabelBoConvert.INSTANCE.convertBoToCategory(subjectLabelBO);
        subjectLabel.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        int count = subjectLabelService.insert(subjectLabel);
        return count>0;
    }

    @Override
    public Boolean update(SubjectLabelBO subjectLabelBO) {
        SubjectLabel subjectLabel = SubjectLabelBoConvert.INSTANCE.convertBoToCategory(subjectLabelBO);
        int count = subjectLabelService.update(subjectLabel);
        return count>0;
    }

    @Override
    public Boolean delete(SubjectLabelBO subjectLabelBO) {
        SubjectLabel subjectLabel = SubjectLabelBoConvert.INSTANCE.convertBoToCategory(subjectLabelBO);
        subjectLabel.setIsDeleted(IsDeletedEnum.Deleted.getCode());
        int count = subjectLabelService.update(subjectLabel);
        return count>0;
    }

    @Override
    public List<SubjectLabelBO> queryCategoryById(SubjectLabelBO subjectLabelBO) {
        //如果是一级标签返回所有标签
        SubjectCategory subjectCategory = subjectCategoryService.queryById(subjectLabelBO.getCategoryId());
        if (CategoryTypeEnum.PRIMARY.getCode() == subjectCategory.getCategoryType()){
            SubjectLabel subjectLabel=new SubjectLabel();
            subjectLabel.setCategoryId(subjectLabelBO.getCategoryId());
            List<SubjectLabel> labelList= subjectLabelService.queryByCondtion(subjectLabel);
            List<SubjectLabelBO> subjectLabelBOS = SubjectLabelBoConvert.INSTANCE.convertLabelListToLabelBoList(labelList);
            return subjectLabelBOS;
        }
        Long categoryId = subjectLabelBO.getCategoryId();
        SubjectMapping subjectMapping = new SubjectMapping();
        subjectMapping.setCategoryId(categoryId);
        subjectMapping.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        List<SubjectMapping> subjectMappings =subjectMappingService.queryLabelId(subjectMapping);
        if (CollectionUtils.isEmpty(subjectMappings)){
            return Collections.emptyList();
        }
        List<Long> LabelIdList = subjectMappings.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
        List<SubjectLabel> subjectLabels =subjectLabelService.batchQueryById(LabelIdList);
        List<SubjectLabelBO> subjectLabelBOS=new ArrayList<>();
        subjectLabels.forEach(label->{
            SubjectLabelBO bo=new SubjectLabelBO();
            bo.setId(label.getId());
            bo.setLabelName(label.getLabelName());
            bo.setCategoryId(categoryId);
            bo.setSortNum(label.getSortNum());
            subjectLabelBOS.add(bo);
        });
        return subjectLabelBOS;
    }

}
