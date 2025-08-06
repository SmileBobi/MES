package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.GaugeResponseCode;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.repository.GaugeRepository;
import cn.com.pinai.center.repository.GaugeSpotCheckScanRepository;
import cn.com.pinai.center.repository.GaugeUpkeepRepository;
import cn.com.pinai.center.service.GaugeSpotCheckScanService;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.constant.UpkeepEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import com.mysql.cj.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author junhe
 * @since 2024-03-04 11:35:07
 */
@Service
@Slf4j
public class GaugeSpotCheckScanServiceImpl implements GaugeSpotCheckScanService {

    @Resource
    private GaugeSpotCheckScanRepository gaugeSpotCheckScanRepository;

    @Resource
    private GaugeRepository gaugeRepository;

    @Resource
    private GaugeUpkeepRepository gaugeUpkeepRepository;


    @Override
    public List<String> dayScan(GaugeSpotCheckScanEntity gaugeSpotCheckScanEntity) {
        //根据选择的工序及机种到治具管理中进行检索返回对应的治具编码(多条)
        List<GaugeEntity> gaugeEntities = gaugeRepository.getEntityByProAndMachine(gaugeSpotCheckScanEntity.getWorkProcedureCode(),gaugeSpotCheckScanEntity.getMachineTypeId());
        Assert.notEmpty(gaugeEntities, GaugeResponseCode.GAUGE_SPOT_NOT_EXISTED,gaugeSpotCheckScanEntity.getMachineTypeId()+","+gaugeSpotCheckScanEntity.getWorkProcedureCode());
        //根据查找到的治具编码到治具保养记录表里查询最新的治具保养记录
        GaugeUpkeepEntity gaugeUpkeepEntity = new GaugeUpkeepEntity();
        List<GaugeUpkeepEntity> gaugeUpkeepEntities = new ArrayList<GaugeUpkeepEntity>();
        List<GaugeUpkeepEntity> gaugeUpkeepWarningEntities = new ArrayList<GaugeUpkeepEntity>();
        List<String> warnGaugeCodes = new ArrayList<String>();
        List<String> gaugeCodes = new ArrayList<String>();
        for (GaugeEntity gaugeEntity: gaugeEntities) {
            GaugeUpkeepQueryEntity gaugeUpkeepQueryEntity = new GaugeUpkeepQueryEntity();
            gaugeUpkeepQueryEntity.setGaugeCode(gaugeEntity.getGaugeCode());
            gaugeUpkeepEntities = gaugeUpkeepRepository.list(gaugeUpkeepQueryEntity);
            if(!gaugeUpkeepEntities.isEmpty()) {
                //获取最新的治具保养记录
                gaugeUpkeepEntity = gaugeUpkeepEntities.get(0);
                //根据治具记录的创建时间与当前时间比较，超过两个月则加入提示保养集合
                Date startTime = gaugeUpkeepEntity.getStartTime();
                Date currentTime = new Date();
                LocalDate startDateLocal = startTime.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                LocalDate currentDateLocal = currentTime.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
                Period period = Period.between(startDateLocal, currentDateLocal);
                if (period.getMonths() > 2) {
                    gaugeUpkeepWarningEntities.add(gaugeUpkeepEntity);
                    warnGaugeCodes.add(gaugeUpkeepEntity.getGaugeCode());
                }
                gaugeCodes.add(gaugeEntity.getGaugeCode());
            }else{
                //没有保养记录的治具也一并返回
                gaugeCodes.add(gaugeEntity.getGaugeCode());
            }
        }
        //拼接治具编码
        String result = String.join(",", warnGaugeCodes);
        //提示：点检失败，治具超两月未使用，请先保养：(将需保养的治具编码提供出来)
        Assert.isTrue(warnGaugeCodes.isEmpty(), GaugeResponseCode.GAUGE_NOT_UPKEEP,result);
        return gaugeCodes;
    }

    @Override
    public List<String> monthScan(GaugeSpotCheckScanEntity gaugeSpotCheckScanEntity) {
        //获取所有治具
        GaugeQueryEntity gaugeQueryEntity = new GaugeQueryEntity();
        gaugeQueryEntity.setGaugeStatus(1);
        gaugeQueryEntity.setStatus(ReviewStatusEnum.SUCCEED.getStatus());
        List<GaugeEntity> gaugeEntities = gaugeRepository.list(gaugeQueryEntity);
        //根据查找到的治具编码到治具保养记录表里查询最新的治具保养记录
        List<String> gaugeCodes = new ArrayList<String>();
        for (GaugeEntity gaugeEntity: gaugeEntities) {
            gaugeCodes.add(gaugeEntity.getGaugeCode());
        }
        return gaugeCodes;
    }

