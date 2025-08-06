package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.entity.CCDImageDataEntity;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.enums.ReportLockStateEnum;
import cn.com.pinai.center.ext.ReportExtPnt;
import cn.com.pinai.center.repository.EquipmentRepository;
import cn.com.pinai.center.repository.MaterialPointRepository;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.repository.ReportLockRepository;
import cn.com.pinai.center.service.CrackReportService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.extension.ExtensionExecutor;
import cn.com.pinai.core.extension.dto.BizScenario;
import cn.com.pinai.core.helper.Assert;
import com.alibaba.fastjson.JSON;
import io.minio.*;
import io.minio.errors.*;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author linpl
 * @since 2022-01-15 10:50:23
 */
@Service
public class CrackReportServiceImpl implements CrackReportService {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Resource
    private ReportLockRepository reportLockRepository;

    @Resource
    private MaterialPointRepository materialPointRepository;
    @Resource
    private EquipmentRepository equipmentRepository;

    @Resource
    private ExtensionExecutor extensionExecutor;

    @Resource(name = "minioClient24")
    private MinioClient minioClient24;

    @Override
    public Response checkReport(CheckReportDataEntity entity) {
        CrackDetectionReportEntity crackReportEntity = materialProduceReportConverter.ReportDataEnityToCrackDetectionReportEntity(entity);
        return extensionExecutor.execute(ReportExtPnt.class,
                BizScenario.valueOf(crackReportEntity.getReportType()),
                ext -> ext.checkReport(crackReportEntity));
    }

    @Override
    public Response crackReport(CrackReceiveDataEntity entity) {
        CrackReportEntity reportEntity = materialProduceReportConverter.crackDataEnityToReportEntity(entity);
        reportEntity.setExtraInfo(JSON.toJSONString(entity.getImgList()));
        reportEntity.setReportType(ReportTypeEnum.CRACK.getType());
        extensionExecutor.execute(ReportExtPnt.class, BizScenario.valueOf(reportEntity.getReportType()), ext -> ext.report(reportEntity));
        return Response.OK_VOID;
    }

    @Override
    public Response crackNewReport(CrackDetectionReceiveDataEntity entity) {
        CrackDetectionReportEntity reportEntity = materialProduceReportConverter.crackDetectionDataEnityToReportEntity(entity);
        reportEntity.setExtraInfo(JSON.toJSONString(entity.getImgList()));
        reportEntity.setReportType(ReportTypeEnum.CRACK.getType());
        extensionExecutor.execute(ReportExtPnt.class, BizScenario.valueOf(reportEntity.getReportType()), ext -> ext.report(reportEntity));
        return Response.OK_VOID;
    }

    @Override
    public Response replaceImg(CrackDetectionReceiveDataEntity entity) {
        EquipmentEntity equipmentEntity = equipmentRepository.getEntityByEquipmentId(entity.getEquipment());
        Assert.notNull(equipmentEntity, ReportResponseCode.EQUIPMENT_NOT_EXISTS);
        // 查询该序列号有没有点位信息
        MaterialPointEntity materialPoint = materialPointRepository.getOneByConditions(entity.getSequence(), entity.getPoint(), entity.getOperationType().toString());
        Assert.notNull(materialPoint, ReportResponseCode.MATERIAL_POINT_NOT_EXIST, entity.getPoint());
        // 替换结果和图片信息
        materialPoint.setResult(entity.getResult());
        materialPoint.setExtraInfo(JSON.toJSONString(entity.getImgList()));
        materialPointRepository.edit(materialPoint);
        // 检查所有点位是否都是ok，都是ok则改主表记录的结果为ok，反之则ng
        int okCount = materialPointRepository.listOk(entity.getSequence(), entity.getOperationType().toString()).size();
        Integer result = OkNgEnum.NG.getCode();
        if (okCount == materialPoint.getReportCount()) {
            result = OkNgEnum.OK.getCode();
        }
        // 更新总记录的结果
        materialProduceReportRepository.updateCrackMaterial(ReportTypeEnum.CRACK.getType(), entity.getSequence(), entity.getOperationType().toString(), result);
        return Response.OK_VOID;
    }

