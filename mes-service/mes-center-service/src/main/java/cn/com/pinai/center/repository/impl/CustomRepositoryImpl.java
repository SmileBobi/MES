package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.CustomDO;
import cn.com.pinai.center.bean.entity.CustomEntity;
import cn.com.pinai.center.bean.entity.CustomImportEntity;
import cn.com.pinai.center.bean.entity.CustomQueryEntity;
import cn.com.pinai.center.converter.CustomConverter;
import cn.com.pinai.center.mapper.CustomMapper;
import cn.com.pinai.center.repository.CustomRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.IdGenerator;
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
 */
@Repository
public class CustomRepositoryImpl
        extends ServiceImpl<CustomMapper, CustomDO>
        implements CustomRepository {

    @Resource
    private CustomConverter customConverter;

    @Resource
    private CustomMapper customMapper;

    @Resource
    private IdGenerator idGenerator;

    @Override
    public void add(CustomEntity customEntity) {
        CustomDO CustomDO = customConverter.entityToDo(customEntity);
        super.save(CustomDO);
    }

    @Override
    public PageResult<CustomEntity> pageQuery(CustomQueryEntity customQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<CustomDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(customQueryEntity);
        queryWrapper.orderByDesc(CustomDO::getCreateTime);
        Page<CustomDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<CustomDO> pageResult = super.page(page, queryWrapper);
        return customConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public CustomEntity getOne(String code) {
        LambdaQueryWrapper<CustomDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CustomDO::getCode, code);
        return customConverter.doToEntity(super.getOne(queryWrapper));
    }
    @Override
    public CustomEntity getOneByCustomId(String customId) {
        LambdaQueryWrapper<CustomDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CustomDO::getCustomId, customId);
        return customConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<CustomEntity> customQueryAll() {
        LambdaQueryWrapper<CustomDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CustomDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        queryWrapper.orderByAsc(CustomDO::getCustomId);
        return customConverter.dosToEntities(customMapper.selectList(queryWrapper));
    }

    @Override
    public void delete(String code) {
        LambdaQueryWrapper<CustomDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CustomDO::getCode, code);
        super.remove(queryWrapper);
    }

    @Override
    public CustomEntity getByCode(String code) {
        LambdaQueryWrapper<CustomDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(CustomDO::getCode, code);
        return customConverter.doToEntity(customMapper.selectOne(queryWrapper));
    }

    @Override
    public boolean editImport(CustomImportEntity entity) {
        CustomDO customDo = customConverter.entityToDo(entity);
        LambdaUpdateWrapper<CustomDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CustomDO::getCode, customDo.getCode());
        updateWrapper.set(CustomDO::getCustomId, customDo.getCustomId());
        return super.update(updateWrapper);
    }

    @Override
    public boolean addImport(CustomImportEntity entity) {
        CustomDO customDo = customConverter.entityToDo(entity);
        customDo.setStatus(ReviewStatusEnum.FAIL.getStatus());
        customDo.setCode(idGenerator.generateCustomCode());
        return customMapper.insert(customDo) >= 0;
    }

    @Override
    public boolean audit(String code) {
        LambdaUpdateWrapper<CustomDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CustomDO::getCode, code);
        updateWrapper.eq(CustomDO::getStatus, ReviewStatusEnum.FAIL.getStatus());
        updateWrapper.set(CustomDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        updateWrapper.set(CustomDO::getCheckUser, TokenHelper.getUsername());
        updateWrapper.set(CustomDO::getCheckTime, new Date());
        return super.update(new CustomDO(), updateWrapper);
    }

    @Override
    public boolean cancelAudit(String code) {
        LambdaUpdateWrapper<CustomDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CustomDO::getCode, code);
        updateWrapper.eq(CustomDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        updateWrapper.set(CustomDO::getStatus, ReviewStatusEnum.FAIL.getStatus());
        return super.update(new CustomDO(), updateWrapper);
    }

    @Override
    public boolean edit(CustomEntity customEntity) {
        LambdaUpdateWrapper<CustomDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(CustomDO::getCode, customEntity.getCode());
        updateWrapper.set(CustomDO::getCustomId, customEntity.getCustomId());
        return super.update(new CustomDO(), updateWrapper);
    }
}
