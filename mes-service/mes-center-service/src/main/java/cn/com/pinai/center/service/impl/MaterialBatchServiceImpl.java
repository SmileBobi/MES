package cn.com.pinai.center.service.impl;

import cn.com.pinai.cache.CacheManager;
import cn.com.pinai.center.bean.api.resp.MaterialBatchCacheOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.MaterialBatchDeductType;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.converter.MaterialBatchConverter;
import cn.com.pinai.center.enums.MaterialBatchNumEnum;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.MaterialBatchService;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.mysql.cj.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 物料产品批次表 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2023-05-25 17:26:41
 */
@Service
@Slf4j
public class MaterialBatchServiceImpl implements MaterialBatchService {

    @Resource
    private MaterialBatchRepository materialBatchRepository;

    @Resource
    private MaterialRepository materialRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private MaterialBatchConverter materialBatchConverter;

    @Resource
    private ReportMsgCacheService reportMsgCacheService;

    @Resource
    private TcoFeedingRepository tcoFeedingRepository;

    @Resource
    private TcoFeedingPrintRecordRepository tcoFeedingPrintRecordRepository;

    @Resource
    private MaterialBillRepository materialBillRepository;

    @Resource
    private CacheManager cacheManager;

    @Override
    public void add(MaterialBatchEntity materialBatchEntity) {
        //校验物料
        String materialCode = materialBatchEntity.getCode();
        MaterialEntity materialEntity = materialRepository.getByCode(materialCode);
        Assert.isFalse(ObjectUtil.isNull(materialEntity), BasicDataResponseCode.MATERIAL_STATUS_FAIL, materialCode);
        MaterialBatchEntity entity = materialBatchRepository.getbyCode(materialCode);
        Assert.isTrue(ObjectUtil.isNull(entity), BasicDataResponseCode.MATERIAL_IS_EXISTED, materialCode);

        //校验批次名称
        if (MaterialBatchNumEnum.BATCH_2.getCode().equals(materialBatchEntity.getBatchNum())) {
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch2Name()), BasicDataResponseCode.BATCH_2_NAME_IS_NULL);
        }

        if (MaterialBatchNumEnum.BATCH_3.getCode().equals(materialBatchEntity.getBatchNum())) {
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch2Name()), BasicDataResponseCode.BATCH_2_NAME_IS_NULL);
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch3Name()), BasicDataResponseCode.BATCH_3_NAME_IS_NULL);
        }

        if (MaterialBatchNumEnum.BATCH_4.getCode().equals(materialBatchEntity.getBatchNum())) {
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch2Name()), BasicDataResponseCode.BATCH_2_NAME_IS_NULL);
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch3Name()), BasicDataResponseCode.BATCH_3_NAME_IS_NULL);
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch4Name()), BasicDataResponseCode.BATCH_4_NAME_IS_NULL);
        }

        materialBatchEntity.setName(materialEntity.getName());
        // TODO:校验重复、生成序列号
        materialBatchRepository.add(materialBatchEntity);
    }

    @Override
    public void edit(MaterialBatchEntity materialBatchEntity) {
        //校验批次名称
        if (MaterialBatchNumEnum.BATCH_2.getCode().equals(materialBatchEntity.getBatchNum())) {
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch2Name()), BasicDataResponseCode.BATCH_2_NAME_IS_NULL);
            if (!StringUtils.isNullOrEmpty(materialBatchEntity.getBatch3Name())) {
                materialBatchEntity.setBatch3Name(null);
            }
        }

        if (MaterialBatchNumEnum.BATCH_3.getCode().equals(materialBatchEntity.getBatchNum())) {
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch2Name()), BasicDataResponseCode.BATCH_2_NAME_IS_NULL);
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch3Name()), BasicDataResponseCode.BATCH_3_NAME_IS_NULL);
        }

        if (MaterialBatchNumEnum.BATCH_4.getCode().equals(materialBatchEntity.getBatchNum())) {
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch2Name()), BasicDataResponseCode.BATCH_2_NAME_IS_NULL);
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch3Name()), BasicDataResponseCode.BATCH_3_NAME_IS_NULL);
            Assert.isFalse(StringUtils.isNullOrEmpty(materialBatchEntity.getBatch4Name()), BasicDataResponseCode.BATCH_4_NAME_IS_NULL);
        }
        materialBatchRepository.edit(materialBatchEntity);
        MaterialBatchEntity entity = materialBatchRepository.getById(materialBatchEntity.getId());
        String materialCode = entity.getCode();
        List<String> tcoLotLikeKeys = reportMsgCacheService.getTcoLotLikeKeys();
        if(tcoLotLikeKeys != null){
            tcoLotLikeKeys.parallelStream().forEach(item -> {
                if(item.contains(materialCode)){
                    cacheManager.del(item);
                }
            });
        }
    }

    @Override
    public PageResult<MaterialBatchEntity> pageQuery(MaterialBatchQueryEntity materialBatchQueryEntity, PageQueryEntity
            pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(materialBatchQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), materialBatchQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                materialBatchQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            } else {
                List<String> isNotExist = new ArrayList();
                isNotExist.add("0000000");
                materialBatchQueryEntity.setUserIds(isNotExist);
            }
        }
        PageResult<MaterialBatchEntity> pageResult = materialBatchRepository.pageQuery(materialBatchQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public void delete(Integer materialBatchId) {
        MaterialBatchEntity entity = materialBatchRepository.getById(materialBatchId.longValue());
        String materialCode = entity.getCode();
        boolean result = materialBatchRepository.delete(materialBatchId);
        if(result){
            List<String> tcoLotLikeKeys = reportMsgCacheService.getTcoLotLikeKeys();
            if(tcoLotLikeKeys != null){
                tcoLotLikeKeys.parallelStream().forEach(item -> {
                    if(item.contains(materialCode)){
                        cacheManager.del(item);
                    }
                });
            }
        }
    }

    @Override
    public MaterialBatchCacheOutput getByMaterialCode(String equipment, String materialCode) {
        MaterialBatchCacheOutput tcoLotCache = reportMsgCacheService.getTcoLotCache(equipment, materialCode);
        if (ObjectUtil.isNull(tcoLotCache)) {
            MaterialBatchEntity entity = materialBatchRepository.getbyCode(materialCode);
            Assert.isFalse(ObjectUtil.isNull(entity), BasicDataResponseCode.MATERIAL_BATCH_IS_NULL);
            tcoLotCache = materialBatchConverter.entityToCacheOut(entity);
            reportMsgCacheService.setTcoLotCache(equipment, materialCode, tcoLotCache);
        }

        return tcoLotCache;
    }

    @Override
    public MaterialBatchCacheOutput switchTcoLot(MaterialBatchSwitchEntity materialBatchSwitchEntity) {
        MaterialBatchCacheOutput tcoLotCache = reportMsgCacheService.getTcoLotCache(materialBatchSwitchEntity.getEquipment(), materialBatchSwitchEntity.getMaterialCode());
        String oldBatchValue = materialBatchSwitchEntity.getOldBatchValue();
        String newBatchValue = materialBatchSwitchEntity.getNewBatchValue();
        Assert.isFalse(oldBatchValue.equals(newBatchValue), ReportResponseCode.OLD_TCO_LOT_IS_CONSISTENT);
        if (ObjectUtil.isNull(tcoLotCache)) {
            MaterialBatchEntity entity = materialBatchRepository.getbyCode(materialBatchSwitchEntity.getMaterialCode());
            Assert.isFalse(ObjectUtil.isNull(entity), BasicDataResponseCode.MATERIAL_BATCH_IS_NULL);
            tcoLotCache = materialBatchConverter.entityToCacheOut(entity);
        }else {
            String batch1Value = tcoLotCache.getBatch1Value();
            String batch2Value = tcoLotCache.getBatch2Value();
            String batch3Value = tcoLotCache.getBatch3Value();
            String batch4Value = tcoLotCache.getBatch4Value();
            switch (materialBatchSwitchEntity.getType()) {
                case 1:
                    if(!StringUtils.isNullOrEmpty(batch1Value)){
                        Assert.isTrue(oldBatchValue.equals(batch1Value),
                                ReportResponseCode.TCO_LOT_IS_ERROR,tcoLotCache.getBatch1Name());
                    }
                    break;
                case 2:
                    if(!StringUtils.isNullOrEmpty(batch2Value)){
                        Assert.isTrue(oldBatchValue.equals(batch2Value),
                                ReportResponseCode.TCO_LOT_IS_ERROR,tcoLotCache.getBatch2Name());
                    }
                    break;
                case 3:
                    if(!StringUtils.isNullOrEmpty(batch3Value)){
                        Assert.isTrue(oldBatchValue.equals(batch3Value),
                                ReportResponseCode.TCO_LOT_IS_ERROR,tcoLotCache.getBatch3Name());
                    }
                    break;
                case 4:
                    if(!StringUtils.isNullOrEmpty(batch4Value)){
                        Assert.isTrue(oldBatchValue.equals(batch4Value),
                                ReportResponseCode.TCO_LOT_IS_ERROR,tcoLotCache.getBatch3Name());
                    }
                    break;
                default:
                    break;
            }
            if(!StringUtils.isNullOrEmpty(batch1Value)){
                Assert.isFalse(newBatchValue.equals(batch1Value),
                        ReportResponseCode.TCO_LOT_IS_CONSISTENT);
            }
            if(!StringUtils.isNullOrEmpty(batch2Value)){
                Assert.isFalse(newBatchValue.equals(batch2Value),
                        ReportResponseCode.TCO_LOT_IS_CONSISTENT);
            }
            if(!StringUtils.isNullOrEmpty(batch3Value)){
                Assert.isFalse(newBatchValue.equals(batch3Value),
                        ReportResponseCode.TCO_LOT_IS_CONSISTENT);
            }
            if(!StringUtils.isNullOrEmpty(batch4Value)){
                Assert.isFalse(newBatchValue.equals(batch4Value),
                        ReportResponseCode.TCO_LOT_IS_CONSISTENT);
            }


        }
        String productionLineId= materialBatchSwitchEntity.getProductionLineId();
        if (MaterialBatchDeductType.RELEASE.equals(tcoLotCache.getDeductType())) {
            //校验原批次
            TcoFeedingEntity oldTcoFeedingEntity = tcoFeedingRepository.getEntity(oldBatchValue,materialBatchSwitchEntity.getMaterialCode(),productionLineId);
            Assert.isFalse(ObjectUtil.isNull(oldTcoFeedingEntity), ReportResponseCode.DC_FEEDING_IS_NULL, oldBatchValue);
            //物料清单
            MaterialBillEntity oldMaterialBillEntity = materialBillRepository.getByCode(oldTcoFeedingEntity.getFinishedProductMaterialCode(), oldTcoFeedingEntity.getShipmentItemNo());
            Assert.isFalse(ObjectUtil.isNull(oldMaterialBillEntity), ReportResponseCode.DC_MATERIAL_BILL_IS_NULL, oldBatchValue);

            //校验剩余数量
            Integer oldResidueNum = oldTcoFeedingEntity.getCount() - oldTcoFeedingEntity.getDeductionOfRemainingQuantity();
            Assert.isTrue(oldResidueNum < oldMaterialBillEntity.getDosage().intValue(), ReportResponseCode.FEEDING_COUT_IS_ENOUGH, oldBatchValue);

            //校验新批次
            TcoFeedingEntity newTcoFeedingEntity = tcoFeedingRepository.getEntity(newBatchValue,materialBatchSwitchEntity.getMaterialCode(),productionLineId);
            Assert.isFalse(ObjectUtil.isNull(newTcoFeedingEntity), ReportResponseCode.DC_FEEDING_IS_NULL, newBatchValue);
            //物料清单
            MaterialBillEntity newMaterialBillEntity = materialBillRepository.getByCode(oldTcoFeedingEntity.getFinishedProductMaterialCode(), oldTcoFeedingEntity.getShipmentItemNo());
            Assert.isFalse(ObjectUtil.isNull(newMaterialBillEntity), ReportResponseCode.DC_MATERIAL_BILL_IS_NULL, newBatchValue);
            Assert.isTrue(oldMaterialBillEntity.getMaterialCode().equals(newMaterialBillEntity.getMaterialCode()), ReportResponseCode.MATERIAL_IS_INCONSISTENT, newBatchValue);

            //校验剩余数量
            Integer newResidueNum = newTcoFeedingEntity.getCount() - newTcoFeedingEntity.getDeductionOfRemainingQuantity();
            Assert.isTrue(newResidueNum > newMaterialBillEntity.getDosage().intValue(), ReportResponseCode.NEW_FEEDING_COUT_IS_INSUFFICIENT, newBatchValue);

        } else if (MaterialBatchDeductType.RELEASELABEL.equals(tcoLotCache.getDeductType())) {//投料标签扣除
            //校验原二维码
            TcoFeedingPrintRecordEntity oldTcoFeedingPrintRecord = tcoFeedingPrintRecordRepository.getByQrCode(oldBatchValue);
            Assert.isFalse(ObjectUtil.isNull(oldTcoFeedingPrintRecord), ReportResponseCode.DC_FEEDING_RECORD_IS_NULL, oldBatchValue);
            //物料清单
            MaterialBillEntity oldMaterialBillEntity = materialBillRepository.getByCode(oldTcoFeedingPrintRecord.getFinishedProductMaterialCode(), oldTcoFeedingPrintRecord.getShipmentItemNo());
            Assert.isFalse(ObjectUtil.isNull(oldMaterialBillEntity), ReportResponseCode.DC_MATERIAL_BILL_IS_NULL, oldBatchValue);

            //校验剩余数量
            Integer oldResidueNum = oldTcoFeedingPrintRecord.getCount() - oldTcoFeedingPrintRecord.getDeductionOfRemainingQuantity();
            Assert.isTrue(oldResidueNum < oldMaterialBillEntity.getDosage().intValue(), ReportResponseCode.FEEDING_COUT_IS_ENOUGH, oldBatchValue);

            //校验新二维码
            TcoFeedingPrintRecordEntity newTcoFeedingPrintRecord = tcoFeedingPrintRecordRepository.getByQrCode(newBatchValue);
            Assert.isFalse(ObjectUtil.isNull(newTcoFeedingPrintRecord), ReportResponseCode.DC_FEEDING_RECORD_IS_NULL, newBatchValue);

            //校验原批次二维码剩余数量
            if(!oldTcoFeedingPrintRecord.getFeedingId().equals(newTcoFeedingPrintRecord.getFeedingId())) {
                List<TcoFeedingPrintRecordEntity> recordEntityList = tcoFeedingPrintRecordRepository.getByFeedingId(oldTcoFeedingPrintRecord.getFeedingId());
                recordEntityList.parallelStream().forEach(item->{
                    Assert.isFalse(item.getResidueCount() > oldMaterialBillEntity.getDosage().intValue(), ReportResponseCode.FEEDING_COUT_IS_ENOUGH,item.getMaterialCode());
                });
            }

            //物料清单
            MaterialBillEntity newMaterialBillEntity = materialBillRepository.getByCode(oldTcoFeedingPrintRecord.getFinishedProductMaterialCode(), oldTcoFeedingPrintRecord.getShipmentItemNo());
            Assert.isFalse(ObjectUtil.isNull(newMaterialBillEntity), ReportResponseCode.DC_MATERIAL_BILL_IS_NULL, newBatchValue);
            Assert.isTrue(oldMaterialBillEntity.getMaterialCode().equals(newMaterialBillEntity.getMaterialCode()), ReportResponseCode.MATERIAL_IS_INCONSISTENT, newBatchValue);

            //校验剩余数量
            Integer newResidueNum = newTcoFeedingPrintRecord.getCount() - newTcoFeedingPrintRecord.getDeductionOfRemainingQuantity();
            Assert.isTrue(newResidueNum > newMaterialBillEntity.getDosage().intValue(), ReportResponseCode.NEW_FEEDING_COUT_IS_INSUFFICIENT, newBatchValue);
        }

        switch (materialBatchSwitchEntity.getType()) {
            case 1:
                tcoLotCache.setOldBatch1Value(oldBatchValue);
                tcoLotCache.setBatch1Value(newBatchValue);
                break;
            case 2:
                tcoLotCache.setOldBatch2Value(oldBatchValue);
                tcoLotCache.setBatch2Value(newBatchValue);
                break;
            case 3:
                tcoLotCache.setOldBatch3Value(oldBatchValue);
                tcoLotCache.setBatch3Value(newBatchValue);
                break;
            case 4:
                tcoLotCache.setOldBatch4Value(oldBatchValue);
                tcoLotCache.setBatch4Value(newBatchValue);
                break;
            default:
                break;
        }
        reportMsgCacheService.setTcoLotCache(materialBatchSwitchEntity.getEquipment(),materialBatchSwitchEntity.getMaterialCode(),tcoLotCache);
        reportMsgCacheService.expireTcoLotCache(materialBatchSwitchEntity.getEquipment(),materialBatchSwitchEntity.getMaterialCode(),86400 * 30L);
        return tcoLotCache;
    }

    @Override
    public MaterialBatchEntity getOneByCode(String materialCode) {
        return materialBatchRepository.getOneByCode(materialCode);
    }
}
