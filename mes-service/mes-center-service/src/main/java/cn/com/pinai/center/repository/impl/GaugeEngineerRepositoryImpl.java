package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeEngineerDO;
import cn.com.pinai.center.bean.dataobject.GaugeEngineerDO;
import cn.com.pinai.center.bean.entity.GaugeEngineerEntity;
import cn.com.pinai.center.bean.entity.GaugeEngineerQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeEngineerEntity;
import cn.com.pinai.center.converter.GaugeEngineerConverter;
import cn.com.pinai.center.mapper.GaugeEngineerMapper;
import cn.com.pinai.center.repository.GaugeEngineerRepository;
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


/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author junhe
 * @since 2024-03-05 11:35:07
 */
@Repository
public class GaugeEngineerRepositoryImpl extends ServiceImpl<GaugeEngineerMapper, GaugeEngineerDO> implements GaugeEngineerRepository {

    @Resource
    private GaugeEngineerConverter gaugeEngineerConverter;


    @Override
    public List<GaugeEngineerEntity> getGaugeEngineerByGaugeCode(String gaugeCode){
        LambdaQueryWrapper<GaugeEngineerDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeEngineerDO::getGaugeCode, gaugeCode);
        return gaugeEngineerConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<GaugeEngineerEntity> getLastGaugeEngineerByGaugeCode(String gaugeCode){
        LambdaQueryWrapper<GaugeEngineerDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeEngineerDO::getGaugeCode, gaugeCode);
        queryWrapper.orderByDesc(GaugeEngineerDO::getCreateTime);
        return gaugeEngineerConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public PageResult<GaugeEngineerEntity> pageQuery(GaugeEngineerQueryEntity gaugeEngineerQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeEngineerDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeEngineerQueryEntity);
        queryWrapper.orderByDesc(GaugeEngineerDO::getCreateTime);
        Page<GaugeEngineerDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeEngineerConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }
}