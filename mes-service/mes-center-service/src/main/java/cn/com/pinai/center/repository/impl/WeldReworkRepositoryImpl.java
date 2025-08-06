package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.WeldReworkDO;
import cn.com.pinai.center.bean.entity.WeldReworkEntity;
import cn.com.pinai.center.bean.entity.WeldReworkQueryEntity;
import cn.com.pinai.center.converter.WeldReworkConverter;
import cn.com.pinai.center.mapper.WeldReworkMapper;
import cn.com.pinai.center.repository.WeldReworkRepository;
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
 * 焊接返工表 数据操作层
 * </p>
 */
@Repository
@Slf4j
public class WeldReworkRepositoryImpl extends ServiceImpl<WeldReworkMapper, WeldReworkDO> implements
        WeldReworkRepository {

    @Resource
    private WeldReworkConverter weldReworkConverter;

    @Override
    public boolean add(WeldReworkEntity weldReworkEntity) {
        WeldReworkDO weldReworkDO = weldReworkConverter.entityToDo(weldReworkEntity);
        return super.save(weldReworkDO);
    }

    @Override
    public boolean edit(WeldReworkEntity weldReworkEntity) {
        LambdaUpdateWrapper<WeldReworkDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(WeldReworkDO::getId, weldReworkEntity.getId());
        updateWrapper.set(WeldReworkDO::getMaterialCode, weldReworkEntity.getMaterialCode());
        updateWrapper.set(WeldReworkDO::getMaterialName, weldReworkEntity.getMaterialName());
        updateWrapper.set(WeldReworkDO::getMaterialProductionCode, weldReworkEntity.getMaterialProductionCode());
        return super.update(updateWrapper);
    }

    @Override
    public PageResult<WeldReworkEntity> pageQuery(WeldReworkQueryEntity weldReworkQueryEntity,
                                                  PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<WeldReworkDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(weldReworkQueryEntity);
        queryWrapper.orderByDesc(WeldReworkDO::getCreateTime);
        Page<WeldReworkDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return weldReworkConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<WeldReworkEntity> queryList(WeldReworkQueryEntity weldReworkQueryEntity,
                                                PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<WeldReworkDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(weldReworkQueryEntity);
        queryWrapper.orderByDesc(WeldReworkDO::getCreateTime);
        queryWrapper.last(" limit 500000 ");
        return weldReworkConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(Integer id) {
        LambdaQueryWrapper<WeldReworkDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(WeldReworkDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public boolean checkRepeatReport(WeldReworkEntity weldReworkEntity) {
        LambdaQueryWrapper<WeldReworkDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(WeldReworkDO::getMaterialProductionCode, weldReworkEntity.getMaterialProductionCode());
        return super.list(wrapper).size() > 0;
    }
}