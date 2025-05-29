package com.jc.subject.application.controller;

import com.google.common.base.Preconditions;
import com.jc.subject.application.convert.SubjectInfoDTOConvert;
import com.jc.subject.application.dto.SubjectInfoDTO;
import com.jc.subject.common.entity.PageResult;
import com.jc.subject.common.entity.Result;
import com.jc.subject.domain.bo.SubjectInfoBO;
import com.jc.subject.domain.convert.SubjectInfoBoConvert;
import com.jc.subject.domain.service.SubjectInfoDomainService;
import com.jc.subject.infra.basic.entity.SubjectCategory;
import com.jc.subject.infra.basic.entity.SubjectInfo;
import com.jc.subject.infra.basic.service.SubjectCategoryService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@Slf4j
@RequestMapping("/subject")
public class SubjectController {

    @Resource
    private SubjectInfoDomainService subjectInfoDomainService;

    @PostMapping("/add")
    public Result<Boolean> add(@RequestBody SubjectInfoDTO subjectInfoDTO){
        try {
            if ((log.isInfoEnabled())){
                log.info("SubjectController.add.subjectInfoDTO:{}",subjectInfoDTO);
            }
            Preconditions.checkNotNull(subjectInfoDTO.getSubjectDifficult(),"难度不能为空");
            Preconditions.checkArgument(!StringUtils.isBlank(subjectInfoDTO.getSubjectName()),"题目名称不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getSubjectType(),"题目类型不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getSubjectScore(),"题目分数不能为空");
            Preconditions.checkArgument(!CollectionUtils.isEmpty(subjectInfoDTO.getCategoryIds()),"题目id不能为空");
            Preconditions.checkArgument(!CollectionUtils.isEmpty(subjectInfoDTO.getLabelIds()),"标签id不能为空");
            SubjectInfoBO subjectInfoBO = SubjectInfoDTOConvert.INSTANCE.convertDTOToBo(subjectInfoDTO);
            subjectInfoDomainService.add(subjectInfoBO);
            return Result.ok(true);
        } catch (Exception e) {
            log.error("SubjectController.add.error:{}",e.getMessage(), e);
            return Result.fail("题目增加失败");
        }
    }

    @PostMapping("/getSubjectPage")
    public Result<PageResult<SubjectInfoDTO>> getSubjectPage(@RequestBody SubjectInfoDTO subjectInfoDTO){
        try {
            if ((log.isInfoEnabled())){
                log.info("SubjectController.getSubjectPage.subjectInfoDTO:{}",subjectInfoDTO);
            }
            Preconditions.checkNotNull(subjectInfoDTO.getCategoryId(),"分类id不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getLabelId(),"标签id不能为空");
            SubjectInfoBO subjectInfoBO = SubjectInfoDTOConvert.INSTANCE.convertDTOToBo(subjectInfoDTO);
            PageResult<SubjectInfoBO> pageResult = subjectInfoDomainService.getSubjectPage(subjectInfoBO);
            return Result.ok(true);
        } catch (Exception e) {
            log.error("SubjectController.getSubjectPage.error:{}",e.getMessage(), e);
            return Result.fail("分页失败");
        }
    }

    @PostMapping("/querySubjectInfo")
    public Result<PageResult<SubjectInfoDTO>> querySubjectInfo(@RequestBody SubjectInfoDTO subjectInfoDTO){
        try {
            if ((log.isInfoEnabled())){
                log.info("SubjectController.querySubjectInfo.subjectInfoDTO:{}",subjectInfoDTO);
            }
            Preconditions.checkNotNull(subjectInfoDTO.getId(),"题目id不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getCategoryId(),"分类id不能为空");
            Preconditions.checkNotNull(subjectInfoDTO.getLabelId(),"标签id不能为空");
            SubjectInfoBO subjectInfoBO = SubjectInfoDTOConvert.INSTANCE.convertDTOToBo(subjectInfoDTO);
            SubjectInfoBO bo = subjectInfoDomainService.querySubjectInfo(subjectInfoBO);
            SubjectInfoDTO dto = SubjectInfoDTOConvert.INSTANCE.convertBoToDTO(bo);
            return Result.ok(dto);
        } catch (Exception e) {
            log.error("SubjectController.getSubjectPage.error:{}",e.getMessage(), e);
            return Result.fail("分页失败");
        }
    }
}
