package cn.com.pinai.center.ext.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.OtherReportTypeConstant;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.ext.AbstractReportExtPnt;
import cn.com.pinai.center.service.LaserPointDataService;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.core.exception.BaseException;
import cn.com.pinai.core.extension.Extension;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.google.common.base.Functions;
import lombok.extern.slf4j.Slf4j;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 3514焊接线激光焊接报告分机
 *
 * @author ljz
 * @date 2024/04/09
 */
@Slf4j
@Extension(bizId = OtherReportTypeConstant.LASER)
public class TfofLaserReportExtPnt extends AbstractReportExtPnt<TfofLaserReportEntity> {

    @Resource
    private LaserPointDataService pointDataService;

    @Override
    public ReportEntity report(TfofLaserReportEntity baseMaterialProduceReportEntity) {
        // 设置报工操作人和报工时间
        baseMaterialProduceReportEntity.setOperationUser(TokenHelper.getUserId());
        if (baseMaterialProduceReportEntity.getOperationTime() == null) {
            baseMaterialProduceReportEntity.setOperationTime(new Date());
        }
        // 获取数据
        ReportEntity reportEntity = this.initData(baseMaterialProduceReportEntity);
        // 报工校验
        super.check(baseMaterialProduceReportEntity, reportEntity);
        this.beforeReport(baseMaterialProduceReportEntity, reportEntity);
        // 判断点位数是否已达到总点位数
        boolean reportSuccess = isReportSuccess(baseMaterialProduceReportEntity, reportEntity);
        // 如已满足，生成激光焊接报工记录
        if (reportSuccess) {
            // 执行报工
            try {
                baseMaterialProduceReportEntity.setReportType(ReportTypeEnum.LASER.getType());
                baseMaterialProduceReportEntity.setResult(OkNgEnum.OK.getCode());
                this.report(baseMaterialProduceReportEntity, reportEntity);
            } catch (BaseException e) {
                log.error("报工失败，报工数据：{}", JSONUtil.toJsonStr(reportEntity));
                super.reportError(baseMaterialProduceReportEntity, reportEntity);
                throw e;
            }
            this.reportOk(baseMaterialProduceReportEntity, reportEntity);
        }
        baseMaterialProduceReportEntity.setReportType(OtherReportTypeConstant.LASER);
        return reportEntity;
    }

    @Override
    protected void otherCheck(TfofLaserReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        super.otherCheck(baseMaterialProduceReportEntity, reportEntity);
        // MES使用明细表记录以上信息，每次记录前需进行验证
        // 序列号对应点位信息在记录表中是否重复，重复提示：序列号对应点位1重复报工
        List<Integer> reportPoints = baseMaterialProduceReportEntity.getPointData().stream().map(LaserAutomationPointDataEntity::getSerialNum).collect(Collectors.toList());
        List<LaserPointDataEntity> serialNums = pointDataService.getPointsByCode(baseMaterialProduceReportEntity.getMaterialProductionCode(), reportPoints);
        if (CollectionUtil.isNotEmpty(serialNums)) {
            List<String> points = serialNums.stream().map(LaserPointDataEntity::getPointId).map(Functions.toStringFunction()).collect(Collectors.toList());
            Assert.isFalse(points.size() != 0, ReportResponseCode.LASER_POINT_IS_EXIST, String.join(",", points));
        }
    }

