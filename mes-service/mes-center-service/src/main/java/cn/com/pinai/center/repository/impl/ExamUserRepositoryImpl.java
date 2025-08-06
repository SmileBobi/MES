
package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ExamUserDO;
import cn.com.pinai.center.bean.entity.ExamUserEntity;
import cn.com.pinai.center.bean.entity.ExamUserQueryEntity;
import cn.com.pinai.center.converter.ExamUserConverter;
import cn.com.pinai.center.mapper.ExamUserMapper;
import cn.com.pinai.center.repository.ExamUserRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ExamPaperStatusEnum;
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
 * @description 用户试卷repository接口实现类
 */

@Repository
public class ExamUserRepositoryImpl extends ServiceImpl<ExamUserMapper, ExamUserDO> implements ExamUserRepository {

    @Resource
    private ExamUserConverter converter;

    @Resource
    private ExamUserMapper mapper;

    @Override
    public boolean add(ExamUserEntity examUserEntity) {
        ExamUserDO examUserDO = converter.entityToDo(examUserEntity);
        return super.save(examUserDO);
    }

    @Override
    public PageResult<ExamUserEntity> pageQuery(ExamUserQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ExamUserDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        // 该列表数据只加载当前登录人员的试卷数据
        queryWrapper.eq(ExamUserDO::getUserId, TokenHelper.getUserId());
        queryWrapper.orderByDesc(ExamUserDO::getCreateTime);
        Page<ExamUserDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<ExamUserDO> pageResult = super.page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public boolean updateExamUserEntity(ExamUserEntity examUserEntity) {
        LambdaUpdateWrapper<ExamUserDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ExamUserDO::getId, examUserEntity.getId());
        updateWrapper.set(ExamUserDO::getExamStatus, examUserEntity.getExamStatus());
        updateWrapper.set(ExamUserDO::getStartTime, examUserEntity.getStartTime());
        updateWrapper.set(ExamUserDO::getEndTime, examUserEntity.getEndTime());
        updateWrapper.set(ExamUserDO::getUpdateTime, new Date());
        updateWrapper.set(ExamUserDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new ExamUserDO(), updateWrapper);
    }

    @Override
    public ExamUserEntity getOneById(Long id) {
        LambdaQueryWrapper<ExamUserDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamUserDO::getId, id);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ExamUserEntity getOneByIds(String userId, String paperId) {
        LambdaQueryWrapper<ExamUserDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamUserDO::getUserId, userId);
        queryWrapper.eq(ExamUserDO::getPaperId, paperId);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ExamUserEntity findByUserIdAndPaperId(String userId, String paperId) {
        LambdaQueryWrapper<ExamUserDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamUserDO::getUserId, userId);
        queryWrapper.eq(ExamUserDO::getPaperId, paperId);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean updateUserExamStatusByPaperId(String paperId, String status) {
        LambdaUpdateWrapper<ExamUserDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ExamUserDO::getPaperId, paperId);
        updateWrapper.set(ExamUserDO::getExamStatus, status);
        updateWrapper.set(ExamUserDO::getPaperStatus, ExamPaperStatusEnum.ALREADY_COLLECTED.getStatus());
        updateWrapper.set(ExamUserDO::getUpdateTime, new Date());
        updateWrapper.set(ExamUserDO::getUpdateUser, TokenHelper.getUserId());
        return super.update(new ExamUserDO(), updateWrapper);
    }

    @Override
    public List<ExamUserEntity> findByPaperIdAndStatus(String paperId, String status) {
        LambdaQueryWrapper<ExamUserDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ExamUserDO::getPaperId, paperId);
        queryWrapper.ne(ExamUserDO::getExamStatus, status);
        return converter.dosToEntities(super.list(queryWrapper));
    }

}
