package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.BoxNumberManagementDO;
import cn.com.pinai.center.bean.entity.BoxNumberManagementEntity;
import cn.com.pinai.center.bean.entity.BoxNumberManagementQueryEntity;
import cn.com.pinai.center.bean.entity.BoxNumberManagementUnbindEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.converter.BoxNumberManagementConverter;
import cn.com.pinai.center.mapper.BoxNumberManagementMapper;
import cn.com.pinai.center.repository.BoxNumberManagementRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.YesOrNotEnum;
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
 * @author ljz
 */
@Repository
public class BoxNumberManagementRepositoryImpl
        extends ServiceImpl<BoxNumberManagementMapper, BoxNumberManagementDO>
        implements BoxNumberManagementRepository {

    @Resource
    private BoxNumberManagementConverter boxNumberManagementConverter;

    @Resource
    private BoxNumberManagementMapper boxNumberManagementMapper;

    @Override
    public void add(BoxNumberManagementEntity boxNumberManagementEntity) {
        BoxNumberManagementDO boxNumberManagementDO = boxNumberManagementConverter.entityToDo(boxNumberManagementEntity);
        super.save(boxNumberManagementDO);
    }

    @Override
    public void edit(BoxNumberManagementEntity boxNumberManagementEntity) {
        LambdaUpdateWrapper<BoxNumberManagementDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(BoxNumberManagementDO::getBoxNumber, boxNumberManagementEntity.getBoxNumber());
        updateWrapper.set(BoxNumberManagementDO::getBoxNumber, boxNumberManagementEntity.getBoxNumber());
        updateWrapper.set(BoxNumberManagementDO::getStatus, boxNumberManagementEntity.getStatus());
        updateWrapper.set(BoxNumberManagementDO::getDaysAllowed, boxNumberManagementEntity.getDaysAllowed());
        updateWrapper.set(BoxNumberManagementDO::getUpdateTime, boxNumberManagementEntity.getUpdateTime());
        updateWrapper.set(BoxNumberManagementDO::getDateAllowed, boxNumberManagementEntity.getDateAllowed());
        super.update(updateWrapper);
    }

    @Override
    public PageResult<BoxNumberManagementEntity> pageQuery(BoxNumberManagementQueryEntity boxNumberManagementQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<BoxNumberManagementDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(boxNumberManagementQueryEntity);
        queryWrapper.orderByDesc(BoxNumberManagementDO::getCreateTime);
        Page<BoxNumberManagementDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<BoxNumberManagementDO> pageResult = super.page(page, queryWrapper);
        return boxNumberManagementConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public PageResult<BoxNumberManagementEntity> boxNumberManagementPageQuery(BoxNumberManagementQueryEntity boxNumberManagementQueryEntity) {
        LambdaQueryWrapper<BoxNumberManagementDO> wrapper = MybatisQueryHelper.buildQueryWrapper(boxNumberManagementQueryEntity);
        wrapper.orderByDesc(BoxNumberManagementDO::getCreateTime);
        Page<BoxNumberManagementDO> page = new Page<>(boxNumberManagementQueryEntity.getPageIndex(), boxNumberManagementQueryEntity.getPageSize());
        Page<BoxNumberManagementDO> pageResult = boxNumberManagementMapper.selectPage(page, wrapper);
        return boxNumberManagementConverter.pageDoToPageEntity(pageResult);
    }

    @Override
    public List<MaterialProduceReportEntity> getMaterialDate(String boxNumber) {
        return boxNumberManagementMapper.getMaterialDate(boxNumber);
    }

    @Override
    public BoxNumberManagementEntity getOneByPackageCode(String packageCode) {
        LambdaQueryWrapper<BoxNumberManagementDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(BoxNumberManagementDO::getBoxNumber, packageCode);
        return boxNumberManagementConverter.doToEntity(super.getOne(wrapper));

    }

    @Override
    public BoxNumberManagementEntity getOneById(Long id) {
        LambdaQueryWrapper<BoxNumberManagementDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(BoxNumberManagementDO::getId, id);
        return boxNumberManagementConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public void unbind(BoxNumberManagementUnbindEntity unbindEntity) {
        LambdaUpdateWrapper<BoxNumberManagementDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(BoxNumberManagementDO::getId, unbindEntity.getId());
        updateWrapper.set(BoxNumberManagementDO::getUnbindStatus, 1);
        updateWrapper.set(BoxNumberManagementDO::getWorkProcedureCode, unbindEntity.getWorkProcedureCode());
        updateWrapper.set(BoxNumberManagementDO::getWorkProcedureName, unbindEntity.getWorkProcedureName());
        super.update(updateWrapper);
    }

    @Override
    public boolean unLock(String boxNumber) {
        LambdaUpdateWrapper<BoxNumberManagementDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(BoxNumberManagementDO::getBoxNumber, boxNumber);
        updateWrapper.set(BoxNumberManagementDO::getIsLock, YesOrNotEnum.NOT.getStatus());
        return super.update(updateWrapper);
    }
}
