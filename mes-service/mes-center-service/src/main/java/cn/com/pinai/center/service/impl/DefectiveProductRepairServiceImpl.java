package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.SerialNumberResponseCode;
import cn.com.pinai.center.converter.DefectiveProductRepairConverter;
import cn.com.pinai.center.repository.DefectiveProductRepairRepository;
import cn.com.pinai.center.service.DefectiveProductRepairService;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.center.service.MaterialServicel;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DefectiveProductRepairServiceImpl implements DefectiveProductRepairService {

    @Resource
    private DefectiveProductRepairRepository repository;
    @Resource
    private DefectiveProductRepairConverter converter;
    @Resource
    private UserFeign userFeign;
    @Resource
    private ESReportService eSReportService;
    @Resource
    private MaterialServicel materialService;

    @Override
    public boolean add(DefectiveProductRepairEntity defectiveProductRepairEntity) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setMaterialProductionCode(defectiveProductRepairEntity.getMaterialProductionCode());
        MaterialProduceReportEntity one = eSReportService.getOne(materialProduceReportQueryEntity);
        Assert.notNull(one, SerialNumberResponseCode.MARKING_RECORD_IS_NULL, defectiveProductRepairEntity.getMaterialProductionCode());
        if (one != null) {
            MaterialEntity material = materialService.detail(one.getMaterialCode());
            defectiveProductRepairEntity.setMaterialCode(one.getMaterialCode());
            if (material != null) {
                defectiveProductRepairEntity.setMaterialName(material.getName());
            }
            defectiveProductRepairEntity.setOrderId(one.getOrderId());
            defectiveProductRepairEntity.setMachineTypeId(one.getMachineTypeId());
        }
        return repository.add(defectiveProductRepairEntity);
    }

    @Override
    public boolean delete(String id) {
        return repository.delete(id);
    }

    @Override
    public PageResult<DefectiveProductRepairEntity> pageQuery(DefectiveProductRepairQueryEntity defectiveProductRepairQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(defectiveProductRepairQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), defectiveProductRepairQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                defectiveProductRepairQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<DefectiveProductRepairEntity> pageResult = repository.pageQuery(defectiveProductRepairQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

}
