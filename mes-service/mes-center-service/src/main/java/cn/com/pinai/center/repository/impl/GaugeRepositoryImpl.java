package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.GaugeDO;
import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeQueryEntity;
import cn.com.pinai.center.converter.GaugeConverter;
import cn.com.pinai.center.mapper.GaugeMapper;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.constant.UpkeepEnum;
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
public class GaugeRepositoryImpl extends ServiceImpl<GaugeMapper, GaugeDO> implements GaugeRepository {

    @Resource
    private GaugeConverter gaugeConverter;

    @Resource
    private GaugeMapper gaugeMapper;

    @Override
    public boolean del(String gaugeCode) {
        LambdaQueryWrapper<GaugeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeDO::getGaugeCode, gaugeCode);
        return super.remove(queryWrapper);
    }

    @Override
    public boolean add(GaugeEntity gaugeEntity) {
        GaugeDO gaugeDO = gaugeConverter.entityToDo(gaugeEntity);
        return super.save(gaugeDO);
    }

    @Override
    public boolean edit(GaugeEntity gaugeEntity) {
        LambdaUpdateWrapper<GaugeDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(GaugeDO::getGaugeCode, gaugeEntity.getGaugeCode());
        updateWrapper.set(GaugeDO::getGaugeName, gaugeEntity.getGaugeName());
        updateWrapper.set(GaugeDO::getSerialNumberUpperLimit, gaugeEntity.getSerialNumberUpperLimit());
        updateWrapper.set(GaugeDO::getYieldFloor, gaugeEntity.getYieldFloor());
        updateWrapper.set(GaugeDO::getMaintainCycle,gaugeEntity.getMaintainCycle());
        updateWrapper.set(GaugeDO::getLastMaintainCount,gaugeEntity.getLastMaintainCount());
        updateWrapper.set(GaugeDO::getEstimateMaintainCount,gaugeEntity.getEstimateMaintainCount());
        updateWrapper.set(GaugeDO::getSurplusUseCount,gaugeEntity.getSurplusUseCount());
        updateWrapper.set(GaugeDO::getCreationDate,gaugeEntity.getCreationDate());
        updateWrapper.set(GaugeDO::getGaugeType,gaugeEntity.getGaugeType());
        updateWrapper.set(GaugeDO::getLifeUpperLimit,gaugeEntity.getLifeUpperLimit());
        updateWrapper.set(GaugeDO::getProcedureCode,gaugeEntity.getProcedureCode());
        updateWrapper.set(GaugeDO::getProcedureName,gaugeEntity.getProcedureName());
        updateWrapper.set(GaugeDO::getMachineCode,gaugeEntity.getMachineCode());
        updateWrapper.set(GaugeDO::getMachineName,gaugeEntity.getMachineName());
        updateWrapper.set(GaugeDO::getCavity,gaugeEntity.getCavity());
        updateWrapper.set(GaugeDO::getMaintenanceWarningThreshold,gaugeEntity.getMaintenanceWarningThreshold());
        updateWrapper.set(GaugeDO::getSheetCode,gaugeEntity.getSheetCode());
        updateWrapper.set(GaugeDO::getGaugeSheetName,gaugeEntity.getGaugeSheetName());
        updateWrapper.set(GaugeDO::getGaugeSheetAddress,gaugeEntity.getGaugeSheetAddress());
        updateWrapper.set(GaugeDO::getMeasurementDataName,gaugeEntity.getMeasurementDataName());
        updateWrapper.set(GaugeDO::getMeasurementDataAddress,gaugeEntity.getMeasurementDataAddress());
        updateWrapper.set(GaugeDO::getAcceptTime,gaugeEntity.getAcceptTime());
        updateWrapper.set(GaugeDO::getAcceptName,gaugeEntity.getAcceptName());
        updateWrapper.set(GaugeDO::getCategory,gaugeEntity.getCategory());
        return super.update(new GaugeDO(), updateWrapper);
    }

    @Override
    public PageResult<GaugeEntity> pageQuery(GaugeQueryEntity gaugeQueryEntity, PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<GaugeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeQueryEntity);
        queryWrapper.orderByDesc(GaugeDO::getCreateTime);
        Page<GaugeDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return gaugeConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<GaugeEntity> list(GaugeQueryEntity gaugeQueryEntity) {
        LambdaQueryWrapper<GaugeDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(gaugeQueryEntity);
        queryWrapper.orderByDesc(GaugeDO::getCreateTime);
        queryWrapper.last(" limit 500000 ");
        return gaugeConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<GaugeEntity> queryAll() {
        LambdaQueryWrapper<GaugeDO> wrapper = Wrappers.lambdaQuery();
        wrapper.orderByDesc(GaugeDO::getCreateTime);
        return gaugeConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public List<GaugeEntity> queryNoScrapGauges() {
        LambdaQueryWrapper<GaugeDO> wrapper = Wrappers.lambdaQuery();
        wrapper.ne(GaugeDO::getGaugeStatus, UpkeepEnum.SCRAP.getStatus());
        wrapper.orderByDesc(GaugeDO::getCreateTime);
        return gaugeConverter.dosToEntities(super.list(wrapper));
    }

    @Override
    public GaugeEntity getEntityByGaugeCode(String gaugeCode) {
        LambdaQueryWrapper<GaugeDO> queryWrapper = Wrappers.lambdaQuery(new GaugeDO());
        queryWrapper.eq(GaugeDO::getGaugeCode, gaugeCode);
        return gaugeConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean updateStatus(String gaugeCode, Integer status) {
        LambdaUpdateWrapper<GaugeDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeDO());
        updateWrapper.eq(GaugeDO::getGaugeCode, gaugeCode);
        updateWrapper.set(GaugeDO::getStatus, status);
        return super.update(new GaugeDO(), updateWrapper);
    }

    @Override
    public boolean updateGaugeStatus(String gaugeCode, Integer gaugeStatus) {
        LambdaUpdateWrapper<GaugeDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeDO());
        updateWrapper.eq(GaugeDO::getGaugeCode, gaugeCode);
        updateWrapper.set(GaugeDO::getGaugeStatus, gaugeStatus);
        return super.update(new GaugeDO(), updateWrapper);
    }

    @Override
    public void updateMaintenanceStartTimeAndGaugeStatus(String gaugeCode) {
        LambdaUpdateWrapper<GaugeDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeDO());
        updateWrapper.eq(GaugeDO::getGaugeCode, gaugeCode);
        updateWrapper.set(GaugeDO::getGaugeStatus, UpkeepEnum.IN_MAINTENANCE.getStatus());
        updateWrapper.set(GaugeDO::getMaintenanceStartTime, new Date());
        super.update(new GaugeDO(), updateWrapper);
    }

    @Override
    public boolean increUseNum(String abrasivesCode, int i) {
        LambdaUpdateWrapper<GaugeDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeDO());
        updateWrapper.eq(GaugeDO::getGaugeCode, abrasivesCode);
        updateWrapper.set(GaugeDO::getUpdateTime, new Date());
        updateWrapper.setSql("use_count = use_count + " + i);
        updateWrapper.setSql("surplus_use_count = estimate_maintain_count - use_count");
        return super.update(updateWrapper);
    }

    @Override
    public boolean reduceUseNum(String abrasivesCode, int i) {
        LambdaUpdateWrapper<GaugeDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeDO());
        updateWrapper.eq(GaugeDO::getGaugeCode, abrasivesCode);
        updateWrapper.set(GaugeDO::getUpdateTime, new Date());
        updateWrapper.setSql("use_count = use_count - " + i);
        return super.update(updateWrapper);
    }

    @Override
    public List<GaugeEntity> listAvailable() {
        LambdaQueryWrapper<GaugeDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(GaugeDO::getStatus, ReviewStatusEnum.SUCCEED.getStatus());
        return gaugeConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<GaugeEntity> getEntityByGaugeCodes(List<String> gaugeCodeList) {
        LambdaQueryWrapper<GaugeDO> queryWrapper = Wrappers.lambdaQuery(new GaugeDO());
        queryWrapper.in(GaugeDO::getGaugeCode, gaugeCodeList);
        return gaugeConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public void increaseGaugeUseTimes(List<String> codeList,List<Integer> timesList){
        gaugeMapper.increaseGaugeUseTimes(codeList,timesList);
    }

    @Override
    public GaugeEntity getEntityByGaugeName(String gaugeName) {
        LambdaQueryWrapper<GaugeDO> queryWrapper = Wrappers.lambdaQuery(new GaugeDO());
        queryWrapper.in(GaugeDO::getGaugeName, gaugeName);
        return gaugeConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean addLifeUpperLimit(String gaugeCode, Long continueUseCount) {
        LambdaUpdateWrapper<GaugeDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeDO());
        updateWrapper.eq(GaugeDO::getGaugeCode, gaugeCode);
        updateWrapper.setSql("life_upper_limit = life_upper_limit + " + continueUseCount);
        return super.update(new GaugeDO(), updateWrapper);
    }

    @Override
    public boolean addGaugeUseCount(String gaugeCode, Integer useCount) {
        LambdaUpdateWrapper<GaugeDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeDO());
        updateWrapper.eq(GaugeDO::getGaugeCode, gaugeCode);
        updateWrapper.setSql("use_count = use_count + " + useCount);
        return super.update(new GaugeDO(), updateWrapper);
    }

    @Override
    public List<GaugeEntity> getEntityByProAndMachine(String procedureCode,String machineCode) {
        LambdaQueryWrapper<GaugeDO> queryWrapper = Wrappers.lambdaQuery(new GaugeDO());
        queryWrapper.in(GaugeDO::getProcedureCode, procedureCode);
        queryWrapper.in(GaugeDO::getMachineCode, machineCode);
        queryWrapper.eq(GaugeDO::getGaugeStatus,1);
        queryWrapper.eq(GaugeDO::getStatus,ReviewStatusEnum.SUCCEED.getStatus());
        return gaugeConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateBySheetCode(String sheetCode) {
        LambdaUpdateWrapper<GaugeDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeDO());
        updateWrapper.eq(GaugeDO::getSheetCode, sheetCode);
        updateWrapper.set(GaugeDO::getSheetCode, null);
        updateWrapper.set(GaugeDO::getGaugeSheetName, null);
        updateWrapper.set(GaugeDO::getGaugeSheetAddress, null);
        return super.update(updateWrapper);
    }

    @Override
    public boolean updateSurplusUseCount(String gaugeCode) {
        LambdaUpdateWrapper<GaugeDO> updateWrapper = Wrappers.lambdaUpdate(new GaugeDO());
        updateWrapper.eq(GaugeDO::getGaugeCode, gaugeCode);
        updateWrapper.set(GaugeDO::getUpdateTime, new Date());
        updateWrapper.setSql("surplus_use_count = estimate_maintain_count - use_count");
        return super.update(updateWrapper);
    }
}