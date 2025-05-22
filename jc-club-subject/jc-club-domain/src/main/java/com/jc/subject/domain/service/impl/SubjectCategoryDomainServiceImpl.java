package com.jc.subject.domain.service.impl;

import com.alibaba.fastjson.JSON;
import com.jc.subject.common.enums.IsDeletedEnum;
import com.jc.subject.domain.convert.SubjectCategroyBoConvert;
import com.jc.subject.domain.entity.SubjectCategoryBo;
import com.jc.subject.domain.service.SubjectCategoryDomainService;
import com.jc.subject.infra.basic.entity.SubjectCategory;
import com.jc.subject.infra.basic.service.SubjectCategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;

@Service
@Slf4j
public class SubjectCategoryDomainServiceImpl implements SubjectCategoryDomainService {

    @Resource
    private SubjectCategoryService subjectCategoryService;

    @Override
    public void add(SubjectCategoryBo subjectCategoryBo) {
        SubjectCategory subjectCategory = SubjectCategroyBoConvert.INSTANCE.convertBoToCategory(subjectCategoryBo);
        subjectCategory.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        subjectCategoryService.insert(subjectCategory);
    }

    @Override
    public List<SubjectCategoryBo> queryCategory(SubjectCategoryBo subjectCategoryBo) {
        SubjectCategory subjectCategory = SubjectCategroyBoConvert.INSTANCE.convertBoToCategory(subjectCategoryBo);
        subjectCategory.setIsDeleted(IsDeletedEnum.UN_Deleted.getCode());
        List<SubjectCategory> subjectCategories =subjectCategoryService.queryCategory(subjectCategory);
        List<SubjectCategoryBo> subjectCategoryBos = SubjectCategroyBoConvert.INSTANCE.convertBoToCategoryList(subjectCategories);
        if (log.isInfoEnabled()){
            log.info("SubjectCategoryDomainServiceImpl.queryCategory.subjectCategoryBos:{}", JSON.toJSONString(subjectCategoryBos));
        }
        return subjectCategoryBos;
    }

    @Override
    public Boolean update(SubjectCategoryBo subjectCategoryBo) {
        SubjectCategory subjectCategory = SubjectCategroyBoConvert.INSTANCE.convertBoToCategory(subjectCategoryBo);
        int update = subjectCategoryService.update(subjectCategory);
        return update > 0;
    }

    @Override
    public Boolean delete(SubjectCategoryBo subjectCategoryBo) {
        SubjectCategory subjectCategory = SubjectCategroyBoConvert.INSTANCE.convertBoToCategory(subjectCategoryBo);
        subjectCategory.setIsDeleted(IsDeletedEnum.Deleted.getCode());
        int update = subjectCategoryService.update(subjectCategory);
        return update > 0;
    }
}
