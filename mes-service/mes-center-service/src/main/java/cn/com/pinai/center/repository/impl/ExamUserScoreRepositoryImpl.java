
package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ExamUserScoreDO;
import cn.com.pinai.center.bean.entity.ExamUserScoreEntity;
import cn.com.pinai.center.bean.entity.ExamUserScoreQueryEntity;
import cn.com.pinai.center.converter.ExamUserScoreConverter;
import cn.com.pinai.center.mapper.ExamUserScoreMapper;
import cn.com.pinai.center.repository.ExamUserScoreRepository;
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
import java.math.BigDecimal;
import java.util.Date;

/**
 * @author ljz
 * @date 2024/10/15
 * @description 员工成绩repository接口实现类
 */

@Repository
public class ExamUserScoreRepositoryImpl extends ServiceImpl<ExamUserScoreMapper, ExamUserScoreDO> implements ExamUserScoreRepository {

    @Resource
    private ExamUserScoreConverter converter;

    @Resource
    private ExamUserScoreMapper mapper;

    @Override
    public boolean add(ExamUserScoreEntity entity) {
        ExamUserScoreDO entityToDoO = converter.entityToDo(entity);
        return super.save(entityToDoO);
    }

    @Override
    public PageResult<ExamUserScoreEntity> pageQuery(ExamUserScoreQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ExamUserScoreDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(ExamUserScoreDO::getCreateTime);
        Page<ExamUserScoreDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<ExamUserScoreDO> pageResult = super.page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<ExamUserScoreDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamUserScoreDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(ExamUserScoreEntity entity) {
        LambdaUpdateWrapper<ExamUserScoreDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ExamUserScoreDO::getUserId, entity.getUserId());
        updateWrapper.eq(ExamUserScoreDO::getPaperId, entity.getPaperId());
        updateWrapper.set(ExamUserScoreDO::getScore, entity.getScore());
        updateWrapper.set(ExamUserScoreDO::getExamTime, new Date());
        updateWrapper.set(ExamUserScoreDO::getUpdateTime, new Date());
        updateWrapper.set(ExamUserScoreDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new ExamUserScoreDO(), updateWrapper);
    }

    @Override
    public ExamUserScoreEntity getScore(String userId, String paperId) {
        ExamUserScoreDO scoreDO = mapper.selectOne(Wrappers.lambdaQuery(ExamUserScoreDO.class)
                .eq(ExamUserScoreDO::getUserId, userId)
                .eq(ExamUserScoreDO::getPaperId, paperId));
        return converter.doToEntity(scoreDO);
    }

    @Override
    public ExamUserScoreEntity getOneByIds(String userId, String paperId) {
        ExamUserScoreDO scoreDO = mapper.selectOne(Wrappers.lambdaQuery(ExamUserScoreDO.class)
                .eq(ExamUserScoreDO::getUserId, userId)
                .eq(ExamUserScoreDO::getPaperId, paperId));
        return converter.doToEntity(scoreDO);
    }

    @Override
    public boolean updateUserScore(String userId, String paperId, BigDecimal totalScore) {
        LambdaUpdateWrapper<ExamUserScoreDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ExamUserScoreDO::getUserId, userId);
        updateWrapper.eq(ExamUserScoreDO::getPaperId, paperId);
        updateWrapper.set(ExamUserScoreDO::getScore, totalScore);
        updateWrapper.set(ExamUserScoreDO::getExamTime, new Date());
        updateWrapper.set(ExamUserScoreDO::getUpdateTime, new Date());
        updateWrapper.set(ExamUserScoreDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new ExamUserScoreDO(), updateWrapper);
    }
}
