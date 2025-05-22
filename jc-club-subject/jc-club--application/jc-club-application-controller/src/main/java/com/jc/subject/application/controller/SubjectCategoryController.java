package com.jc.subject.application.controller;


import com.google.common.base.Preconditions;
import com.jc.subject.application.convert.SubjectCategroyDTOConvert;
import com.jc.subject.application.dto.SubjectCategoryDto;
import com.jc.subject.common.entity.Result;
import com.jc.subject.domain.entity.SubjectCategoryBo;
import com.jc.subject.domain.service.SubjectCategoryDomainService;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;


/**
 * 刷题模块
 */
@RestController
@RequestMapping("/subject/category")
@Slf4j
public class SubjectCategoryController {

    @Resource
    private SubjectCategoryDomainService subjectCategoryDomainService;

    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody SubjectCategoryDto subjectCategoryDto) {
        try {
            Preconditions.checkNotNull(subjectCategoryDto.getCategoryType(),"分类类型不能为空");
            Preconditions.checkArgument(!StringUtils.isBlank(subjectCategoryDto.getCategoryName()),"分类名称不能为空");
            Preconditions.checkNotNull(subjectCategoryDto.getParentId(),"分类父级id不能为空");

            SubjectCategoryBo subjectCategoryBo = SubjectCategroyDTOConvert.INSTANCE.convertDTOToCategory(subjectCategoryDto);
            subjectCategoryDomainService.add(subjectCategoryBo);
            return Result.ok(true);
        } catch (Exception e) {
            log.error("SubjectCategoryController.add.error:{}",e.getMessage(), e);
            return Result.fail(e.getMessage());
        }
    }

    @PostMapping("/queryPrimaryCategory")
    public Result<List<SubjectCategoryDto>> queryPrimaryCategory(@RequestBody SubjectCategoryDto subjectCategoryDto) {
        try {
            SubjectCategoryBo subjectCategoryBo = SubjectCategroyDTOConvert.INSTANCE.convertDTOToCategory(subjectCategoryDto);
            List<SubjectCategoryBo> subjectCategoryBos = subjectCategoryDomainService.queryCategory(subjectCategoryBo);
            List<SubjectCategoryDto> subjectCategoryDtos = SubjectCategroyDTOConvert.INSTANCE.convertCategoryToDTOList(subjectCategoryBos);
            return Result.ok(subjectCategoryDtos);
        } catch (Exception e) {
            log.error("SubjectCategoryController.queryPrimaryCategory.queryPrimaryCategory:{}", e.getMessage(), e);
            return Result.fail("查询失败");
        }
    }

    @PostMapping("/queryCategoryByPrimary")
    public Result<List<SubjectCategoryDto>> queryCategoryByPrimary(@RequestBody SubjectCategoryDto subjectCategoryDto) {
        try {
            Preconditions.checkNotNull(subjectCategoryDto.getParentId(),"分类父级id不能为空");
            SubjectCategoryBo subjectCategoryBo = SubjectCategroyDTOConvert.INSTANCE.convertDTOToCategory(subjectCategoryDto);
            List<SubjectCategoryBo> subjectCategoryBos = subjectCategoryDomainService.queryCategory(subjectCategoryBo);
            List<SubjectCategoryDto> subjectCategoryDtos = SubjectCategroyDTOConvert.INSTANCE.convertCategoryToDTOList(subjectCategoryBos);
            return Result.ok(subjectCategoryDtos);
        } catch (Exception e) {
            log.error("SubjectCategoryController.queryCategoryByPrimary.queryCategoryByPrimary:{}", e.getMessage(), e);
            return Result.fail("查询失败");
        }
    }


    @PostMapping("/update")
    public Result<Boolean> update(@RequestBody SubjectCategoryDto subjectCategoryDto) {
        try {
            SubjectCategoryBo subjectCategoryBo = SubjectCategroyDTOConvert.INSTANCE.convertDTOToCategory(subjectCategoryDto);
            Boolean result = subjectCategoryDomainService.update(subjectCategoryBo);
            return Result.ok(result);
        } catch (Exception e) {
            log.error("SubjectCategoryController.update.update:{}", e.getMessage(), e);
            return Result.fail("更新失败");
        }
    }

    @PostMapping("/delete")
    public Result<Boolean> delete(@RequestBody SubjectCategoryDto subjectCategoryDto) {
        try {
            SubjectCategoryBo subjectCategoryBo = SubjectCategroyDTOConvert.INSTANCE.convertDTOToCategory(subjectCategoryDto);
            Boolean result = subjectCategoryDomainService.delete(subjectCategoryBo);
            return Result.ok(result);
        } catch (Exception e) {
            log.error("SubjectCategoryController.delete.delete:{}", e.getMessage(), e);
            return Result.fail("删除失败");
        }
    }
}