    @Override
    public void endScan(GaugeSpotCheckEndScanEntity gaugeSpotCheckEndScanEntity) {
        log.info("停止扫描入参："+gaugeSpotCheckEndScanEntity.toString());
        int spotCheckType = gaugeSpotCheckEndScanEntity.getSpotCheckType();
        List<GaugeEntity> gaugeEntities = new ArrayList<GaugeEntity>();
        if(spotCheckType==1){
            gaugeEntities = gaugeRepository.getEntityByProAndMachine(gaugeSpotCheckEndScanEntity.getWorkProcedureCode(),gaugeSpotCheckEndScanEntity.getMachineTypeId());
            Assert.notEmpty(gaugeEntities, GaugeResponseCode.GAUGE_SPOT_NOT_EXISTED,gaugeSpotCheckEndScanEntity.getMachineTypeId()+","+gaugeSpotCheckEndScanEntity.getWorkProcedureCode());
        }else{
            GaugeQueryEntity gaugeQueryEntity = new GaugeQueryEntity();
            gaugeQueryEntity.setGaugeStatus(1);
            gaugeQueryEntity.setStatus(ReviewStatusEnum.SUCCEED.getStatus());
            gaugeEntities = gaugeRepository.list(gaugeQueryEntity);
        }
        //停止扫描后，将点检类别、机种、工序、异常治具及原因给到后台，后台生成对应的点检记录，有异常治具的治具状态还需修改为待维修
        //获取治具点检记录集合
        List<GaugeSpotCheckRecordsEntity> gaugeSpotCheckRecords = gaugeSpotCheckEndScanEntity.getGaugeSpotCheckRecords();
        //异常治具编码集合
        List<String> warningGaugeCodes = new ArrayList<String>();
        //遍历获取异常治具编码，异常治具生成的点检记录结果为NG，其余治具生成OK的点检记录
        for (GaugeSpotCheckRecordsEntity gaugeSpotCheckRecord: gaugeSpotCheckRecords) {
            warningGaugeCodes.add(gaugeSpotCheckRecord.getGaugeCode());

        }
        List<GaugeSpotCheckRecordsEntity> gaugeSpotCheckRecordsLast = new ArrayList<GaugeSpotCheckRecordsEntity>();
        //遍历点检治具
        for (GaugeEntity entity: gaugeEntities) {
            GaugeSpotCheckRecordsEntity gaugeSpotCheckRecord = new GaugeSpotCheckRecordsEntity();
            gaugeSpotCheckRecord.setGaugeCode(entity.getGaugeCode());
            gaugeSpotCheckRecord.setGaugeName(entity.getGaugeName());
            gaugeSpotCheckRecord.setSpotCheckType(gaugeSpotCheckEndScanEntity.getSpotCheckType());
            gaugeSpotCheckRecord.setMachineTypeId(entity.getMachineCode());
            gaugeSpotCheckRecord.setMachineTypeName(entity.getMachineName());
            gaugeSpotCheckRecord.setWorkProcedureCode(entity.getProcedureCode());
            gaugeSpotCheckRecord.setWorkProcedureName(entity.getProcedureName());
            //如果该治具在异常治具编码集合里，治具生成的点检记录结果为NG，治具状态还需修改为待维修
            if(warningGaugeCodes.contains(entity.getGaugeCode())){
                //有异常治具的治具状态还需修改为待维修
                gaugeRepository.updateGaugeStatus(gaugeSpotCheckRecord.getGaugeCode(), UpkeepEnum.TO_BE_REPAIRED.getStatus());
                gaugeSpotCheckRecord.setSpotCheckResult(OkNgEnum.NG.getCode());
                //遍历获取异常治具编码，异常治具生成的点检记录结果为NG，其余治具生成OK的点检记录
                for (GaugeSpotCheckRecordsEntity gaugeSpotCheck: gaugeSpotCheckRecords) {
                    if(entity.getGaugeCode().equals(gaugeSpotCheck.getGaugeCode())){
                        gaugeSpotCheckRecord.setReason(gaugeSpotCheck.getReason());
                    }
                }
            }else{
                gaugeSpotCheckRecord.setSpotCheckResult(OkNgEnum.OK.getCode());
            }
            gaugeSpotCheckRecord.setCreateTime(new Date());
            gaugeSpotCheckRecord.setCreateUser(TokenHelper.getUserId());
            gaugeSpotCheckRecordsLast.add(gaugeSpotCheckRecord);

        }
        gaugeSpotCheckScanRepository.batchAdd(gaugeSpotCheckRecordsLast);

    }

    @Override
    public List<GaugeSpotCheckRecordsEntity> getLastGaugeSpotCheckByGaugeCode(String gaugeCode){
        return  gaugeSpotCheckScanRepository.getLastGaugeSpotCheckByGaugeCode(gaugeCode);
    }

}