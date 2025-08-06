package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeAcceptDO;
import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.GaugeAcceptConverter;
import cn.com.pinai.center.mapper.GaugeAcceptMapper;
import cn.com.pinai.center.repository.GaugeAcceptRepository;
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
public class GaugeAcceptRepositoryImpl extends ServiceImpl<GaugeAcceptMapper, GaugeAcceptDO> implements GaugeAcceptRepository {

    @Resource
    private GaugeAcceptConverter gaugeAcceptConverter;


    @Override
    public boolean add(GaugeAcceptEntity gaugeAcceptEntity) {
        GaugeAcceptDO gaugeAcceptDO = gaugeAcceptConverter.entityToDo(gaugeAcceptEntity);
        return super.save(gaugeAcceptDO);
    }

    @Override
    public List<GaugeAcceptEntity> getGaugeAcceptByGaugeCode(String gaugeCode){
        LambdaQueryWrapper<GaugeAcceptDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeAcceptDO::getGaugeCode, gaugeCode);
        return gaugeAcceptConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<GaugeAcceptEntity> getLastGaugeAcceptByGaugeCode(String gaugeCode){
        LambdaQueryWrapper<GaugeAcceptDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeAcceptDO::getGaugeCode, gaugeCode);
        queryWrapper.orderByDesc(GaugeAcceptDO::getAcceptTime);
        return gaugeAcceptConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public PageResult<GaugeAcceptEntity> pageQuery(GaugeAcceptQueryEntity gaugeAcceptQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeAcceptDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeAcceptQueryEntity);
        queryWrapper.orderByDesc(GaugeAcceptDO::getCreateTime);
        Page<GaugeAcceptDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeAcceptConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

}