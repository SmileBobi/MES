package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.dataobject.InspectItemDO;
import cn.com.pinai.center.bean.entity.InspectItemEntity;
import cn.com.pinai.center.bean.entity.InspectItemQueryEntity;
import cn.com.pinai.center.converter.InspectItemConverter;
import cn.com.pinai.center.mapper.InspectItemMapper;
import cn.com.pinai.center.repository.InspectItemRepository;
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
    * 检验项 数据操作层
    * </p>
*
* @author pinai
* @since 2024-05-17 08:53:54
*/
@Repository
public class InspectItemRepositoryImpl extends ServiceImpl<InspectItemMapper, InspectItemDO> implements
InspectItemRepository {

    @Resource
    private InspectItemConverter inspectItemConverter;

    @Override
    public boolean add(InspectItemEntity inspectItemEntity) {
        InspectItemDO inspectItemDO = inspectItemConverter.entityToDo
(inspectItemEntity);
        return super.save(inspectItemDO);
    }

    @Override
    public boolean edit(InspectItemEntity inspectItemEntity) {
        LambdaUpdateWrapper<InspectItemDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        updateWrapper.eq(InspectItemDO::getId, inspectItemEntity.getId());
        updateWrapper.set(InspectItemDO::getInspectName, inspectItemEntity.getInspectName());
        return super.update(new InspectItemDO(), updateWrapper);
    }

    @Override
    public PageResult<InspectItemEntity> pageQuery(InspectItemQueryEntity inspectItemQueryEntity,
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<InspectItemDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(inspectItemQueryEntity);
        Page<InspectItemDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return inspectItemConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<InspectItemEntity> list(InspectItemQueryEntity inspectItemQueryEntity) {
        LambdaQueryWrapper<InspectItemDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(inspectItemQueryEntity);
        return inspectItemConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public InspectItemEntity getByCode(String inspectCode) {
        LambdaQueryWrapper<InspectItemDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(InspectItemDO::getInspectCode,inspectCode);
        return inspectItemConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public Boolean deleteById(Long id) {
        return super.removeById(id);
    }
}