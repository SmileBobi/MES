package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ExamQuestionBankDO;
import cn.com.pinai.center.bean.entity.ExamPaperQuestionScoreDetailEntity;
import cn.com.pinai.center.bean.entity.ExamQuestionBankEntity;
import cn.com.pinai.center.bean.entity.ExamQuestionBankQueryEntity;
import cn.com.pinai.center.converter.ExamQuestionBankConverter;
import cn.com.pinai.center.mapper.ExamPaperQuestionMapper;
import cn.com.pinai.center.mapper.ExamQuestionBankMapper;
import cn.com.pinai.center.repository.ExamQuestionBankRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class ExamQuestionBankRepositoryImpl extends ServiceImpl<ExamQuestionBankMapper, ExamQuestionBankDO> implements ExamQuestionBankRepository {

    @Resource
    private ExamQuestionBankConverter converter;
    @Resource
    private ExamPaperQuestionMapper paperQuestionMapper;

    @Override
    public boolean add(ExamQuestionBankEntity entity) {
        ExamQuestionBankDO entityToDo = converter.entityToDo(entity);
        return super.save(entityToDo);
    }

    @Override
    public boolean batchAdd(List<ExamQuestionBankEntity> entities) {
        List<ExamQuestionBankDO> examQuestionBankDOS = converter.entitiesToDos(entities);
        return super.saveBatch(examQuestionBankDOS);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<ExamQuestionBankDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamQuestionBankDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public PageResult<ExamQuestionBankEntity> pageQuery(ExamQuestionBankQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ExamQuestionBankDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(ExamQuestionBankDO::getCreateTime);
        Page<ExamQuestionBankDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<ExamQuestionBankDO> pageResult = super.page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<String> selectQuestionByConditions(String questionType, String scopeId, String machineTypeName, Integer questionCount) {
        LambdaQueryWrapper<ExamQuestionBankDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ExamQuestionBankDO::getScopeId, scopeId);
        queryWrapper.eq(ExamQuestionBankDO::getMachineTypeName, machineTypeName);
        queryWrapper.eq(ExamQuestionBankDO::getQuestionType, questionType);
        queryWrapper.last("ORDER BY RAND() LIMIT " + questionCount);
        List<ExamQuestionBankEntity> list = converter.dosToEntities(super.list(queryWrapper));
        return Optional.ofNullable(list).orElse(Collections.emptyList()).stream().map(ExamQuestionBankEntity::getQuestionId).collect(Collectors.toList());
    }

    @Override
    public int countByType(String questionType, String machineTypeName, String scopeId) {
        LambdaQueryWrapper<ExamQuestionBankDO> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(ExamQuestionBankDO::getScopeId, scopeId);
        queryWrapper.eq(ExamQuestionBankDO::getQuestionType, questionType);
        queryWrapper.eq(ExamQuestionBankDO::getMachineTypeName, machineTypeName);
        return (int) super.count(queryWrapper);
    }

    @Override
    public ExamQuestionBankEntity getOneByQuestionId(String questionId) {
        ExamQuestionBankDO examQuestionBankDO = super.getOne(new LambdaQueryWrapper<ExamQuestionBankDO>().eq(ExamQuestionBankDO::getQuestionId, questionId));
        return converter.doToEntity(examQuestionBankDO);
    }

    @Override
    public ExamPaperQuestionScoreDetailEntity getOneByQuestionIdAndPaperId(String questionId, String paperId) {
        return paperQuestionMapper.getOneByQuestionIdAndPaperId(questionId, paperId);
    }
}
