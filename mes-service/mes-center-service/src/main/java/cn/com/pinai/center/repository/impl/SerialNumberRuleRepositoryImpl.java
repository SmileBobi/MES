package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.SerialNumberRuleDO;
import cn.com.pinai.center.bean.entity.SerialNumberRuleEntity;
import cn.com.pinai.center.bean.entity.SerialNumberRuleQueryEntity;
import cn.com.pinai.center.converter.SerialNumberRuleConverter;
import cn.com.pinai.center.mapper.SerialNumberRuleMapper;
import cn.com.pinai.center.repository.SerialNumberRuleRepository;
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
 * 物料产品批次表 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2023-05-25 17:26:41
 */
@Repository
@Slf4j
public class SerialNumberRuleRepositoryImpl extends ServiceImpl<SerialNumberRuleMapper, SerialNumberRuleDO> implements
        SerialNumberRuleRepository {

    @Resource
    private SerialNumberRuleConverter serialNumberRuleConverter;

    @Override
    public boolean add(SerialNumberRuleEntity serialNumberRuleEntity) {
        SerialNumberRuleDO serialNumberRuleDO = serialNumberRuleConverter.entityToDo
                (serialNumberRuleEntity);
        return super.save(serialNumberRuleDO);
    }

    @Override
    public boolean edit(SerialNumberRuleEntity serialNumberRuleEntity) {
        LambdaUpdateWrapper<SerialNumberRuleDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(SerialNumberRuleDO::getId, serialNumberRuleEntity.getId());
        updateWrapper.set(SerialNumberRuleDO::getRule, serialNumberRuleEntity.getRule());
        updateWrapper.set(SerialNumberRuleDO::getCodeIndex, serialNumberRuleEntity.getCodeIndex());
        updateWrapper.set(SerialNumberRuleDO::getDigit, serialNumberRuleEntity.getDigit());

        updateWrapper.set(SerialNumberRuleDO::getMachineTypeCode, serialNumberRuleEntity.getMachineTypeCode());
        updateWrapper.set(SerialNumberRuleDO::getBusBarCode, serialNumberRuleEntity.getBusBarCode());
        updateWrapper.set(SerialNumberRuleDO::getFlexCode, serialNumberRuleEntity.getFlexCode());
        updateWrapper.set(SerialNumberRuleDO::getTcoCode, serialNumberRuleEntity.getTcoCode());
        updateWrapper.set(SerialNumberRuleDO::getRevInformation, serialNumberRuleEntity.getRevInformation());
        updateWrapper.set(SerialNumberRuleDO::getProductTime, serialNumberRuleEntity.getProductTime());
        updateWrapper.set(SerialNumberRuleDO::getLineClass, serialNumberRuleEntity.getLineClass());
        updateWrapper.set(SerialNumberRuleDO::getSerialNumberDigit, serialNumberRuleEntity.getSerialNumberDigit());
        updateWrapper.set(SerialNumberRuleDO::getEncodingType, serialNumberRuleEntity.getEncodingType());
        return super.update(new SerialNumberRuleDO(), updateWrapper);
    }

    @Override
    public PageResult<SerialNumberRuleEntity> pageQuery(SerialNumberRuleQueryEntity serialNumberRuleQueryEntity,
                                                        PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<SerialNumberRuleDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(serialNumberRuleQueryEntity);
        queryWrapper.orderByDesc(SerialNumberRuleDO::getCreateTime);
        Page<SerialNumberRuleDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return serialNumberRuleConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<SerialNumberRuleEntity> list(SerialNumberRuleQueryEntity serialNumberRuleQueryEntity) {
        LambdaQueryWrapper<SerialNumberRuleDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(serialNumberRuleQueryEntity);
        return serialNumberRuleConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public SerialNumberRuleEntity getByMaterialCode(String materialCode) {
        LambdaQueryWrapper<SerialNumberRuleDO> queryWrapper = Wrappers.lambdaQuery(SerialNumberRuleDO.class);
        queryWrapper.eq(SerialNumberRuleDO::getMaterialCode, materialCode);
        return serialNumberRuleConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean delete(Integer id) {
        LambdaQueryWrapper<SerialNumberRuleDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(SerialNumberRuleDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public SerialNumberRuleEntity getById(Long id) {
        LambdaQueryWrapper<SerialNumberRuleDO> queryWrapper = Wrappers.lambdaQuery(SerialNumberRuleDO.class);
        queryWrapper.eq(SerialNumberRuleDO::getId, id);
        return serialNumberRuleConverter.doToEntity(super.getOne(queryWrapper));
    }
}