    @Override
    public Response crackBatchOperation(List<String> materialProductionCodes, Integer state) {
        List<String> synchronizedMaterialProductionCodes = Collections.synchronizedList(materialProductionCodes);
        synchronizedMaterialProductionCodes.parallelStream().forEach(materialProductionCode ->{
            MaterialProduceReportEntity materialProduceReportEntity = new MaterialProduceReportEntity();
            materialProduceReportEntity.setReportType(ReportTypeEnum.CRACK.getType());
            materialProduceReportEntity.setMaterialProductionCode(materialProductionCode);
            materialProduceReportEntity.setReportLock(state);
            materialProduceReportRepository.editReportLockStatus(materialProduceReportEntity);
        });
        return Response.OK_VOID;
    }

    @Override
    public Response crackBatchSave(List<String> materialProductionCodes) {
        List<String> synchronizedMaterialProductionCodes = Collections.synchronizedList(materialProductionCodes);
        List<ReportLockEntity> reportLockEntities = new ArrayList<>();
        synchronizedMaterialProductionCodes.parallelStream().forEach(materialProductionCode ->{
            ReportLockEntity reportLockEntity = new ReportLockEntity();
            reportLockEntity.setMaterialProductionCode(materialProductionCode);
            reportLockEntities.add(reportLockEntity);
        });
        reportLockRepository.batchSaveReportLock(reportLockEntities);
        return Response.OK_VOID;
    }

    @Override
    public Response crackBatchDel(List<String> materialProductionCodes) {
        reportLockRepository.batchDelReportLock(materialProductionCodes);
        return Response.OK_VOID;
    }

    @Override
    @Transactional
    public Response crackBatchUpdateResult(List<String> materialProductionCodes, Integer result) {
        List<MaterialPointEntity> updateMaterialPointEntities = Lists.newArrayList();
        for (String materialProductionCode:materialProductionCodes
             ) {
            //修改序列号的图片物理路径由OK文件夹修改到NG文件夹
            //获取文件地址
            MaterialProduceReportEntity crackEntity = materialProduceReportRepository.getCrackNewRecordByMaterialProductionCode(materialProductionCode);
            List<MaterialPointEntity> materialPointEntities = materialPointRepository.listByMaterialProductionCodeAndOperationType(materialProductionCode, crackEntity.getOperationType());

            for (MaterialPointEntity materialPointEntity:
                    materialPointEntities) {
                if (StringUtils.isNotBlank(materialPointEntity.getExtraInfo())) {
                    List<CCDImageDataEntity> imageDataEntities = JSON.parseArray(materialPointEntity.getExtraInfo(), CCDImageDataEntity.class);
                    CCDImageDataEntity imageData = imageDataEntities.get(0);
                    if (imageData.getFileAddress().contains("OK")) {
                        String oldObjectName = imageData.getFileAddress().replace("file/","");
                        String newObjectName = oldObjectName.replace("OK","NG");
                        String bucketName = "file";
                        try {
                            //拷贝文件到新目录
                            //判断新的桶是否存在，如果不存在则创建
                            boolean isExist = minioClient24.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
                            if (!isExist) {
                                minioClient24.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
                            }
                            minioClient24.copyObject(CopyObjectArgs.builder()
                                    .source(CopySource.builder().bucket(bucketName).object(oldObjectName).build())
                                    .bucket(bucketName)
                                    .object(newObjectName).build());

                            //删除旧目录文件
                            RemoveObjectArgs removeObjectArgs  = RemoveObjectArgs.builder()
                                    .bucket(bucketName).object(oldObjectName).build();
                            minioClient24.removeObject(removeObjectArgs);
                            //更新明细表报工结果，图片路径
                            MaterialPointEntity materialPoint = new MaterialPointEntity();
                            materialPoint.setId(materialPointEntity.getId());
                            materialPoint.setResult(OkNgEnum.NG.getCode());
                            materialPoint.setExtraInfo(materialPointEntity.getExtraInfo().replace("OK","NG").replace(":1,",":0,"));
//                            materialPointRepository.edit(materialPoint);
                            updateMaterialPointEntities.add(materialPoint);
                        } catch (ErrorResponseException | InsufficientDataException | InternalException |
                                InvalidKeyException
                                | InvalidResponseException | IOException | NoSuchAlgorithmException |
                                ServerException | XmlParserException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }

            //更新报工主表报工结果，图片路径
            materialProduceReportRepository.editCrackReportInfoNG(crackEntity.getMaterialProductionCode(),crackEntity.getId(),crackEntity.getExtraInfo().replace("OK","NG").replace(":1,",":0,"));
        }
        materialPointRepository.batchUpdate(updateMaterialPointEntities);
        return Response.OK_VOID;
    }
}