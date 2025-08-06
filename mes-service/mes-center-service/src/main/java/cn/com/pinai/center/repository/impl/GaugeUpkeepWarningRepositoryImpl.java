package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeUpkeepWarningDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.GaugeUpkeepWarningConverter;
import cn.com.pinai.center.mapper.GaugeUpkeepWarningMapper;
import cn.com.pinai.center.repository.GaugeUpkeepWarningRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.UpkeepWarningEnum;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import cn.com.pinai.center.bean.entity.GaugeUpkeepWarningEntity;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Repository
public class GaugeUpkeepWarningRepositoryImpl extends ServiceImpl<GaugeUpkeepWarningMapper, GaugeUpkeepWarningDO> implements GaugeUpkeepWarningRepository {

    @Resource
    private GaugeUpkeepWarningConverter gaugeUpkeepWarningConverter;

    @Resource
    private GaugeUpkeepWarningMapper gaugeUpkeepWarningMapper;


    @Override
    public boolean add(GaugeUpkeepWarningEntity gaugeUpkeepWarningEntity) {
        GaugeUpkeepWarningDO gaugeUpkeepWarningDO = gaugeUpkeepWarningConverter.entityToDo(gaugeUpkeepWarningEntity);
        return super.save(gaugeUpkeepWarningDO);
    }

    @Override
    public PageResult<GaugeUpkeepWarningEntity> pageQuery(GaugeUpkeepWarningQueryEntity gaugeUpkeepWarningQueryEntity,
                                                         PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeUpkeepWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeUpkeepWarningQueryEntity);
        queryWrapper.orderByDesc(GaugeUpkeepWarningDO::getWarningTime);
        Page<GaugeUpkeepWarningDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeUpkeepWarningConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public long count() {
        GaugeUpkeepWarningQueryEntity gaugeUpkeepWarningQueryEntity = new GaugeUpkeepWarningQueryEntity();
        gaugeUpkeepWarningQueryEntity.setStatus(UpkeepWarningEnum.FAIL.getStatus());
        LambdaQueryWrapper<GaugeUpkeepWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeUpkeepWarningQueryEntity);
        return super.count(queryWrapper);
    }

    @Override
    public List<GaugeUpkeepWarningEntity> list(GaugeUpkeepWarningQueryEntity gaugeUpkeepWarningQueryEntity) {
        LambdaQueryWrapper<GaugeUpkeepWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeUpkeepWarningQueryEntity);
        queryWrapper.orderByDesc(GaugeUpkeepWarningDO::getWarningTime);
        return gaugeUpkeepWarningConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public void updateStatus(String gaugeCode,Integer status) {
        LambdaUpdateWrapper<GaugeUpkeepWarningDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeUpkeepWarningDO());
        updateWrapper.eq(GaugeUpkeepWarningDO::getGaugeCode, gaugeCode);
        updateWrapper.set(GaugeUpkeepWarningDO::getStatus, status);
        super.update(new GaugeUpkeepWarningDO(), updateWrapper);
    }

    @Override
    public void updateCurrentThreshold(String gaugeCode, Integer currentThreshold) {
        LambdaUpdateWrapper<GaugeUpkeepWarningDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeUpkeepWarningDO());
        updateWrapper.eq(GaugeUpkeepWarningDO::getGaugeCode, gaugeCode);
        updateWrapper.set(GaugeUpkeepWarningDO::getCurrentThreshold, currentThreshold);
        updateWrapper.set(GaugeUpkeepWarningDO::getWarningTime, new Date());
       super.update(new GaugeUpkeepWarningDO(), updateWrapper);
    }

}