    @Override
    public void beforeReport(TfofLaserReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 保存激光焊接明细表信息
        List<LaserPointDataEntity> pointDataEntityList = new ArrayList<>();
        List<LaserAutomationPointDataEntity> pointData = baseMaterialProduceReportEntity.getPointData();
        // 该序列号第一次报工的参数
        LaserPointDataEntity firstReportEntity = pointDataService.getByMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        for (int i = 0; i < pointData.size(); i++) {
            LaserPointDataEntity pointDataEntity = new LaserPointDataEntity();
            pointDataEntity.setEquipmentId(baseMaterialProduceReportEntity.getEquipmentId());
            pointDataEntity.setGaugeCode(baseMaterialProduceReportEntity.getAbrasivesCode());
            pointDataEntity.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
            pointDataEntity.setPointId(pointData.get(i).getSerialNum());
            pointDataEntity.setTag(pointData.get(i).getTag());
            pointDataEntity.setReportCount(baseMaterialProduceReportEntity.getTotalPoint());
            pointDataEntity.setCreateUser(baseMaterialProduceReportEntity.getOperationUser());
            if (ObjectUtil.isNull(firstReportEntity) && i == 0) {
                pointDataEntity.setFirstReport(YesOrNotEnum.YES.getStatus());
            } else {
                pointDataEntity.setFirstReport(YesOrNotEnum.NOT.getStatus());
            }
            pointDataEntity.setCreateTime(new Date());
            pointDataEntity.setExtraInfo(JSON.toJSONString(baseMaterialProduceReportEntity.getOtherData()));
            pointDataEntityList.add(pointDataEntity);

            if (ObjectUtil.isNotNull(firstReportEntity)) {
                LaserAutomationOtherArrayDataEntity arrayDataEntity = JSON.parseObject(firstReportEntity.getExtraInfo(), LaserAutomationOtherArrayDataEntity.class);

                for (int j = 0; j < 2; j++) {
                    LaserAutomationOtherDataEntity originalEntity = arrayDataEntity.getDataA();
                    if (j == 1) {
                        originalEntity = arrayDataEntity.getDataB();
                    }
                    try {
                        // 解析原始 JSON 字符串
                        ObjectMapper mapper = new ObjectMapper();
                        JsonNode originalObject = mapper.readTree(JSON.toJSONString(originalEntity, SerializerFeature.WriteMapNullValue, SerializerFeature.WriteNullStringAsEmpty));
                        JsonNode firstUpdateObject = null;
                        if (j == 0) {
                            firstUpdateObject = mapper.readTree(JSON.toJSONString(baseMaterialProduceReportEntity.getOtherData().getDataA(), SerializerFeature.WriteMapNullValue, SerializerFeature.WriteNullStringAsEmpty));
                        } else {
                            firstUpdateObject = mapper.readTree(JSON.toJSONString(baseMaterialProduceReportEntity.getOtherData().getDataB(), SerializerFeature.WriteMapNullValue, SerializerFeature.WriteNullStringAsEmpty));
                        }
                        originalObject = updateEmptyParams(originalObject, firstUpdateObject);
                        LaserAutomationOtherDataEntity laserAutomationOtherDataEntity = JSON.parseObject(originalObject.toString(), LaserAutomationOtherDataEntity.class);
                        if (j == 0) {
                            arrayDataEntity.setDataA(laserAutomationOtherDataEntity);
                        } else {
                            arrayDataEntity.setDataB(laserAutomationOtherDataEntity);
                        }
                    } catch (IOException e) {
                        log.error("更新3514激光焊接参数失败：{}", JSON.toJSONString(firstReportEntity.getExtraInfo()));
                    }
                }
                firstReportEntity.setExtraInfo(JSON.toJSONString(arrayDataEntity));
                pointDataService.edit(firstReportEntity);
            }
        }
        if (CollectionUtil.isNotEmpty(pointDataEntityList)) {
            pointDataService.addBatch(pointDataEntityList);
        }
    }

    private JsonNode updateEmptyParams(JsonNode originalObject, JsonNode updateObject) {
        // 遍历第一次更新的对象，只更新原始对象中对应参数为 null 的部分
        originalObject.fields().forEachRemaining(entry -> {
            JsonNode value = originalObject.get(entry.getKey());
            if (value.asText().isEmpty() || "0".equals(value.asText()) || "0.0".equals(value.asText())) {
                JsonNode newValue = updateObject.get(entry.getKey());
                if (newValue != null && !newValue.isNull()) {
                    ((ObjectNode) originalObject).set(entry.getKey(), newValue);
                }
            }
        });
        return originalObject;
    }

    /**
     * 判断点位数是否已达到总点位数，如已满足，生成激光焊接报工记录
     *
     * @param baseMaterialProduceReportEntity
     * @param reportEntity
     * @return
     */
    private boolean isReportSuccess(TfofLaserReportEntity baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        return baseMaterialProduceReportEntity.getTotalPoint().equals(pointDataService.countByCode(baseMaterialProduceReportEntity.getMaterialProductionCode()));
    }

}
