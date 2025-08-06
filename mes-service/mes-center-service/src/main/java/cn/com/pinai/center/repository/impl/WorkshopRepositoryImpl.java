package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.WorkshopDO;
import cn.com.pinai.center.bean.entity.WorkshopEntity;
import cn.com.pinai.center.bean.entity.WorkshopQueryEntity;
import cn.com.pinai.center.converter.WorkshopConverter;
import cn.com.pinai.center.mapper.WorkshopMapper;
import cn.com.pinai.center.repository.WorkshopRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class WorkshopRepositoryImpl extends ServiceImpl<WorkshopMapper, WorkshopDO> implements WorkshopRepository {
    @Resource
    private WorkshopConverter workshopConverter;

    @Override
    public void add(WorkshopEntity workshopEntity) {
        super.save(workshopConverter.entityToDo(workshopEntity));
    }

    @Override
    public void edit(WorkshopEntity workshopEntity) {
        LambdaUpdateWrapper<WorkshopDO> updateWrapper = Wrappers.lambdaUpdate();
        WorkshopDO workshopDO = workshopConverter.entityToDo(workshopEntity);
        updateWrapper.eq(WorkshopDO::getWorkshopId, workshopDO.getWorkshopId());
        updateWrapper.set(WorkshopDO::getName, workshopDO.getName());
        updateWrapper.set(WorkshopDO::getRemark, workshopDO.getRemark());
        updateWrapper.set(WorkshopDO::getFactoryId, workshopDO.getFactoryId());
        updateWrapper.set(WorkshopDO::getFactoryName, workshopDO.getFactoryName());
        super.update(updateWrapper);
    }

    @Override
    public boolean delete(String workshopId) {
        LambdaQueryWrapper<WorkshopDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(WorkshopDO::getWorkshopId, workshopId);
        return super.remove(wrapper);
    }

    @Override
    public PageResult<WorkshopEntity> pageQuery(WorkshopQueryEntity workshopQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<WorkshopDO> wrapper = MybatisQueryHelper.buildQueryWrapper(workshopQueryEntity);
        wrapper.orderByDesc(WorkshopDO::getCreateTime);
        Page<WorkshopDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return workshopConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public List<WorkshopEntity> allWorkshop() {
        LambdaQueryWrapper<WorkshopDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(WorkshopDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return workshopConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public Boolean getResultByFactoryId(String factoryId) {
        LambdaQueryWrapper<WorkshopDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(WorkshopDO::getFactoryId, factoryId);
        return CollUtil.isNotEmpty(list(wrapper));
    }

    @Override
    public Boolean editStatus(String workshopId, Integer status) {
        LambdaUpdateWrapper<WorkshopDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.set(WorkshopDO::getStatus, status);
        return commonEdit(updateWrapper, workshopId);
    }

    @Override
    public Boolean review(String workshopId) {
        return this.editStatus(workshopId, ReviewStatusEnum.SUCCEED.getStatus());
    }

    @Override
    public Boolean againstReview(String workshopId) {
        return this.editStatus(workshopId, ReviewStatusEnum.FAIL.getStatus());
    }

    @Override
    public WorkshopEntity getEntityByWorkshopId(String workshopId) {
        LambdaQueryWrapper<WorkshopDO> queryWrapper = Wrappers.lambdaQuery(WorkshopDO.class);
        return workshopConverter.doToEntity(super.getOne(queryWrapper.eq(WorkshopDO::getWorkshopId, workshopId)));
    }

    private boolean commonEdit(LambdaUpdateWrapper<WorkshopDO> updateWrapper, String workshopId) {
        updateWrapper.eq(WorkshopDO::getWorkshopId, workshopId);
        return super.update(new WorkshopDO(),updateWrapper);
    }
}
