package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.resp.ProductionLineOutInfo;
import cn.com.pinai.center.bean.entity.LabelPrintEntity;
import cn.com.pinai.center.bean.entity.LabelPrintQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.bean.entity.MaterialQueryEntity;
import cn.com.pinai.center.constant.WorkshopResponseCode;
import cn.com.pinai.center.converter.ProductionLineConverter;
import cn.com.pinai.center.repository.LabelPrintRepository;
import cn.com.pinai.center.repository.MaterialRepository;
import cn.com.pinai.center.repository.ProductionLineRepositoty;
import cn.com.pinai.center.service.LabelPrintServiceI;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.batch.BatchHandler;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * TCO标签打印服务impl
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Service
public class LabelPrintServiceImpl implements LabelPrintServiceI, BatchHandler<LabelPrintEntity> {

    @Resource
    private LabelPrintRepository labelPrintRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private MaterialRepository materialRepository;

    @Resource
    private ProductionLineConverter lineConverter;

    @Resource
    private ProductionLineRepositoty lineRepositoty;

    @Override
    public void add(List<LabelPrintEntity> labelPrintList) {
        labelPrintRepository.add(labelPrintList);
    }

    @Override
    public void edit(LabelPrintEntity labelPrintEntity) {
        labelPrintRepository.edit(labelPrintEntity);
    }

    @Override
    public boolean delete(String batchCode) {
        LabelPrintEntity entity = labelPrintRepository.getEntityByBatchCode(batchCode);
        return labelPrintRepository.delete(batchCode);
    }

    @Override
    public PageResult<LabelPrintEntity> pageQuery(LabelPrintQueryEntity labelPrintQueryEntity, PageQueryEntity pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(labelPrintQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), labelPrintQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                labelPrintQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<LabelPrintEntity> pageResult = labelPrintRepository.pageQuery(labelPrintQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<LabelPrintEntity> allLabelPrint() {
        return labelPrintRepository.allLabelPrint();
    }

    @Override
    public LabelPrintEntity checkEntityExist(String batchCode) {
        LabelPrintEntity labelPrin = labelPrintRepository.getEntityByBatchCode(batchCode);
        Assert.notNull(labelPrin, WorkshopResponseCode.WORKSHOP_IS_NULL, batchCode);
        return labelPrin;
    }

    @Override
    public List<MaterialEntity> listMaterialByMaterialCode(String materialCode) {
        List<MaterialEntity> materialEntities = materialRepository.listMaterialByMaterialCode(materialCode);
        List<String> materialCodes = materialEntities.stream()
                .map(MaterialEntity::getCode)
                .collect(Collectors.toList());
        MaterialQueryEntity materialQueryEntity = new MaterialQueryEntity();
        materialQueryEntity.setCode(materialCode);
        return materialRepository.list(materialQueryEntity);
    }

    @Override
    public List<ProductionLineOutInfo> queryAllLine() {
        return lineConverter.entitiesToOutList(lineRepositoty.allProductionLine());
    }

    @Override
    public LabelPrintEntity getLatestInfo() {
        LabelPrintEntity entity = labelPrintRepository.getLatestInfo();
        if (entity == null){
            entity = new LabelPrintEntity();
            entity.setFeedingTime(new Date());
        }
        InjectRelation.inject(entity);
        return entity;
    }

}
