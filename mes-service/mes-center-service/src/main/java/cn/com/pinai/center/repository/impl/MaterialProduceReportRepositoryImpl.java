package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.req.MaterialErrorInfoReq;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportAddReq;
import cn.com.pinai.center.bean.api.resp.ProductionErrorCensusOutInfo;
import cn.com.pinai.center.bean.api.resp.ReportDateOutInfo;
import cn.com.pinai.center.bean.dataobject.MaterialProduceReportDO;
import cn.com.pinai.center.bean.dataobject.MaterialProduceReportTemp;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.mapper.MaterialProduceReportMapper;
import cn.com.pinai.center.mapper.MaterialProduceReportTempMapper;
import cn.com.pinai.center.repository.ESReportRepository;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import cn.com.pinai.user.enums.CrackOperationTypeEnum;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.CountDownLatch;

/**
 * <p>
 * 物料工序报工表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
@Repository
@Slf4j
public class MaterialProduceReportRepositoryImpl extends ServiceImpl<MaterialProduceReportMapper, MaterialProduceReportDO> implements
        MaterialProduceReportRepository {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private MaterialProduceReportMapper materialProduceReportMapper;

    @Resource
    private ESReportRepository esReportRepository;

    @Autowired
    private MaterialProduceReportTempMapper materialProduceReportTempMapper;

    @Override
    public boolean add(MaterialProduceReportEntity materialProduceReportEntity) {
        MaterialProduceReportDO materialProduceReportDO = materialProduceReportConverter.entityToDo
                (materialProduceReportEntity);
        return super.save(materialProduceReportDO);
    }

    @Override
    public boolean edit(MaterialProduceReportEntity materialProduceReportEntity) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setReportId(materialProduceReportEntity.getReportId());
        if(StringUtils.isNotBlank(materialProduceReportEntity.getMaterialProductionCode())){
            updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProduceReportEntity.getMaterialProductionCode());
        }else{
            MaterialProduceReportEntity entity = esReportRepository.getOne(materialProduceReportQueryEntity);
            if (entity != null) {
                if (StringUtils.isNotBlank(entity.getMaterialProductionCode())) {
                    updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, entity.getMaterialProductionCode());
                }
            }
        }
        updateWrapper.eq(MaterialProduceReportDO::getReportId, materialProduceReportEntity.getReportId());
        updateWrapper.set(MaterialProduceReportDO::getReportLock, materialProduceReportEntity.getReportLock());
        return super.update(updateWrapper);
    }

    @Override
    public boolean editDataB(MaterialProduceReportEntity materialProduceReportEntity) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setReportId(materialProduceReportEntity.getReportId());
        MaterialProduceReportEntity entity = esReportRepository.getOldOne(materialProduceReportQueryEntity);
        if (entity != null) {
            if (StringUtils.isNotBlank(entity.getMaterialProductionCode())) {
                updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, entity.getMaterialProductionCode());
            }
        }
        if (materialProduceReportEntity.getResult() != null) {
            updateWrapper.set(MaterialProduceReportDO::getResult, materialProduceReportEntity.getResult());
        }
        updateWrapper.eq(MaterialProduceReportDO::getReportId, materialProduceReportEntity.getReportId());
        updateWrapper.set(MaterialProduceReportDO::getExtraInfo, materialProduceReportEntity.getExtraInfo());
        updateWrapper.set(MaterialProduceReportDO::getErrorCode, materialProduceReportEntity.getErrorCode());
        updateWrapper.set(MaterialProduceReportDO::getNewRecord, materialProduceReportEntity.getNewRecord());
        return super.update(updateWrapper);
    }


    @Override
    public PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity,
                                                             PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialProduceReportQueryEntity);
        queryWrapper.orderByDesc(MaterialProduceReportDO::getOperationTime);
        Page<MaterialProduceReportDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return materialProduceReportConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> queryList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity,
                                                       PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialProduceReportQueryEntity);
        queryWrapper.orderByDesc(MaterialProduceReportDO::getOperationTime);
        queryWrapper.last(" limit 500000 ");
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> list(MaterialProduceReportQueryEntity materialProduceReportQueryEntity) {
//        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(materialProduceReportQueryEntity);
//        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
        return esReportRepository.queryList(materialProduceReportQueryEntity, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
    }

    @Override
    public List<MaterialProduceReportEntity> listByMaterialProductionCode(String materialProductionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.eq(MaterialProduceReportDO::getNewRecord, Boolean.TRUE);
        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        queryWrapper.orderByAsc(MaterialProduceReportDO::getOperationTime);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> queryPackageCode(String materialProductionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.PACK.getType());
        queryWrapper.eq(MaterialProduceReportDO::getNewRecord, Boolean.TRUE);
        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        queryWrapper.orderByAsc(MaterialProduceReportDO::getCreateTime);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> listByMaterialProductionCodeWithoutNewRecord(String materialProductionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.orderByAsc(MaterialProduceReportDO::getCreateTime);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> getAllCCDRecordByProductionCode(String productionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, productionCode);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.CCD.getType());
        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> getAllChipRecordByProductionCode(String productionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, productionCode);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.CHIP.getType());
        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> getAllCrackRecordByProductionCode(String materialProductionCode) {

        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.CRACK.getType());
        queryWrapper.eq(MaterialProduceReportDO::getNewRecord, true);
//        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.TRUE);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> getAllFirstJudgmentCrackRecordByProductionCode(String materialProductionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.CRACK.getType());
        queryWrapper.in(MaterialProduceReportDO::getOperationType, CrackOperationTypeEnum.EQUIPMENT_FIRST_JUDGMENT.getType(), CrackOperationTypeEnum.PERSON_FIRST_JUDGMENT.getType());
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> getAllEquipmentRepeatCrackRecordByProductionCode(String materialProductionCode) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setMaterialProductionCode(materialProductionCode);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.CRACK.getType());
        materialProduceReportQueryEntity.setOperationType(CrackOperationTypeEnum.EQUIPMENT_REPEAT_JUDGMENT.getType());
        return esReportRepository.queryList(materialProduceReportQueryEntity, Boolean.FALSE, Boolean.FALSE, Boolean.TRUE);
    }

    @Override
    public List<MaterialProduceReportEntity> getAllFirstJudgmentSolderRecordByProductionCode(String materialProductionCode) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setMaterialProductionCode(materialProductionCode);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.SOLDER_PAD.getType());
        materialProduceReportQueryEntity.setOperationType(CCDOperationTypeEnum.FIRST_JUDGMENT.getType());
        return esReportRepository.queryList(materialProduceReportQueryEntity, Boolean.FALSE, Boolean.FALSE, Boolean.TRUE);
    }

    @Override
    public List<MaterialProduceReportEntity> getAllNTCRecordByProductionCode(String materialProductionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.NTC.getType());
        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> getAllResistanceRecordByProductionCode(String productionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, productionCode);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.RESISTOR.getType());
        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public MaterialProduceReportEntity getOneByReportId(String reportId) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setReportId(reportId);
        return esReportRepository.getOne(materialProduceReportQueryEntity);
    }

    @Override
    public boolean delete(String reportId) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setReportId(reportId);
        MaterialProduceReportEntity entity = esReportRepository.getOne(materialProduceReportQueryEntity);
        if (entity != null) {
            if (StringUtils.isNotBlank(entity.getMaterialProductionCode())) {
                updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, entity.getMaterialProductionCode());
            } else {
                log.info("报工单据编号 {} 异常,{} 为空", reportId, entity.getMaterialProductionCode());
            }
        } else {
            log.info("报工单据编号:{} 为空", reportId);
        }
        updateWrapper.eq(MaterialProduceReportDO::getReportId, reportId);
        updateWrapper.set(MaterialProduceReportDO::getDeleted, new Date());
        return super.update(updateWrapper);
    }

    @Override
    public boolean deleteByMaterialProductionCode(String reportId, String materialProductionCode) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.set(MaterialProduceReportDO::getDeleted, new Date());
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        updateWrapper.eq(MaterialProduceReportDO::getReportId, reportId);
        return super.update(updateWrapper);
    }

    @Override
    public boolean deleteByMaterialProductionCodeAndReportType(String reportType, String materialProductionCode) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.set(MaterialProduceReportDO::getDeleted, new Date());
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        updateWrapper.eq(MaterialProduceReportDO::getReportType, reportType);
        return super.update(updateWrapper);
    }

    @Override
    public boolean deleteByReportId(String reportId) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getReportId, reportId);
        updateWrapper.set(MaterialProduceReportDO::getDeleted, new Date());
        return super.update(updateWrapper);
    }

    @Override
    public boolean updateWeldMouldInfo(String reportId, String materialProductionCode, String abrasivesCode) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setReportId(reportId);
        updateWrapper.eq(MaterialProduceReportDO::getReportId, reportId);
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        updateWrapper.set(MaterialProduceReportDO::getExtraInfo, abrasivesCode);
        return super.update(updateWrapper);
    }

    @Override
    public ReportCensusEntity getReportCensus(ReportCensusQueryEntity entity) {
//        return materialProduceReportMapper.getReportCensus(entity);
        return esReportRepository.getReportCensus(entity);
    }

    @Override
    public List<MaterialProduceReportEntity> getReportData(ReportCensusQueryEntity entity, boolean result) {
        return esReportRepository.getReportData(entity, result);
    }

    @Override
    public boolean updateRecordSign(String reportId) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setReportId(reportId);
        MaterialProduceReportEntity entity = esReportRepository.getOne(materialProduceReportQueryEntity);
        if (entity != null) {
            if (StringUtils.isNotBlank(entity.getMaterialProductionCode())) {
                updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, entity.getMaterialProductionCode());
            }
        }
        updateWrapper.eq(MaterialProduceReportDO::getReportId, reportId);
        updateWrapper.set(MaterialProduceReportDO::getNewRecord, Boolean.FALSE);
        return super.update(updateWrapper);
    }

    @Override
    public Double excellentRateCensus(ReportCensusQueryEntity cqReqToRCQueryEntity) {
        return esReportRepository.getReportCensus(cqReqToRCQueryEntity).getYieldRate();
    }

    @Override
    public Long getProductOutDetailStat(ProductOutDetailQueryEntity entity) {
        MaterialProduceReportQueryEntity queryEntity = new MaterialProduceReportQueryEntity();
        List<Date> operationTimeInterval = new ArrayList<>();
        operationTimeInterval.add(entity.getStartTime());
        operationTimeInterval.add(entity.getEndTime());
        queryEntity.setOperationTimeInterval(operationTimeInterval);
        queryEntity.setMachineTypeId(entity.getMachineTypeId());
        queryEntity.setProcedureCode(entity.getProcedureId());
        return esReportRepository.selectCount(queryEntity);
    }

    @Override
    public Long produceNgYield(ProduceNgYieldQueryEntity entity) {
        MaterialProduceReportQueryEntity queryEntity = new MaterialProduceReportQueryEntity();
        List<Date> operationTimeInterval = new ArrayList<>();
        operationTimeInterval.add(DateHelper.asDate(entity.getStartTime()));
        operationTimeInterval.add(DateHelper.asDate(entity.getEndTime()));
        queryEntity.setOperationTimeInterval(operationTimeInterval);
        queryEntity.setMachineTypeId(entity.getMachineTypeId());
        queryEntity.setProcedureCode(entity.getProcedureId());
        queryEntity.setResult(entity.getResult());
        return esReportRepository.selectCount(queryEntity);
    }

    @Override
    public ProcedureYieldEntity getProcedureYield(ProcedureYieldQueryEntity entity) {
//        return materialProduceReportMapper.getProcedureYield(entity);
        ProcedureYieldEntity procedureYieldEntity = new ProcedureYieldEntity();
        MaterialProduceReportQueryEntity queryEntity = new MaterialProduceReportQueryEntity();
        List<Date> operationTimeInterval = new ArrayList<>();
        operationTimeInterval.add(DateHelper.asDate(entity.getStartTime()));
        operationTimeInterval.add(DateHelper.asDate(entity.getEndTime()));
        queryEntity.setOperationTimeInterval(operationTimeInterval);
        queryEntity.setMachineTypeId(entity.getMachineTypeId());
        queryEntity.setProcedureCode(entity.getProcedureCode());
        queryEntity.setResult(1);
        procedureYieldEntity.setOkNum(new Long(esReportRepository.selectCount(queryEntity)).intValue());
        return procedureYieldEntity;
    }

    @Override
    public List<ProductionErrorCensusOutInfo> productionErrorCensus(ProductionErrorCensusEntity params) {
        return materialProduceReportConverter.errorEntitysToOutInfos(esReportRepository.getErrorCensus(params));
    }

    @Override
    public MaterialProduceReportEntity productionCodeQueryReport(String productionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.PACK.getType());
        query.eq(MaterialProduceReportDO::getMaterialProductionCode, productionCode);
        query.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        return materialProduceReportConverter.doToEntity(super.getOne(query));
    }

    @Override
    public Boolean updatePackageReportPackageCode(String materialProductionCode, String newPackageCode, String oldPackageCode) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        updateWrapper.eq(MaterialProduceReportDO::getPackageCode, oldPackageCode);
        updateWrapper.set(MaterialProduceReportDO::getPackageCode, newPackageCode);
        return super.update(new MaterialProduceReportDO(), updateWrapper);
    }

    @Override
    @Async(value = "ShardingTaskExecutor")
    public void shardingTempData(int i, CountDownLatch latch, int pageNum, int size) {
        if (i > pageNum) {
            latch.countDown();
            return;
        }
        Page<MaterialProduceReportTemp> page = new Page<>(i, size);
        IPage<MaterialProduceReportTemp> iPage = materialProduceReportTempMapper.pageSelect(page);
        List<MaterialProduceReportTemp> list = iPage.getRecords();
        int index = 1;
        for (MaterialProduceReportTemp materialProduceReport : list) {
            try {
                materialProduceReportMapper.insert(materialProduceReport);
                log.warn(Thread.currentThread().getName() + "===>" + index + "/" + size + "(" + i + "/" + pageNum + ")");
            } catch (Exception e) {
                System.out.println("error when sharding temp data id: " + materialProduceReport.getId() + "; " + e);
            }
            index++;
        }
        latch.countDown();
    }

    @Override
    public void truncateTempData() {
        materialProduceReportTempMapper.truncateTempData();
    }

    @Override
    public List<MaterialProduceReportEntity> listByConditions(String abrasivesCode, String productionCode, String productionLine, String equipmentName) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.PACK.getType());
        if (abrasivesCode != null && abrasivesCode != "" && abrasivesCode.length() > 0) {
            query.eq(MaterialProduceReportDO::getExtraInfo, abrasivesCode);
        }
        if (productionCode != null && productionCode != "" && productionCode.length() > 0) {
            query.eq(MaterialProduceReportDO::getMaterialProductionCode, productionCode);
        }
        if (productionLine != null && productionLine != "" && productionLine.length() > 0) {
            query.eq(MaterialProduceReportDO::getProductionLineName, productionLine);
        }
        if (equipmentName != null && equipmentName != "" && equipmentName.length() > 0) {
            query.eq(MaterialProduceReportDO::getEquipmentName, equipmentName);
        }
        query.orderByDesc(MaterialProduceReportDO::getCreateTime);
        query.last(" limit 1");
        return materialProduceReportConverter.dosToEntities(super.list(query));
    }

    @Override
    public MaterialProduceReportEntity getOneByConditions(String materialProductionCode, String packageCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        query.eq(MaterialProduceReportDO::getPackageCode, packageCode);
        return materialProduceReportConverter.doToEntity(super.getOne(query));
    }

    @Override
    public MaterialProduceReportEntity getWeldReport(String materialProductionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        query.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.SOLDERING.getType());
        return materialProduceReportConverter.doToEntity(super.getOne(query));
    }

    @Override
    public MaterialProduceReportEntity getFirstProductionByPackageCode(String packageCode) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setPackageCode(packageCode);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.PACK.getType());
        return esReportRepository.getOneBySort(materialProduceReportQueryEntity, "update_time", "asc");
    }

    @Override
    public Boolean updateProductionCode(String newProductionCode, String oldProductionCode) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, oldProductionCode);
        updateWrapper.set(MaterialProduceReportDO::getMaterialProductionCode, newProductionCode);
        return super.update(new MaterialProduceReportDO(), updateWrapper);
    }

    @Override
    public List<MaterialProduceReportEntity> listByReportType(String reportType, Date startTime, Date endTime) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setReportType(reportType);
        materialProduceReportQueryEntity.setOperationType("2");
        List<Date> operationTimeInterval = new ArrayList<>();
        operationTimeInterval.add(startTime);
        operationTimeInterval.add(endTime);
        materialProduceReportQueryEntity.setOperationTimeInterval(operationTimeInterval);
        return esReportRepository.queryList(materialProduceReportQueryEntity, Boolean.FALSE, Boolean.TRUE, Boolean.TRUE);
    }

    @Override
    public MaterialProduceReportEntity getOneByProductionCodeAndReportType(String materialProductionCode, String reportType, String gaugeCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        query.eq(MaterialProduceReportDO::getReportType, reportType);
        query.eq(MaterialProduceReportDO::getExtraInfo, gaugeCode);
        return materialProduceReportConverter.doToEntity(super.getOne(query));
    }

    @Override
    public MaterialProduceReportEntity getByProductionCodeAndReportType(String materialProductionCode, String reportType) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        query.eq(MaterialProduceReportDO::getReportType, reportType);
        query.eq(MaterialProduceReportDO::getNewRecord, Boolean.TRUE);
        query.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        return materialProduceReportConverter.doToEntity(super.getOne(query));
    }

    @Override
    public MaterialProduceReportEntity getOneByProductionCodeAndReportTypeAndEquipmentId(String materialProductionCode, String reportType, String equipmentId) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        query.eq(MaterialProduceReportDO::getReportType, reportType);
        query.eq(MaterialProduceReportDO::getEquipmentId, equipmentId);
        return materialProduceReportConverter.doToEntity(super.getOne(query));
    }

    @Override
    public List<MaterialProduceReportEntity> getAllInspectionRecordByProductionCode(String productionCode) {
//        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
//        materialProduceReportQueryEntity.setMaterialProductionCode(productionCode);
//        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.INSPECTION.getType());
//        return esReportRepository.queryList(materialProduceReportQueryEntity, Boolean.FALSE, Boolean.FALSE, Boolean.TRUE);

        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, productionCode);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.INSPECTION.getType());
        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> getAllAppearanceRecordByProductionCode(String productionCode) {
//        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
//        materialProduceReportQueryEntity.setMaterialProductionCode(productionCode);
//        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.APPEARANCE.getType());
//        return esReportRepository.queryList(materialProduceReportQueryEntity, Boolean.FALSE, Boolean.FALSE, Boolean.TRUE);
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, productionCode);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.APPEARANCE.getType());
        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<MaterialProduceReportEntity> getAllPressFitRecordByProductionCode(String productionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, productionCode);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.PRESS.getType());
        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.FALSE);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateWeldTcoLot(String reportId, String materialProductionCode, String tcoLot) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setReportId(reportId);
        updateWrapper.eq(MaterialProduceReportDO::getReportId, reportId);
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        updateWrapper.set(MaterialProduceReportDO::getTcoLot, tcoLot);
        return super.update(updateWrapper);
    }

    @Override
    public List<MaterialProduceReportEntity> listByMaterialPackageCode(String boxNumber) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setPackageCode(boxNumber);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.PACK.getType());
        return esReportRepository.queryList(materialProduceReportQueryEntity, Boolean.FALSE, Boolean.TRUE, Boolean.TRUE);
//
//        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
//        queryWrapper.eq(MaterialProduceReportDO::getPackageCode, boxNumber);
//        queryWrapper.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.PACK.getType());
//        queryWrapper.eq(MaterialProduceReportDO::getNewRecord, Boolean.TRUE);
//        queryWrapper.eq(MaterialProduceReportDO::getUnbindSign, Boolean.TRUE);
//        queryWrapper.orderByAsc(MaterialProduceReportDO::getCreateTime);
//        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateUnbindSign(String materialProductionCode, String reportType) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        updateWrapper.eq(MaterialProduceReportDO::getReportType, reportType);
        updateWrapper.set(MaterialProduceReportDO::getUnbindSign, Boolean.TRUE);
        return super.update(updateWrapper);
    }

    @Override
    public MaterialProduceReportEntity getFirstProductionByWorkProcedure(String workProcessCode) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setProcedureCode(workProcessCode);
        return esReportRepository.getOneBySort(materialProduceReportQueryEntity, "update_time", "asc");
    }

    @Override
    public List<MaterialProduceReportEntity> getAllRecordByProductionCodeListAndReportType(List<String> productionCodes, String reportType) {
        LambdaQueryWrapper<MaterialProduceReportDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.in(MaterialProduceReportDO::getMaterialProductionCode, productionCodes);
        queryWrapper.eq(MaterialProduceReportDO::getReportType, reportType);
        return materialProduceReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean updateCrackMaterial(String reportType, String materialProductionCode, String operationType, Integer result) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        updateWrapper.eq(MaterialProduceReportDO::getReportType, reportType);
        updateWrapper.eq(MaterialProduceReportDO::getOperationType, operationType);
        updateWrapper.set(MaterialProduceReportDO::getResult, result);
        return super.update(updateWrapper);
    }

    @Override
    public MaterialProduceReportEntity getLatestCCDRecord(String materialProductionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        query.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.CCD.getType());
        query.eq(MaterialProduceReportDO::getNewRecord, Boolean.TRUE);
        return materialProduceReportConverter.doToEntity(super.getOne(query));
    }

    @Override
    public boolean updateCCDPoint(MaterialProduceReportEntity entity) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getReportId, entity.getReportId());
        updateWrapper.set(MaterialProduceReportDO::getExtraInfo, entity.getExtraInfo());
        updateWrapper.set(MaterialProduceReportDO::getResult, entity.getResult());
        updateWrapper.set(MaterialProduceReportDO::getErrorCode, entity.getErrorCode());
        return super.update(updateWrapper);
    }

    @Override
    public boolean updateMaterialProductionCodeAuxiliary(String reportId, String materialProductionCodeAuxiliary) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getReportId, reportId);
        updateWrapper.set(MaterialProduceReportDO::getMaterialProductionCodeAuxiliary, materialProductionCodeAuxiliary);
        return super.update(updateWrapper);
    }

    @Override
    public List<MaterialProduceReportEntity> getDeletedResistanceRecordByProductionCode(String productionCode) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setMaterialProductionCode(productionCode);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.RESISTOR.getType());
        return esReportRepository.listDeleted(materialProduceReportQueryEntity, Boolean.FALSE, Boolean.TRUE, Boolean.TRUE);
    }

    @Override
    public List<ReportDateOutInfo> getMaterialProduceReportByCode(List<String> queryList) {
        return materialProduceReportMapper.getMaterialProduceReportByCode(queryList);
    }

    @Override
    public boolean updateRepaintSign(String reportId, String materialProductionCode) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getReportId, reportId);
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        updateWrapper.set(MaterialProduceReportDO::getRepaintSign, Boolean.TRUE);
        return super.update(updateWrapper);
    }

    @Override
    public void editReportLockStatus(MaterialProduceReportEntity materialProduceReportEntity) {
        super.update(new LambdaUpdateWrapper<MaterialProduceReportDO>()
                .set(MaterialProduceReportDO::getReportLock, materialProduceReportEntity.getReportLock())
                .eq(MaterialProduceReportDO::getReportType, materialProduceReportEntity.getReportType())
                .eq(MaterialProduceReportDO::getMaterialProductionCode, materialProduceReportEntity.getMaterialProductionCode()));
    }

    @Override
    public String setUpErrorCode(MaterialErrorInfoReq materialErrorInfoReq) {
        List<MaterialProduceReportDO> list = super.list(new LambdaQueryWrapper<MaterialProduceReportDO>()
                .eq(MaterialProduceReportDO::getMaterialProductionCode, materialErrorInfoReq.getMaterialProductionCode())
                .eq(MaterialProduceReportDO::getNewRecord, Boolean.TRUE)
                .eq(MaterialProduceReportDO::getResult, 0)
        );
        if (CollectionUtils.isEmpty(list)) {
            return "该序列号无NG工站";
        } else {
            for (MaterialProduceReportDO materialProduceReportDO : list) {
                super.update(new LambdaUpdateWrapper<MaterialProduceReportDO>().set(MaterialProduceReportDO::getErrorCode, materialErrorInfoReq.getErrorCode()).eq(MaterialProduceReportDO::getId, materialProduceReportDO.getId()).eq(MaterialProduceReportDO::getMaterialProductionCode, materialProduceReportDO.getMaterialProductionCode()));
            }
            return "维护成功";
        }
    }

    @Override
    public MaterialProduceReportEntity getWeldReportByMaterialProductionCode(String productionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.eq(MaterialProduceReportDO::getMaterialProductionCode, productionCode);
        query.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.SOLDERING.getType());
        query.eq(MaterialProduceReportDO::getNewRecord, Boolean.TRUE);
        return materialProduceReportConverter.doToEntity(super.getOne(query));
    }

    @Override
    public void addPackPicture(MaterialProduceReportAddReq req) {
        super.update(new LambdaUpdateWrapper<MaterialProduceReportDO>()
                .set(MaterialProduceReportDO::getExtraInfo, req.getExtraInfo())
                .eq(MaterialProduceReportDO::getReportType, req.getReportType())
                .eq(MaterialProduceReportDO::getMaterialProductionCode, req.getMaterialProductionCode()));
    }

    @Override
    public void updatePadCheckTime(String materialProductionCode) {
        Calendar calendar = Calendar.getInstance();
        // 生成一个 12 到 18 秒之间的随机数
        Random random = new Random();
        int randomMinutes = 13 + random.nextInt(5); // 生成 13到18秒
        // 添加随机分钟数
        calendar.add(Calendar.SECOND, randomMinutes);
        // 获取修改后的时间
        Date later = calendar.getTime();
        super.update(new LambdaUpdateWrapper<MaterialProduceReportDO>()
                .set(MaterialProduceReportDO::getOperationTime, later)
                .eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode)
                .eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.SOLDER_PAD.getType()));
    }

    @Override
    public void updateTimeByCode(MaterialProduceReportEntity entity1001) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.set(MaterialProduceReportDO::getOperationTime, entity1001.getOperationTime());
        updateWrapper.set(MaterialProduceReportDO::getEquipmentId, entity1001.getEquipmentId());
        updateWrapper.set(MaterialProduceReportDO::getEquipmentName, entity1001.getEquipmentName());
        if ("1001".equals(entity1001.getReportType())) {
            updateWrapper.set(MaterialProduceReportDO::getExtraInfo, entity1001.getExtraInfo());
        }
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, entity1001.getMaterialProductionCode());
        updateWrapper.eq(MaterialProduceReportDO::getReportType, entity1001.getReportType());
        super.update(updateWrapper);
    }

    @Override
    public boolean editProcedureResult(String materialProductionCode, String type, Integer result) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.set(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        updateWrapper.set(MaterialProduceReportDO::getReportType, type);
        updateWrapper.eq(MaterialProduceReportDO::getResult, result);
        return super.update(updateWrapper);
    }

    @Override
    public MaterialProduceReportEntity getCrackNewRecordByMaterialProductionCode(String materialProductionCode) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        query.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.CRACK.getType());
        query.eq(MaterialProduceReportDO::getNewRecord, Boolean.TRUE);
        return materialProduceReportConverter.doToEntity(super.getOne(query));
    }

    @Override
    public boolean editCrackReportInfoNG(String materialProductCode, Long id, String imageInfo) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductCode);
        updateWrapper.eq(MaterialProduceReportDO::getId, id);
        updateWrapper.set(MaterialProduceReportDO::getExtraInfo, imageInfo);
        updateWrapper.set(MaterialProduceReportDO::getResult, OkNgEnum.NG.getCode());
        return super.update(updateWrapper);
    }

    /**
     * 批量更新序列号报工记录为解绑状态
     *
     * @param materialProductCode
     * @param reportTypeList
     * @return
     */
    @Override
    public boolean updateUnbindSignBatch(String materialProductCode, List<String> reportTypeList) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductCode);
        updateWrapper.in(MaterialProduceReportDO::getReportType, reportTypeList);
        updateWrapper.set(MaterialProduceReportDO::getUnbindSign, Boolean.TRUE);
        return super.update(updateWrapper);
    }

    @Override
    public List<MaterialProduceReportDO> queryListByMaterialCodes(List<String> list) {
        LambdaQueryWrapper<MaterialProduceReportDO> query = Wrappers.lambdaQuery();
        query.in(MaterialProduceReportDO::getMaterialProductionCode, list);
        query.eq(MaterialProduceReportDO::getReportType, ReportTypeEnum.CCD.getType());
        query.eq(MaterialProduceReportDO::getNewRecord, Boolean.TRUE);
        return super.list(query);
    }

    @Override
    public void unLockReport(String materialProductionCode) {
        LambdaUpdateWrapper<MaterialProduceReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(MaterialProduceReportDO::getMaterialProductionCode, materialProductionCode);
        updateWrapper.set(MaterialProduceReportDO::getReportLock, 0);
        super.update(updateWrapper);
    }

    @Override
    public void updateTableBySql(String sql) {
        materialProduceReportMapper.updateTableBySql(sql);
    }

    @Override
    public int countBySql(String sql) {
        return materialProduceReportMapper.countBySql(sql);
    }
}