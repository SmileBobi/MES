
package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.req.ExamQuestionAnswerReq;
import cn.com.pinai.center.bean.dataobject.ExamAnswerDO;
import cn.com.pinai.center.bean.entity.ExamAnswerEntity;
import cn.com.pinai.center.bean.entity.ExamAnswerQueryEntity;
import cn.com.pinai.center.converter.ExamAnswerConverter;
import cn.com.pinai.center.mapper.ExamAnswerMapper;
import cn.com.pinai.center.repository.ExamAnswerRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工答题repository接口实现类
 */

@Repository
public class ExamAnswerRepositoryImpl extends ServiceImpl<ExamAnswerMapper, ExamAnswerDO> implements ExamAnswerRepository {

    @Resource
    private ExamAnswerConverter converter;

    @Resource
    private ExamAnswerMapper mapper;

    @Override
    public boolean add(ExamAnswerEntity entity) {
        ExamAnswerDO entityToDoO = converter.entityToDo(entity);
        return super.save(entityToDoO);
    }

    @Override
    public PageResult<ExamAnswerEntity> pageQuery(ExamAnswerQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ExamAnswerDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(ExamAnswerDO::getCreateTime);
        Page<ExamAnswerDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<ExamAnswerDO> pageResult = super.page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<ExamAnswerDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamAnswerDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(ExamQuestionAnswerReq req, ExamAnswerEntity entity) {
        LambdaUpdateWrapper<ExamAnswerDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ExamAnswerDO::getUserId, req.getUserId());
        updateWrapper.eq(ExamAnswerDO::getPaperId, req.getPaperId());
        updateWrapper.eq(ExamAnswerDO::getQuestionId, req.getQuestionId());
        updateWrapper.set(ExamAnswerDO::getAnswerContent, entity.getAnswerContent());
        updateWrapper.set(ExamAnswerDO::getUpdateTime, new Date());
        updateWrapper.set(ExamAnswerDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new ExamAnswerDO(), updateWrapper);
    }

    @Override
    public ExamAnswerEntity findByUserIdAndPaperIdAndQuestionId(String userId, String paperId, String questionId) {
        LambdaQueryWrapper<ExamAnswerDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamAnswerDO::getUserId, userId);
        queryWrapper.eq(ExamAnswerDO::getPaperId, paperId);
        queryWrapper.eq(ExamAnswerDO::getQuestionId, questionId);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<ExamAnswerEntity> findByUserIdAndPaperId(String userId, String paperId) {
        LambdaQueryWrapper<ExamAnswerDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamAnswerDO::getUserId, userId);
        queryWrapper.eq(ExamAnswerDO::getPaperId, paperId);
        return converter.dosToEntities(super.list(queryWrapper));
    }
}
