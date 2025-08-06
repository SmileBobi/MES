package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ManageKanbanDO;
import cn.com.pinai.center.bean.entity.ManageKanbanEntity;
import cn.com.pinai.center.bean.entity.ManageKanbanQueryEntity;
import cn.com.pinai.center.converter.ManageKanbanConverter;
import cn.com.pinai.center.enums.ManageKanbanTypeEnum;
import cn.com.pinai.center.mapper.ManageKanbanMapper;
import cn.com.pinai.center.repository.ManageKanbanRepository;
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
    * 生产看板配置表 数据操作层
    * </p>
*
* @author pinai
* @since 2022-12-14 16:07:24
*/
@Repository
public class ManageKanbanRepositoryImpl extends ServiceImpl<ManageKanbanMapper, ManageKanbanDO> implements
ManageKanbanRepository {

    @Resource
    private ManageKanbanConverter manageKanbanConverter;

    @Override
    public boolean add(ManageKanbanEntity manageKanbanEntity) {
        ManageKanbanDO manageKanbanDO = manageKanbanConverter.entityToDo
(manageKanbanEntity);
        return super.save(manageKanbanDO);
    }

    @Override
    public boolean edit(ManageKanbanEntity manageKanbanEntity, ManageKanbanTypeEnum manageKanbanTypeEnum) {
        LambdaUpdateWrapper<ManageKanbanDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ManageKanbanDO::getCreateUser, manageKanbanEntity.getCreateUser());
        //机种产量
        if(ManageKanbanTypeEnum.MODEL_OUTPUT_HANDLE.equals(manageKanbanTypeEnum)){
            updateWrapper.set(ManageKanbanDO::getModelOutput, manageKanbanEntity.getModelOutput());
        }

        //产品产量
        if(ManageKanbanTypeEnum.PRODUCT_OUTPUT_HANDLE.equals(manageKanbanTypeEnum)){
            updateWrapper.set(ManageKanbanDO::getProductOutput, manageKanbanEntity.getProductOutput());
        }

        //机种产量趋势
        if(ManageKanbanTypeEnum.MODEL_OUTPUT_TREND_HANDLE.equals(manageKanbanTypeEnum)){
            updateWrapper.set(ManageKanbanDO::getModelOutputTrend, manageKanbanEntity.getModelOutputTrend());
        }

        //设备宕机次数
        if(ManageKanbanTypeEnum.EQUIPMENT_DOWNTIME_HANDLE.equals(manageKanbanTypeEnum)){
            updateWrapper.set(ManageKanbanDO::getDowntimeEquipmentId, manageKanbanEntity.getDowntimeEquipmentId());
            updateWrapper.set(ManageKanbanDO::getDowntimeMachineTypeId, manageKanbanEntity.getDowntimeMachineTypeId());
        }

        //产品达成率
        if(ManageKanbanTypeEnum.ACHIEVEMENT_RATE_HANDLE.equals(manageKanbanTypeEnum)){
            updateWrapper.set(ManageKanbanDO::getAchievementRateMachineTypeId, manageKanbanEntity.getAchievementRateMachineTypeId());
        }

        //产品达成率趋势
        if(ManageKanbanTypeEnum.ACHIEVEMENT_RATE_TREND_HANDLE.equals(manageKanbanTypeEnum)){
            updateWrapper.set(ManageKanbanDO::getProductAchievementRateTrend, manageKanbanEntity.getProductAchievementRateTrend());
        }

        //机种不良
        if(ManageKanbanTypeEnum.POOR_HANDLE.equals(manageKanbanTypeEnum)){
            updateWrapper.set(ManageKanbanDO::getPoorMachineTypeId, manageKanbanEntity.getPoorMachineTypeId());
        }

        // TODO:修改项
        return super.update(new ManageKanbanDO(), updateWrapper);
    }

    @Override
    public PageResult<ManageKanbanEntity> pageQuery(ManageKanbanQueryEntity manageKanbanQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ManageKanbanDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(manageKanbanQueryEntity);
        Page<ManageKanbanDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return manageKanbanConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<ManageKanbanEntity> list(ManageKanbanQueryEntity manageKanbanQueryEntity) {
        LambdaQueryWrapper<ManageKanbanDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(manageKanbanQueryEntity);
        return manageKanbanConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public ManageKanbanEntity getManageKanbanEntityByUserId(String userId) {
        LambdaQueryWrapper<ManageKanbanDO> queryWrapper = Wrappers.lambdaQuery(new ManageKanbanDO());
        queryWrapper.eq(ManageKanbanDO::getCreateUser, userId);
        return manageKanbanConverter.doToEntity(super.getOne(queryWrapper));
    }
}