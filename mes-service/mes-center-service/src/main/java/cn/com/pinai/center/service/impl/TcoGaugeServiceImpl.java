package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.TcoGaugeEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeQueryEntity;
import cn.com.pinai.center.bean.entity.TcoGaugeUpkeepEntity;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.repository.TcoGaugeRepository;
import cn.com.pinai.center.repository.TcoGaugeUpkeepRepository;
import cn.com.pinai.center.service.TcoGaugeService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BatchHandleResponseCode;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.constant.UpkeepEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.batch.BatchTypeAnnotation;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Service
@BatchTypeAnnotation(BatchTypeEnum.TCO_GAUGE)
public class TcoGaugeServiceImpl implements TcoGaugeService, BatchHandler<TcoGaugeEntity> {

    @Resource
    private TcoGaugeRepository gaugeRepository;

    @Resource
    private TcoGaugeUpkeepRepository gaugeUpkeepRepository;

    @Resource
    private UserFeign userFeign;

    @Override
    public boolean delete(String gaugeCode) {
        TcoGaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), GaugeResponseCode.GAUGE_STATUS_REVIEW_DELETE, gaugeCode);
        return gaugeRepository.del(gaugeCode);
    }

    @Override
    public synchronized void add(TcoGaugeEntity TcoGaugeEntity) {
        TcoGaugeEntity entity = gaugeRepository.getEntityByGaugeCode(TcoGaugeEntity.getGaugeCode());
        Assert.isNull(entity, GaugeResponseCode.GAUGE_EXISTED, TcoGaugeEntity.getGaugeCode());

        if (TcoGaugeEntity.getMaintainCycle() > 0) {
            Long maintainCycle = TcoGaugeEntity.getMaintainCycle();
            TcoGaugeEntity.setEstimateMaintainCount(maintainCycle);
            TcoGaugeEntity.setLastMaintainCount(0L);
            TcoGaugeEntity.setSurplusUseCount(maintainCycle);
        } else {
            TcoGaugeEntity.setEstimateMaintainCount(0L);
            TcoGaugeEntity.setLastMaintainCount(0L);
            TcoGaugeEntity.setSurplusUseCount(0L);
        }

        TcoGaugeEntity.setUseCount(0L);
        gaugeRepository.add(TcoGaugeEntity);
    }

    @Override
    public void edit(TcoGaugeEntity TcoGaugeEntity) {
        TcoGaugeEntity entity = gaugeRepository.getEntityByGaugeCode(TcoGaugeEntity.getGaugeCode());
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, TcoGaugeEntity.getGaugeCode());
        Assert.isFalse((TcoGaugeEntity.getMaintainCycle() <= 0L), GaugeResponseCode.MAINTAIN_CYCLE_ERROR);

        if (TcoGaugeEntity.getMaintainCycle() <= 0) {
            TcoGaugeEntity.setEstimateMaintainCount(0L);
            TcoGaugeEntity.setSurplusUseCount(0L);
        } else {
            if (!(TcoGaugeEntity.getMaintainCycle().equals(entity.getMaintainCycle()))) {
                //未使用过
                if (entity.getUseCount() <= 0) {
                    TcoGaugeEntity.setEstimateMaintainCount(TcoGaugeEntity.getMaintainCycle());
                    TcoGaugeEntity.setSurplusUseCount(TcoGaugeEntity.getMaintainCycle());
                } else {
                    Long lastMaintainCount = 0L;
                    if (entity.getLastMaintainCount() != null) {
                        lastMaintainCount = entity.getLastMaintainCount();
                    }
                    Long maintainCycle = 0L;
                    if (TcoGaugeEntity.getMaintainCycle() != null) {
                        maintainCycle = TcoGaugeEntity.getMaintainCycle();
                    }
                    Long useCount = 0L;
                    if (entity.getUseCount() != null) {
                        useCount = entity.getUseCount();
                    }

                    TcoGaugeEntity.setEstimateMaintainCount(lastMaintainCount + maintainCycle);
                    TcoGaugeEntity.setLastMaintainCount(lastMaintainCount);

                    Long estimateMaintainCount = 0L;
                    if (TcoGaugeEntity.getEstimateMaintainCount() != null) {
                        estimateMaintainCount = TcoGaugeEntity.getEstimateMaintainCount();
                    }
                    Long surplusUseCount = estimateMaintainCount - useCount;
                    if (surplusUseCount >= 0) {
                        TcoGaugeEntity.setSurplusUseCount(surplusUseCount);
                    } else {
                        TcoGaugeEntity.setSurplusUseCount(0L);
                    }
                }
            }
        }

        gaugeRepository.edit(TcoGaugeEntity);
    }


    @Transactional(rollbackFor = Exception.class)
    @Override
    public synchronized void addGaugeUpkeep(String gaugeCode) {
        TcoGaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
        Assert.isFalse(entity.getGaugeStatus().equals(UpkeepEnum.FAIL.getStatus()), GaugeResponseCode.GAUGE_UNDER_MAINTENANCE, gaugeCode);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), GaugeResponseCode.GAUGE_NOT_REVIEWED, gaugeCode);
        //更新治具状态
        gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.FAIL.getStatus());
        TcoGaugeUpkeepEntity upkeepEntity = new TcoGaugeUpkeepEntity();
        upkeepEntity.setGaugeCode(gaugeCode);
        upkeepEntity.setUseCount(entity.getUseCount());
        upkeepEntity.setStartTime(new Date());
        gaugeUpkeepRepository.add(upkeepEntity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public synchronized void endGaugeUpkeep(String gaugeCode) {
        TcoGaugeEntity entity = gaugeRepository.getEntityByGaugeCode(gaugeCode);
        Assert.notNull(entity, GaugeResponseCode.GAUGE_NOT_EXISTED, gaugeCode);
        Assert.isFalse(entity.getGaugeStatus().equals(UpkeepEnum.SUCCEED.getStatus()), GaugeResponseCode.GAUGE_MAINTENANCE_SUCCESS, gaugeCode);
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), GaugeResponseCode.GAUGE_STOP_UPKEEP_NOT_REVIEWED, gaugeCode);
        //更新治具状态
        gaugeRepository.updateGaugeStatus(gaugeCode, UpkeepEnum.SUCCEED.getStatus());
        //获取当前治具保养记录
        List<TcoGaugeUpkeepEntity> gaugeUpkeepEntityList = gaugeUpkeepRepository.listByGaugeCode(gaugeCode);
        TcoGaugeUpkeepEntity upkeepEntity = gaugeUpkeepEntityList.stream().findFirst().orElse(null);
        Assert.notNull(upkeepEntity, GaugeResponseCode.GAUGE_UPKEEP_NOT_EXISTED, gaugeCode);
        gaugeUpkeepRepository.endGaugeUpkeep(upkeepEntity.getId());

        //更新治具数据
        if (entity.getMaintainCycle() > 0) {
            entity.setEstimateMaintainCount(entity.getUseCount() + entity.getMaintainCycle());
            entity.setLastMaintainCount(entity.getUseCount());
            entity.setSurplusUseCount(entity.getMaintainCycle());
            gaugeRepository.edit(entity);
        }
    }

    @Override
    public PageResult<TcoGaugeEntity> pageQuery(TcoGaugeQueryEntity TcoGaugeQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(TcoGaugeQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), TcoGaugeQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                TcoGaugeQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TcoGaugeEntity> pageResult = gaugeRepository.pageQuery(TcoGaugeQueryEntity, pageQueryEntity);
        List<TcoGaugeEntity> data = pageResult.getData();
        for (TcoGaugeEntity entity : data) {
            String status = ReviewStatusEnum.getDescByStatus(entity.getStatus());
            String gaugeStatus = UpkeepEnum.getDescByStatus(entity.getGaugeStatus());
            entity.setStatusDesc(status);
            entity.setGaugeStatusDesc(gaugeStatus);
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<TcoGaugeEntity> listQuery(TcoGaugeQueryEntity TcoGaugeQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(TcoGaugeQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), TcoGaugeQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                TcoGaugeQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<TcoGaugeEntity> data = gaugeRepository.list(TcoGaugeQueryEntity);
        for (TcoGaugeEntity entity : data) {
            String status = ReviewStatusEnum.getDescByStatus(entity.getStatus());
            String gaugeStatus = UpkeepEnum.getDescByStatus(entity.getGaugeStatus());
            entity.setStatusDesc(status);
            entity.setGaugeStatusDesc(gaugeStatus);
        }
        InjectRelation.inject(data);
        return data;
    }

    @Override
    public TcoGaugeEntity checkEntityExist(String identifyingId) {
        TcoGaugeEntity entity = gaugeRepository.getEntityByGaugeCode(identifyingId);
        Assert.notNull(entity, BatchHandleResponseCode.INFO_IS_NULL, identifyingId);
        return entity;
    }

    @Override
    public List<TcoGaugeEntity> listAvailableGauge() {
        TcoGaugeQueryEntity entity = new TcoGaugeQueryEntity();
        entity.setStatus(ReviewStatusEnum.SUCCEED.getStatus());
        return gaugeRepository.list(entity);
    }

    @Override
    public void batchAgainstReviewHandler(TcoGaugeEntity TcoGaugeEntity, String identifyingId) {
        Assert.isFalse(TcoGaugeEntity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(gaugeRepository.updateStatus(TcoGaugeEntity.getGaugeCode(), ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ERROR);
    }

    @Override
    public void batchReviewHandler(TcoGaugeEntity TcoGaugeEntity, String identifyingId) {
        Assert.isFalse(TcoGaugeEntity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(gaugeRepository.updateStatus(identifyingId, ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ERROR);
    }

    @Override
    public List<TcoGaugeEntity> getEntityByGaugeCodes(List<String> codeList) {
        return gaugeRepository.getEntityByGaugeCodes(codeList);
    }

    @Override
    public void increaseGaugeUseTimes(List<String> codeList,List<Integer> timesList){
        gaugeRepository.increaseGaugeUseTimes(codeList,timesList);
    }
}