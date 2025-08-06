
package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ExamPaperDO;
import cn.com.pinai.center.bean.entity.ExamPaperEntity;
import cn.com.pinai.center.bean.entity.ExamPaperQueryEntity;
import cn.com.pinai.center.converter.ExamPaperConverter;
import cn.com.pinai.center.mapper.ExamPaperMapper;
import cn.com.pinai.center.repository.ExamPaperRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;

/**
 * @author ljz
 * @date 2024/10/11
 * @description 试卷respository接口实现类
 */

@Repository
public class ExamPaperRepositoryImpl extends ServiceImpl<ExamPaperMapper, ExamPaperDO> implements ExamPaperRepository {

    @Resource
    private ExamPaperConverter converter;

    @Resource
    private ExamPaperMapper mapper;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public boolean add(ExamPaperEntity entity) {
        ExamPaperDO entityToDo = converter.entityToDo(entity);
        return super.save(entityToDo);
    }

    @Override
    public PageResult<ExamPaperEntity> pageQuery(ExamPaperQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ExamPaperDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(ExamPaperDO::getCreateTime);
        Page<ExamPaperDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<ExamPaperDO> pageResult = super.page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public boolean delete(String id) {
        LambdaQueryWrapper<ExamPaperDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamPaperDO::getId, id);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean edit(ExamPaperEntity entity) {
        LambdaUpdateWrapper<ExamPaperDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ExamPaperDO::getPaperId, entity.getPaperId());
        updateWrapper.set(ExamPaperDO::getPaperName, entity.getPaperName());
        updateWrapper.set(ExamPaperDO::getPaperConfig, entity.getPaperConfig());
        updateWrapper.set(ExamPaperDO::getQuestionCount, entity.getQuestionCount());
        updateWrapper.set(ExamPaperDO::getExamDuration, entity.getExamDuration());
        updateWrapper.set(ExamPaperDO::getUpdateTime, new Date());
        updateWrapper.set(ExamPaperDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new ExamPaperDO(), updateWrapper);
    }

    @Override
    public ExamPaperEntity getOneByPaperName(String paperName) {
        LambdaQueryWrapper<ExamPaperDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamPaperDO::getPaperName, paperName);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ExamPaperEntity getOneByPaperId(String paperId) {
        LambdaQueryWrapper<ExamPaperDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamPaperDO::getPaperId, paperId);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ExamPaperEntity getOneByPaperNameExcludePaperId(String paperName, String paperId) {
        LambdaQueryWrapper<ExamPaperDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamPaperDO::getPaperName, paperName);
        if (StrUtil.isNotEmpty(paperId)){
            queryWrapper.ne(ExamPaperDO::getPaperId, paperId);
        }
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ExamPaperEntity getOneById(String id) {
        return converter.doToEntity(super.getById(id));
    }

    @Override
    public boolean savePendingUserIds(String paperId, String pendingUserIds, Integer userCount) {
        LambdaUpdateWrapper<ExamPaperDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ExamPaperDO::getPaperId, paperId);
        updateWrapper.set(ExamPaperDO::getPendingUserIds, pendingUserIds);
        updateWrapper.set(ExamPaperDO::getUserCount, userCount);
        updateWrapper.set(ExamPaperDO::getUpdateTime, new Date());
        updateWrapper.set(ExamPaperDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new ExamPaperDO(), updateWrapper);
    }

    @Override
    public boolean updatePaperStatus(String paperId, String status) {
        LambdaUpdateWrapper<ExamPaperDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ExamPaperDO::getPaperId, paperId);
        updateWrapper.set(ExamPaperDO::getStatus, status);
        updateWrapper.set(ExamPaperDO::getUpdateTime, new Date());
        updateWrapper.set(ExamPaperDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new ExamPaperDO(), updateWrapper);
    }
}
