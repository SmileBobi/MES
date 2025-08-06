package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.StationYieldWarningDO;
import cn.com.pinai.center.bean.entity.StationYieldWarningEntity;
import cn.com.pinai.center.bean.entity.StationYieldWarningQueryEntity;
import cn.com.pinai.center.converter.StationYieldWarningConverter;
import cn.com.pinai.center.mapper.StationYieldWarningMapper;
import cn.com.pinai.center.repository.StationYieldWarningRepository;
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
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 工站良率预警 数据操作层
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@Repository
public class StationYieldWarningRepositoryImpl extends ServiceImpl<StationYieldWarningMapper, StationYieldWarningDO> implements
        StationYieldWarningRepository {

    @Resource
    private StationYieldWarningConverter stationYieldWarningConverter;

    @Override
    public boolean add(StationYieldWarningEntity stationYieldWarningEntity) {
        StationYieldWarningDO gaugeYieldWarningDO = stationYieldWarningConverter.entityToDo(stationYieldWarningEntity);
        return super.save(gaugeYieldWarningDO);
    }

    @Override
    public PageResult<StationYieldWarningEntity> pageQuery(StationYieldWarningQueryEntity stationYieldWarningQueryEntity,
                                                           PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<StationYieldWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(stationYieldWarningQueryEntity);
        queryWrapper.orderByDesc(StationYieldWarningDO::getStatisticsTime);
        Page<StationYieldWarningDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return stationYieldWarningConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<StationYieldWarningEntity> listQuery(StationYieldWarningQueryEntity stationYieldWarningQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<StationYieldWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(stationYieldWarningQueryEntity);
        queryWrapper.orderByDesc(StationYieldWarningDO::getStatisticsTime);
        queryWrapper.last(" limit 500000 ");
        return stationYieldWarningConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public StationYieldWarningEntity getOneByDateAndReport(Date yesterdayZeroHour, String reportType) {
        LambdaQueryWrapper<StationYieldWarningDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(StationYieldWarningDO::getStatisticsTime, yesterdayZeroHour);
        queryWrapper.eq(StationYieldWarningDO::getReportType, reportType);
        return stationYieldWarningConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean edit(StationYieldWarningEntity yesterdayWarningEntity) {
        LambdaUpdateWrapper<StationYieldWarningDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(StationYieldWarningDO::getId, yesterdayWarningEntity.getId());
        updateWrapper.set(StationYieldWarningDO::getCurrentNgCount, yesterdayWarningEntity.getCurrentNgCount());
        updateWrapper.set(StationYieldWarningDO::getCurrentOkCount, yesterdayWarningEntity.getCurrentOkCount());
        updateWrapper.set(StationYieldWarningDO::getDefectRate, yesterdayWarningEntity.getDefectRate());
        return super.update(new StationYieldWarningDO(), updateWrapper);
    }
}