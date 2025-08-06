package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.AppearanceCheckDO;
import cn.com.pinai.center.bean.entity.AppearanceCheckEntity;
import cn.com.pinai.center.bean.entity.AppearanceCheckQueryEntity;
import cn.com.pinai.center.converter.AppearanceCheckConverter;
import cn.com.pinai.center.mapper.AppearanceCheckMapper;
import cn.com.pinai.center.repository.AppearanceCheckRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
    * 外形校验记录表 数据操作层
    * </p>
*
* @author pinai
* @since 2024-07-11 10:45:08
*/
@Repository
public class AppearanceCheckRepositoryImpl extends ServiceImpl<AppearanceCheckMapper, AppearanceCheckDO> implements
AppearanceCheckRepository {

    @Resource
    private AppearanceCheckConverter appearanceCheckConverter;

    @Override
    public boolean add(AppearanceCheckEntity appearanceCheckEntity) {
        AppearanceCheckDO appearanceCheckDO = appearanceCheckConverter.entityToDo
(appearanceCheckEntity);
        return super.save(appearanceCheckDO);
    }

    @Override
    public boolean edit(AppearanceCheckEntity appearanceCheckEntity) {
        LambdaUpdateWrapper<AppearanceCheckDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new AppearanceCheckDO(), updateWrapper);
    }

    @Override
    public PageResult<AppearanceCheckEntity> pageQuery(AppearanceCheckQueryEntity appearanceCheckQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<AppearanceCheckDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(appearanceCheckQueryEntity);
        queryWrapper.orderByDesc(AppearanceCheckDO::getCreateTime);
        Page<AppearanceCheckDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return appearanceCheckConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<AppearanceCheckEntity> list(AppearanceCheckQueryEntity appearanceCheckQueryEntity) {
        LambdaQueryWrapper<AppearanceCheckDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(appearanceCheckQueryEntity);
        return appearanceCheckConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public Boolean addBatch(List<AppearanceCheckEntity> appearanceCheckEntities) {
        List<AppearanceCheckDO> dolist = appearanceCheckConverter.entitiesToDos(appearanceCheckEntities);
        return super.saveBatch(dolist);
    }

    @Override
    public List<AppearanceCheckEntity> listQuery(AppearanceCheckQueryEntity appearanceCheckQueryEntity) {
        LambdaQueryWrapper<AppearanceCheckDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(appearanceCheckQueryEntity);
        queryWrapper.orderByDesc(AppearanceCheckDO::getCreateTime);
        return appearanceCheckConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public AppearanceCheckEntity getByTurnoverLabel(String turnoverLabel, Integer cuNum) {
        LambdaQueryWrapper<AppearanceCheckDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(AppearanceCheckDO::getTurnoverLabel, turnoverLabel);
        queryWrapper.eq(AppearanceCheckDO::getCu, cuNum);
        return appearanceCheckConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<AppearanceCheckEntity> getByFilmTurnoverLabel(String turnoverLabel) {
        LambdaQueryWrapper<AppearanceCheckDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.and(wrapper -> wrapper
                .eq(AppearanceCheckDO::getFilmTurnoverLabel, turnoverLabel)
                .or()
                .eq(AppearanceCheckDO::getFilmTurnoverLabel2, turnoverLabel)
                .or()
                .eq(AppearanceCheckDO::getFilmTurnoverLabel3, turnoverLabel)
                .or()
                .eq(AppearanceCheckDO::getFilmTurnoverLabel4, turnoverLabel));
        return appearanceCheckConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateUseNum(String turnoverLabel, Integer cuNum) {
        LambdaUpdateWrapper<AppearanceCheckDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(AppearanceCheckDO::getTurnoverLabel,turnoverLabel);
        updateWrapper.eq(AppearanceCheckDO::getCu,cuNum);
        updateWrapper.setSql("use_num = use_num + " + 1);
        return super.update(new AppearanceCheckDO(), updateWrapper);
    }

    @Override
    public List<AppearanceCheckDO> getOneByFilmTurnoverLabelAndMaterialCode(String filmTurnoverLabel, String materialCode,Integer cu) {
        return super.list(new LambdaQueryWrapper<AppearanceCheckDO>()
                .eq(AppearanceCheckDO::getFilmTurnoverLabel,filmTurnoverLabel)
                .eq(AppearanceCheckDO::getMaterialCode,materialCode));
    }
}