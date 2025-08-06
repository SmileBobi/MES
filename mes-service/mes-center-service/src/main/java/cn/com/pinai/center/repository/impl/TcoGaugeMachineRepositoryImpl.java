package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.TcoGaugeMachineDO;
import cn.com.pinai.center.bean.entity.TcoGaugeMachineEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeMachineQueryEntity;
import cn.com.pinai.center.converter.TcoGaugeMachineConverter;
import cn.com.pinai.center.mapper.TcoGaugeMachineMapper;
import cn.com.pinai.center.repository.TcoGaugeMachineRepository;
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
 * @description TCO治具与机种关联repository接口实现类
 * @date 2024/11/18
 * author ljz
 */
@Repository
public class TcoGaugeMachineRepositoryImpl extends ServiceImpl<TcoGaugeMachineMapper, TcoGaugeMachineDO> implements TcoGaugeMachineRepository {
    @Resource
    private TcoGaugeMachineConverter converter;

    @Override
    public boolean add(TcoGaugeMachineEntity entity) {
        TcoGaugeMachineDO entityToDo = converter.entityToDo(entity);
        return save(entityToDo);
    }

    @Override
    public boolean edit(TcoGaugeMachineEntity entity) {
        LambdaUpdateWrapper<TcoGaugeMachineDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(TcoGaugeMachineDO::getGaugeCode, entity.getGaugeCode());
        updateWrapper.set(TcoGaugeMachineDO::getMachineTypeName, entity.getMachineTypeName());
        return super.update(updateWrapper);
    }

    @Override
    public boolean delete(String id) {
        return removeById(id);
    }

    @Override
    public PageResult<TcoGaugeMachineEntity> pageQuery(TcoGaugeMachineQueryEntity queryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<TcoGaugeMachineDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        Page<TcoGaugeMachineDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        Page<TcoGaugeMachineDO> pageResult = page(page, queryWrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public TcoGaugeMachineEntity getOne(String gaugeCode, String machineTypeName) {
        LambdaQueryWrapper<TcoGaugeMachineDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoGaugeMachineDO::getGaugeCode, gaugeCode);
        queryWrapper.eq(TcoGaugeMachineDO::getMachineTypeName, machineTypeName);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<TcoGaugeMachineEntity> listByGaugeCode(String gaugeCode) {
        LambdaQueryWrapper<TcoGaugeMachineDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(TcoGaugeMachineDO::getGaugeCode, gaugeCode);
        return converter.dosToEntities(list(queryWrapper));
    }
}
