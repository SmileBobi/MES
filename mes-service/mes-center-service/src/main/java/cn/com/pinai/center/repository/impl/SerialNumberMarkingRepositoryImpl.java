package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.SerialNumberMarkingDO;
import cn.com.pinai.center.bean.entity.ProductionOrderEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingQueryEntity;
import cn.com.pinai.center.bean.entity.SerialNumberRuleEntity;
import cn.com.pinai.center.converter.SerialNumberMarkingConverter;
import cn.com.pinai.center.enums.IsEffectiveStatusEnum;
import cn.com.pinai.center.mapper.SerialNumberMarkingMapper;
import cn.com.pinai.center.repository.SerialNumberMarkingRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 序列号喷码表 数据操作层
 * </p>
 *
 * @author ljzhong
 * @since 2024-01-31 17:26:41
 */
@Repository
@Slf4j
public class SerialNumberMarkingRepositoryImpl extends ServiceImpl<SerialNumberMarkingMapper, SerialNumberMarkingDO> implements
        SerialNumberMarkingRepository {

    @Resource
    private SerialNumberMarkingConverter serialNumberMarkingConverter;

    @Override
    public boolean addList(List<SerialNumberMarkingEntity> serialNumberList) {
        List<SerialNumberMarkingDO> serialNumberMarkingDOs = serialNumberMarkingConverter.entitiesToDos(serialNumberList);
        return super.saveBatch(serialNumberMarkingDOs);
    }

    @Override
    public PageResult<SerialNumberMarkingEntity> pageQuery(SerialNumberMarkingQueryEntity serialNumberMarkingQueryEntity,
                                                           PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<SerialNumberMarkingDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(serialNumberMarkingQueryEntity);
        queryWrapper.orderByDesc(SerialNumberMarkingDO::getTimeStamp);
        Page<SerialNumberMarkingDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return serialNumberMarkingConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<SerialNumberMarkingEntity> list(SerialNumberMarkingQueryEntity serialNumberMarkingQueryEntity) {
        LambdaQueryWrapper<SerialNumberMarkingDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(serialNumberMarkingQueryEntity);
        return serialNumberMarkingConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(Integer id) {
        LambdaQueryWrapper<SerialNumberMarkingDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(SerialNumberMarkingDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public SerialNumberMarkingEntity getById(Long id) {
        LambdaQueryWrapper<SerialNumberMarkingDO> queryWrapper = Wrappers.lambdaQuery(SerialNumberMarkingDO.class);
        queryWrapper.eq(SerialNumberMarkingDO::getId, id);
        return serialNumberMarkingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<SerialNumberMarkingEntity> listByStatus(Integer status, String materialCode, String orderId, String lineClass, SerialNumberRuleEntity ruleEntity) {
        LambdaQueryWrapper<SerialNumberMarkingDO> queryWrapper = Wrappers.lambdaQuery(SerialNumberMarkingDO.class);
        queryWrapper.eq(SerialNumberMarkingDO::getMaterialCode, materialCode);
        queryWrapper.eq(SerialNumberMarkingDO::getOrderId, orderId);
        queryWrapper.eq(SerialNumberMarkingDO::getLineClass, lineClass);
        queryWrapper.eq(SerialNumberMarkingDO::getMachineTypeCode, ruleEntity.getMachineTypeCode());
        queryWrapper.eq(SerialNumberMarkingDO::getBusBarCode, ruleEntity.getBusBarCode());
        queryWrapper.eq(SerialNumberMarkingDO::getFlexCode, ruleEntity.getFlexCode());
        queryWrapper.eq(SerialNumberMarkingDO::getTcoCode, ruleEntity.getTcoCode());
        queryWrapper.eq(SerialNumberMarkingDO::getRevInformation, ruleEntity.getRevInformation());
        queryWrapper.eq(SerialNumberMarkingDO::getSerialNumberDigit, ruleEntity.getSerialNumberDigit());
        queryWrapper.eq(SerialNumberMarkingDO::getStatus, status);
        queryWrapper.orderByAsc(SerialNumberMarkingDO::getTimeStamp);
        return serialNumberMarkingConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<SerialNumberMarkingEntity> listByOrderId(ProductionOrderEntity orderEntity, String lineClass, SerialNumberRuleEntity ruleEntity) {
        LambdaQueryWrapper<SerialNumberMarkingDO> queryWrapper = Wrappers.lambdaQuery(SerialNumberMarkingDO.class);
        queryWrapper.eq(SerialNumberMarkingDO::getMaterialCode, orderEntity.getMaterialCode());
        queryWrapper.eq(SerialNumberMarkingDO::getOrderId, orderEntity.getOrderId());
        queryWrapper.eq(SerialNumberMarkingDO::getLineClass, lineClass);
        queryWrapper.eq(SerialNumberMarkingDO::getMachineTypeCode, ruleEntity.getMachineTypeCode());
        queryWrapper.eq(SerialNumberMarkingDO::getBusBarCode, ruleEntity.getBusBarCode());
        queryWrapper.eq(SerialNumberMarkingDO::getFlexCode, ruleEntity.getFlexCode());
        queryWrapper.eq(SerialNumberMarkingDO::getTcoCode, ruleEntity.getTcoCode());
        queryWrapper.eq(SerialNumberMarkingDO::getRevInformation, ruleEntity.getRevInformation());
        queryWrapper.eq(SerialNumberMarkingDO::getSerialNumberDigit, ruleEntity.getSerialNumberDigit());
        queryWrapper.orderByAsc(SerialNumberMarkingDO::getTimeStamp);
        return serialNumberMarkingConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateStatus(List<String> serialNumberList) {
        LambdaUpdateWrapper<SerialNumberMarkingDO> queryWrapper = Wrappers.lambdaUpdate();
        queryWrapper.in(SerialNumberMarkingDO::getSerialNumber, serialNumberList);
        queryWrapper.set(SerialNumberMarkingDO::getStatus, IsEffectiveStatusEnum.EFFECTIVE.getStatus());
        return super.update(queryWrapper);
    }

    @Override
    public SerialNumberMarkingEntity getOneBySerialNumber(String serialNumber) {
        LambdaQueryWrapper<SerialNumberMarkingDO> queryWrapper = Wrappers.lambdaQuery(SerialNumberMarkingDO.class);
        queryWrapper.eq(SerialNumberMarkingDO::getSerialNumber, serialNumber);
        return serialNumberMarkingConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean updateStatusBySerialNumber(String code) {
        LambdaUpdateWrapper<SerialNumberMarkingDO> queryWrapper = Wrappers.lambdaUpdate();
        queryWrapper.eq(SerialNumberMarkingDO::getSerialNumber, code);
        queryWrapper.set(SerialNumberMarkingDO::getStatus, IsEffectiveStatusEnum.INEFFECTIVE.getStatus());
        return super.update(queryWrapper);
    }
}