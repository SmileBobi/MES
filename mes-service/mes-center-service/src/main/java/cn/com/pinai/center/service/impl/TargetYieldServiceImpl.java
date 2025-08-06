package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.TargetYieldEntity;
import cn.com.pinai.center.bean.entity.TargetYieldEntity;
import cn.com.pinai.center.bean.entity.TargetYieldQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.DailyStatisticsResponseCode;
import cn.com.pinai.center.converter.TargetYieldConverter;
import cn.com.pinai.center.repository.MachineTypeRepository;
import cn.com.pinai.center.repository.TargetYieldRepository;
import cn.com.pinai.center.service.TargetYieldService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 目标产量表 服务实现类
 * </p>
 *
 * @author linpl
 * @since 2022-03-10 10:08:01
 */
@Service
public class TargetYieldServiceImpl implements TargetYieldService {

    @Resource
    private TargetYieldRepository targetYieldRepository;

    @Resource
    private MachineTypeRepository machineTypeRepository;

    @Resource
    private IdGenerator idGenerator;

    @Resource
    private UserFeign userFeign;

    @Override
    public void add(TargetYieldEntity targetYieldEntity) {
        // TODO:校验重复
        TargetYieldEntity entity = targetYieldRepository.getByEntity(targetYieldEntity);
        Assert.isNull(entity, BasicDataResponseCode.TARGET_YIELD_EXISTED);
        //校验机种
        MachineTypeEntity machineTypeEntity = machineTypeRepository.getEntityByMachineTypeId(targetYieldEntity.getMachineTypeId());
        Assert.notNull(machineTypeEntity, BasicDataResponseCode.MACHINE_TYPE_IS_NULL, targetYieldEntity.getMachineTypeId());
        if (CheckStatusType.NO_CHECK.equals(machineTypeEntity.getStatus())) {
            throw new BusinessException(BasicDataResponseCode.MACHINE_TYPE_IS_NO_CHECK, machineTypeEntity.getMachineTypeId());
        }
        targetYieldEntity.setMachineTypeName(machineTypeEntity.getName());
        // TODO:生成序列号
        String targetYieldId = idGenerator.generateTargetYieldId();
        targetYieldEntity.setYieldId(targetYieldId);
        targetYieldEntity.setStatus(CheckStatusType.NO_CHECK);
        targetYieldRepository.add(targetYieldEntity);
    }

    @Override
    public void edit(TargetYieldEntity targetYieldEntity) {
        TargetYieldEntity entity = targetYieldRepository.getByEntity(targetYieldEntity);
        Assert.isNull(entity, BasicDataResponseCode.TARGET_YIELD_EXISTED);
        //校验机种
        MachineTypeEntity machineTypeEntity = machineTypeRepository.getEntityByMachineTypeId(targetYieldEntity.getMachineTypeId());
        Assert.notNull(machineTypeEntity, BasicDataResponseCode.MACHINE_TYPE_IS_NULL, targetYieldEntity.getMachineTypeId());
        if (CheckStatusType.NO_CHECK.equals(machineTypeEntity.getStatus())) {
            throw new BusinessException(BasicDataResponseCode.MACHINE_TYPE_IS_NO_CHECK, machineTypeEntity.getMachineTypeId());
        }
        targetYieldEntity.setMachineTypeName(machineTypeEntity.getName());
        targetYieldRepository.edit(targetYieldEntity);
    }

    @Override
    public PageResult<TargetYieldEntity> pageQuery(TargetYieldQueryEntity targetYieldQueryEntity, PageQueryEntity
            pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(targetYieldQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), targetYieldQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                targetYieldQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TargetYieldEntity> pageResult = targetYieldRepository.pageQuery(targetYieldQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public void delete(String yieldId) {
        TargetYieldEntity oldTargetYield = targetYieldRepository.getOne(yieldId);
        Assert.notNull(oldTargetYield, DailyStatisticsResponseCode.TARGET_YIELD_NOT_EXISTED, yieldId);
        Assert.notEquals(oldTargetYield.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.TARGET_YIELD_AUDITED, yieldId);
        targetYieldRepository.delete(yieldId);
    }

    @Override
    public void audit(String yieldId) {
        TargetYieldEntity oldTargetYield = targetYieldRepository.getOne(yieldId);
        Assert.notNull(oldTargetYield, DailyStatisticsResponseCode.TARGET_YIELD_NOT_EXISTED, yieldId);
        Assert.notEquals(oldTargetYield.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.TARGET_YIELD_AUDITED, yieldId);
        targetYieldRepository.audit(yieldId);
    }

    @Override
    public void cancelAudit(String yieldId) {
        TargetYieldEntity oldTargetYield = targetYieldRepository.getOne(yieldId);
        Assert.notNull(oldTargetYield, DailyStatisticsResponseCode.TARGET_YIELD_NOT_EXISTED, yieldId);
        Assert.equals(oldTargetYield.getStatus(), ReviewStatusEnum.SUCCEED.getStatus(),
                DailyStatisticsResponseCode.TARGET_YIELD_AUDIT_CANCELED, yieldId);
        targetYieldRepository.cancelAudit(yieldId);
    }

    @Override
    public TargetYieldEntity detail(TargetYieldQueryEntity targetYieldQueryEntity) {
        return targetYieldRepository.detail(targetYieldQueryEntity);
    }
}