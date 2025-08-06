package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeSheetDO;
import cn.com.pinai.center.bean.entity.GaugeSheetEntity;
import cn.com.pinai.center.bean.entity.GaugeSheetQueryEntity;
import cn.com.pinai.center.converter.GaugeSheetConverter;
import cn.com.pinai.center.mapper.GaugeSheetMapper;
import cn.com.pinai.center.repository.GaugeSheetRepository;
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
public class GaugeSheetRepositoryImpl extends ServiceImpl<GaugeSheetMapper, GaugeSheetDO> implements GaugeSheetRepository {
    @Resource
    private GaugeSheetConverter gaugeSheetConverter;


    @Override
    public PageResult<GaugeSheetEntity> pageQuery(GaugeSheetQueryEntity gaugeSheetQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeSheetDO> wrapper = MybatisQueryHelper.buildQueryWrapper(gaugeSheetQueryEntity);
        wrapper.orderByDesc(GaugeSheetDO::getCreateTime);
        Page<GaugeSheetDO> page = new Page(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeSheetConverter.pageDoToPageEntity(super.page(page, wrapper));
    }


    @Override
    public List<GaugeSheetEntity> queryAll() {
        LambdaQueryWrapper<GaugeSheetDO> wrapper = Wrappers.lambdaQuery();
        wrapper.orderByDesc(GaugeSheetDO::getCreateTime);
        return gaugeSheetConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public GaugeSheetEntity queryBySheetCode(String sheetCode) {
        LambdaQueryWrapper<GaugeSheetDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(GaugeSheetDO::getSheetCode, sheetCode);
        wrapper.orderByDesc(GaugeSheetDO::getCreateTime);
        return gaugeSheetConverter.doToEntity(super.getOne(wrapper));
    }

    @Override
    public Boolean delete(String sheetCode) {
        LambdaQueryWrapper<GaugeSheetDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(GaugeSheetDO::getSheetCode, sheetCode);
        return super.remove(wrapper);
    }
}
