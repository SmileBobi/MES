package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentEntity;
import cn.com.pinai.center.bean.entity.ShutdownCleanMaterialEquipmentQueryEntity;
import cn.com.pinai.center.repository.ShutdownCleanMaterialEquipmentRepository;
import cn.com.pinai.center.service.ShutdownCleanMaterialEquipmentService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

/**
 * TCO投料服务impl
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Service
public class ShutdownCleanMaterialEquipmentServiceImpl implements ShutdownCleanMaterialEquipmentService {

    @Resource
    private ShutdownCleanMaterialEquipmentRepository shutdownCleanMaterialEquipmentRepository;
    @Resource
    private UserFeign userFeign;

    @Override
    public void add(ShutdownCleanMaterialEntity entity) {
        // 判断该设备是否存在记录，若存在即更新，反之则新增
        ShutdownCleanMaterialEquipmentEntity shutdownCleanMaterialEquipmentEntity = shutdownCleanMaterialEquipmentRepository.getOneByEquipmentId(entity.getEquipmentId());
        if (ObjectUtil.isNull(shutdownCleanMaterialEquipmentEntity)) {
            shutdownCleanMaterialEquipmentEntity = new ShutdownCleanMaterialEquipmentEntity();
            shutdownCleanMaterialEquipmentEntity.setEquipmentId(entity.getEquipmentId());
            shutdownCleanMaterialEquipmentEntity.setEquipmentName(entity.getEquipmentName());
            shutdownCleanMaterialEquipmentEntity.setStartTime(entity.getStartTime());
            shutdownCleanMaterialEquipmentEntity.setEndTime(entity.getEndTime());
            shutdownCleanMaterialEquipmentEntity.setStatus(YesOrNotEnum.YES.getStatus());
            shutdownCleanMaterialEquipmentRepository.add(shutdownCleanMaterialEquipmentEntity);
        } else {
            shutdownCleanMaterialEquipmentEntity.setStartTime(entity.getStartTime());
            shutdownCleanMaterialEquipmentEntity.setEndTime(entity.getEndTime());
            shutdownCleanMaterialEquipmentEntity.setStatus(YesOrNotEnum.YES.getStatus());
            shutdownCleanMaterialEquipmentRepository.edit(shutdownCleanMaterialEquipmentEntity);
        }
    }

    @Override
    public PageResult<ShutdownCleanMaterialEquipmentEntity> pageQuery(ShutdownCleanMaterialEquipmentQueryEntity shutdownCleanMaterialEquipmentQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(shutdownCleanMaterialEquipmentQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), shutdownCleanMaterialEquipmentQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                shutdownCleanMaterialEquipmentQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<ShutdownCleanMaterialEquipmentEntity> pageResult = shutdownCleanMaterialEquipmentRepository.pageQuery(shutdownCleanMaterialEquipmentQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public ShutdownCleanMaterialEquipmentEntity getOneByEquipmentId(String equipmentId) {
        return shutdownCleanMaterialEquipmentRepository.getOneByEquipmentId(equipmentId);
    }

}
