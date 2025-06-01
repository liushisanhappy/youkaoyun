package com.jc.subject.domain.service.impl;

import com.alibaba.fastjson.JSON;
import com.jc.subject.common.entity.PageResult;
import com.jc.subject.common.enums.IsDeletedEnum;
import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.domain.bo.SubjectOptionBO;
import com.jc.subject.domain.convert.SubjectInfoBoConvert;
import com.jc.subject.domain.handler.subjcet.SubjectTypeHandler;
import com.jc.subject.domain.handler.subjcet.SubjectTypeHandlerFactory;
import com.jc.subject.domain.service.SubjectInfoDomainService;
import com.jc.subject.infra.basic.entity.SubjectInfo;
import com.jc.subject.infra.basic.entity.SubjectLabel;
import com.jc.subject.infra.basic.entity.SubjectMapping;
import com.jc.subject.infra.basic.service.SubjectInfoService;
import com.jc.subject.infra.basic.service.SubjectLabelService;
import com.jc.subject.infra.basic.service.SubjectMappingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class SubjectInfoDomainServiceImpl implements SubjectInfoDomainService {

    @Resource
    private SubjectInfoService  subjectInfoService;
    @Resource
    private SubjectTypeHandlerFactory subjectTypeHandlerFactory;
    @Resource
    private SubjectMappingService subjectMappingService;
    @Resource
    private SubjectLabelService subjectLabelService;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void add(SubjectInfoBO subjectInfoBO) {
        if (log.isInfoEnabled()){
            log.info("SubjectInfoDomainServiceImpl.add.subjectInfoBO:{}", JSON.toJSONString(subjectInfoBO));
        }
        SubjectInfo subjectInfo = SubjectInfoBoConvert.INSTANCE.convertBoToCategory(subjectInfoBO);
        subjectInfo.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        subjectInfoService.insert(subjectInfo);
        SubjectTypeHandler handle = subjectTypeHandlerFactory.getHandle(subjectInfoBO.getSubjectType());
        subjectInfoBO.setId(subjectInfo.getId());
        handle.add(subjectInfoBO);
        List<SubjectMapping> subjectMappingList= new LinkedList<>();
        List<Integer> categoryIds = subjectInfoBO.getCategoryIds();
        List<Integer> labelIds = subjectInfoBO.getLabelIds();
        categoryIds.forEach(categoryId -> {
            labelIds.forEach(labelId -> {
                SubjectMapping subjectMapping = new SubjectMapping();
                subjectMapping.setSubjectId(subjectInfo.getId());
                subjectMapping.setCategoryId(Long.valueOf(categoryId));
                subjectMapping.setLabelId(Long.valueOf(labelId));
                subjectMapping.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
                subjectMappingList.add(subjectMapping);
            });
        });
        subjectMappingService.batchInsert(subjectMappingList);
    }

    @Override
    public PageResult<SubjectInfoBO> getSubjectPage(SubjectInfoBO subjectInfoBO) {
        PageResult<SubjectInfoBO> pageResult = new PageResult<>();
        pageResult.setPageNo(subjectInfoBO.getPageNo());
        pageResult.setPageSize(subjectInfoBO.getPageSize());
        int start=  (subjectInfoBO.getPageNo()-1)*subjectInfoBO.getPageSize();
        SubjectInfo subjectInfo = SubjectInfoBoConvert.INSTANCE.convertBoToCategory(subjectInfoBO);
        int count =subjectInfoService.countByConditon(subjectInfo,subjectInfoBO.getCategoryId(),subjectInfoBO.getLabelId());
        if (count==0){
            return pageResult;
        }
        List<SubjectInfo> subjectInfoList = subjectInfoService.queryPage(subjectInfo,subjectInfoBO.getCategoryId(),subjectInfoBO.getLabelId()
                ,start, subjectInfoBO.getPageSize());
        List<SubjectInfoBO> subjectInfoBOS = SubjectInfoBoConvert.INSTANCE.convertBoToLabelList(subjectInfoList);
        pageResult.setRecords(subjectInfoBOS);
        pageResult.setTotal(count);
        return pageResult;
    }

    @Override
    public SubjectInfoBO querySubjectInfo(SubjectInfoBO subjectInfoBO) {
        SubjectInfo subjectInfo=subjectInfoService.queryById(subjectInfoBO.getId());
        SubjectTypeHandler handle = subjectTypeHandlerFactory.getHandle(subjectInfo.getSubjectType());
        SubjectOptionBO optionBO = handle.query(subjectInfoBO.getId().intValue());
        SubjectInfoBO bo = SubjectInfoBoConvert.INSTANCE.convertOptionToBo(optionBO,subjectInfo);
        SubjectMapping subjectMapping = new SubjectMapping();
        subjectMapping.setSubjectId(subjectInfo.getId());
        subjectMapping.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        List<SubjectMapping> subjectMappings =subjectMappingService.queryLabelId(subjectMapping);
        List<Long> labelIdList = subjectMappings.stream().map(SubjectMapping::getLabelId).collect(Collectors.toList());
        List<SubjectLabel> subjectLabels =subjectLabelService.batchQueryById(labelIdList);
        List<String> labelNames = subjectLabels.stream().map(SubjectLabel::getLabelName).collect(Collectors.toList());
        bo.setLabelName(labelNames);
        return bo;
    }
}
