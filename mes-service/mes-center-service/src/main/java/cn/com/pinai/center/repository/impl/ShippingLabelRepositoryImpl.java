package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ShippingLabelDO;
import cn.com.pinai.center.bean.entity.PdaShippingLabelQueryEntity;
import cn.com.pinai.center.bean.entity.ShippingLabelEntity;
import cn.com.pinai.center.bean.entity.ShippingLabelQueryEntity;
import cn.com.pinai.center.converter.ShippingLabelConverter;
import cn.com.pinai.center.mapper.ShippingLabelMapper;
import cn.com.pinai.center.repository.ShippingLabelRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

@Repository
public class ShippingLabelRepositoryImpl extends ServiceImpl<ShippingLabelMapper, ShippingLabelDO> implements ShippingLabelRepository {
    @Resource
    private ShippingLabelConverter shippingLabelConverter;
    @Resource
    private ShippingLabelMapper shippingLabelMapper;

    @Override
    public void add(ShippingLabelEntity shippingLabelEntity) {
        super.save(shippingLabelConverter.entityToDo(shippingLabelEntity));
    }

    @Override
    public PageResult<ShippingLabelEntity> pageQuery(ShippingLabelQueryEntity shippinglabelqueryentity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ShippingLabelDO> wrapper = MybatisQueryHelper.buildQueryWrapper(shippinglabelqueryentity);
        wrapper.orderByDesc(ShippingLabelDO::getCreateTime);
        Page<ShippingLabelDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return shippingLabelConverter.pageDoToPageEntity(super.page(page, wrapper));
    }

    @Override
    public ShippingLabelEntity geOneByFactoryCode(String factoryCode) {
        LambdaQueryWrapper<ShippingLabelDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ShippingLabelDO::getFactoryCode, factoryCode);
        return shippingLabelConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public List<ShippingLabelEntity> list(ShippingLabelQueryEntity shippingLabelQueryEntity) {
        LambdaQueryWrapper<ShippingLabelDO> wrapper = MybatisQueryHelper.buildQueryWrapper(shippingLabelQueryEntity);
        wrapper.orderByDesc(ShippingLabelDO::getCreateTime);
        return shippingLabelConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public ShippingLabelEntity geOneByReelCode(String reelCode) {
        LambdaQueryWrapper<ShippingLabelDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ShippingLabelDO::getReelCode, reelCode);
        return shippingLabelConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public Integer countByDate(PdaShippingLabelQueryEntity pdaShippingLabelQueryEntity) {
        return shippingLabelMapper.countByDate(pdaShippingLabelQueryEntity);
    }
}
