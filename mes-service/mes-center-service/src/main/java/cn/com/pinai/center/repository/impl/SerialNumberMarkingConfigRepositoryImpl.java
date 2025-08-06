package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.SerialNumberMarkingConfigDO;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigQueryEntity;
import cn.com.pinai.center.converter.SerialNumberMarkingConfigConverter;
import cn.com.pinai.center.mapper.SerialNumberMarkingConfigMapper;
import cn.com.pinai.center.repository.SerialNumberMarkingConfigRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 喷码配置表 数据操作层
 * </p>
 *
 * @author ljzhong
 */
@Repository
@Slf4j
public class SerialNumberMarkingConfigRepositoryImpl extends ServiceImpl<SerialNumberMarkingConfigMapper, SerialNumberMarkingConfigDO> implements SerialNumberMarkingConfigRepository {

    @Resource
    private SerialNumberMarkingConfigConverter converter;

    @Override
    public boolean add(SerialNumberMarkingConfigEntity entity) {
        SerialNumberMarkingConfigDO serialNumberMarkingConfigDO = converter.entityToDo(entity);
        return super.save(serialNumberMarkingConfigDO);
    }

    @Override
    public boolean edit(SerialNumberMarkingConfigEntity entity) {
        SerialNumberMarkingConfigDO serialNumberMarkingConfigDO = converter.entityToDo(entity);
        return super.updateById(serialNumberMarkingConfigDO);
    }

    @Override
    public PageResult<SerialNumberMarkingConfigEntity> pageQuery(SerialNumberMarkingConfigQueryEntity queryEntity,
                                                                 PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<SerialNumberMarkingConfigDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        queryWrapper.orderByDesc(SerialNumberMarkingConfigDO::getCreateTime);
        Page<SerialNumberMarkingConfigDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return converter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<SerialNumberMarkingConfigEntity> list(SerialNumberMarkingConfigQueryEntity queryEntity) {
        LambdaQueryWrapper<SerialNumberMarkingConfigDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(queryEntity);
        return converter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(Long id) {
        LambdaQueryWrapper<SerialNumberMarkingConfigDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(SerialNumberMarkingConfigDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public SerialNumberMarkingConfigEntity getById(Long id) {
        LambdaQueryWrapper<SerialNumberMarkingConfigDO> queryWrapper = Wrappers.lambdaQuery(SerialNumberMarkingConfigDO.class);
        queryWrapper.eq(SerialNumberMarkingConfigDO::getId, id);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public SerialNumberMarkingConfigEntity getOneByMaterialCode(String materialCode) {
        LambdaQueryWrapper<SerialNumberMarkingConfigDO> queryWrapper = Wrappers.lambdaQuery(SerialNumberMarkingConfigDO.class);
        queryWrapper.eq(SerialNumberMarkingConfigDO::getMaterialCode, materialCode);
        return converter.doToEntity(super.getOne(queryWrapper));
    }
}