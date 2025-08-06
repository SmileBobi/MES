package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.TcoResistanceEntity;
import cn.com.pinai.center.bean.entity.TcoResistanceQueryEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.converter.TcoResistanceConverter;
import cn.com.pinai.center.repository.EquipmentRepository;
import cn.com.pinai.center.repository.MachineTypeRepository;
import cn.com.pinai.center.repository.ProductionLineRepositoty;
import cn.com.pinai.center.repository.TcoResistanceRepository;
import cn.com.pinai.center.service.TcoResistanceService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BatchHandleResponseCode;
import cn.com.pinai.core.constant.ReviewStatusEnum;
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

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author ljz
 * @description TCO电测阻值规则service接口实现类
 * @date 2024/11/04
 */
@Service
@BatchTypeAnnotation(BatchTypeEnum.TCO_RESISTANCE)
public class TcoResistanceServiceImpl implements TcoResistanceService, BatchHandler<TcoResistanceEntity> {
    @Resource
    private TcoResistanceRepository repository;
    @Resource
    private TcoResistanceConverter converter;
    @Resource
    private UserFeign userFeign;
    @Resource
    private EquipmentRepository equipmentRepository;
    @Resource
    private ProductionLineRepositoty productionLineRepositoty;
    @Resource
    private MachineTypeRepository machineTypeRepository;

    @Override
    public boolean add(TcoResistanceEntity entity) {
        // 验证:一个机种只能有一条规则记录,如重复,提示:该机种阻值规则已存在
        TcoResistanceEntity existEntity = repository.getByMachineTypeName(entity.getMachineTypeName());
        Assert.isNull(existEntity, BasicDataResponseCode.TCO_RESISTANCE_EXIST);
        MachineTypeEntity machineType = machineTypeRepository.getEntityByMachineTypeName(entity.getMachineTypeName());
        Assert.notNull(machineType, BasicDataResponseCode.MACHINE_TYPE_IS_NULL);
        entity.setMachineTypeId(machineType.getId().toString());
        return repository.add(entity);
    }

    @Override
    public boolean edit(TcoResistanceEntity entity) {
        return repository.edit(entity);
    }

    @Override
    public boolean delete(String id) {
        return repository.delete(id);
    }

    @Override
    public PageResult<TcoResistanceEntity> pageQuery(TcoResistanceQueryEntity queryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(queryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), queryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                queryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TcoResistanceEntity> pageResult = repository.pageQuery(queryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public TcoResistanceEntity getByMachineTypeName(String machineTypeName) {
        TcoResistanceEntity entity = repository.getByMachineTypeNameAndStatus(machineTypeName, ReviewStatusEnum.SUCCEED.getStatus());
        InjectRelation.inject(entity);
        return entity;
    }

    @Override
    public TcoResistanceEntity checkEntityExist(String identifyingId) {
        TcoResistanceEntity entity = repository.getByMachineTypeName(identifyingId);
        Assert.notNull(entity, BatchHandleResponseCode.INFO_IS_NULL, identifyingId);
        InjectRelation.inject(entity);
        return entity;
    }

    @Override
    public void batchAgainstReviewHandler(TcoResistanceEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.AGAINST_REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(repository.updateStatus(identifyingId, ReviewStatusEnum.FAIL.getStatus()), BatchHandleResponseCode.REVIEW_ERROR);
    }

    @Override
    public void batchReviewHandler(TcoResistanceEntity entity, String identifyingId) {
        Assert.isFalse(entity.getStatus().equals(ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ALREADY_SUCCESS, identifyingId);
        Assert.isTrue(repository.updateStatus(identifyingId, ReviewStatusEnum.SUCCEED.getStatus()), BatchHandleResponseCode.REVIEW_ERROR);
    }
}
