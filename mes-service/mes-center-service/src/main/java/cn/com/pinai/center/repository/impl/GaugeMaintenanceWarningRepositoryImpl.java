package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeMaintenanceWarningDO;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningEntity;
import cn.com.pinai.center.bean.entity.GaugeMaintenanceWarningQueryEntity;
import cn.com.pinai.center.converter.GaugeMaintenanceWarningConverter;
import cn.com.pinai.center.mapper.GaugeMaintenanceWarningMapper;
import cn.com.pinai.center.repository.GaugeMaintenanceWarningRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.MaintenanceWarningEnum;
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
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Repository
public class GaugeMaintenanceWarningRepositoryImpl extends ServiceImpl<GaugeMaintenanceWarningMapper, GaugeMaintenanceWarningDO> implements GaugeMaintenanceWarningRepository {

    @Resource
    private GaugeMaintenanceWarningConverter gaugeMaintenanceWarningConverter;

    @Resource
    private GaugeMaintenanceWarningMapper gaugeMaintenanceWarningMapper;


    @Override
    public void add(GaugeMaintenanceWarningEntity gaugeMaintenanceWarningEntity) {
        GaugeMaintenanceWarningDO gaugeMaintenanceWarningDO = gaugeMaintenanceWarningConverter.entityToDo(gaugeMaintenanceWarningEntity);
        super.save(gaugeMaintenanceWarningDO);
    }

    @Override
    public List<GaugeMaintenanceWarningEntity> warningList() {
        LambdaQueryWrapper<GaugeMaintenanceWarningDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeMaintenanceWarningDO::getStatus, MaintenanceWarningEnum.FAIL.getStatus());
        return gaugeMaintenanceWarningConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public void updateStatus(String gaugeCode) {
        LambdaUpdateWrapper<GaugeMaintenanceWarningDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeMaintenanceWarningDO());
        updateWrapper.eq(GaugeMaintenanceWarningDO::getGaugeCode, gaugeCode);
        updateWrapper.set(GaugeMaintenanceWarningDO::getStatus, MaintenanceWarningEnum.SUCCEED.getStatus());
        super.update(new GaugeMaintenanceWarningDO(), updateWrapper);
    }

    @Override
    public PageResult<GaugeMaintenanceWarningEntity> pageQuery(GaugeMaintenanceWarningQueryEntity gaugeMaintenanceWarningQueryEntity,
                                                               PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeMaintenanceWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeMaintenanceWarningQueryEntity);
        queryWrapper.orderByDesc(GaugeMaintenanceWarningDO::getWarningTime);
        Page<GaugeMaintenanceWarningDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeMaintenanceWarningConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public long count() {
        GaugeMaintenanceWarningQueryEntity gaugeMaintenanceWarningQueryEntity = new GaugeMaintenanceWarningQueryEntity();
        gaugeMaintenanceWarningQueryEntity.setStatus(MaintenanceWarningEnum.FAIL.getStatus());
        LambdaQueryWrapper<GaugeMaintenanceWarningDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeMaintenanceWarningQueryEntity);
        return super.count(queryWrapper);
    }

    @Override
    public void updateTime(String gaugeCode, Integer timeoutDuration) {
        LambdaUpdateWrapper<GaugeMaintenanceWarningDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeMaintenanceWarningDO());
        updateWrapper.eq(GaugeMaintenanceWarningDO::getGaugeCode, gaugeCode);
        updateWrapper.set(GaugeMaintenanceWarningDO::getTimeoutDuration, timeoutDuration);
        updateWrapper.set(GaugeMaintenanceWarningDO::getWarningTime, new Date());
        super.update(new GaugeMaintenanceWarningDO(), updateWrapper);
    }

}