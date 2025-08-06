package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.AndonAlarmReq;
import cn.com.pinai.center.bean.api.req.DownTimeReq;
import cn.com.pinai.center.bean.api.resp.AlarmOutput;
import cn.com.pinai.center.bean.entity.AlarmComparisonEntity;
import cn.com.pinai.center.bean.entity.AlarmEntity;
import cn.com.pinai.center.bean.entity.AlarmQueryEntity;
import cn.com.pinai.center.bean.entity.EquipmentEntity;
import cn.com.pinai.center.repository.AlarmRepository;
import cn.com.pinai.center.service.AlarmComparisonService;
import cn.com.pinai.center.service.AlarmService;
import cn.com.pinai.center.service.EquipmentServiceI;
import cn.com.pinai.core.bean.resp.Response;
import com.google.common.collect.Lists;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:44
 */
@Service
public class AlarmServiceImpl implements AlarmService {

    private final String ALARM_FLAG_DEVICE = "device";
    private final String ALARM_FLAG_ANDON = "andon";

    @Autowired
    private AlarmRepository alarmRepository;
    @Autowired
    private EquipmentServiceI equipmentServiceI;

    @Override
    public void add(AlarmEntity alarmEntity) {
        alarmEntity.setDescription(getErrorDescByCode(alarmEntity.getCode(),alarmEntity.getDeviceId()));
        alarmEntity.setAlarmTime(new Date(System.currentTimeMillis()));
        alarmRepository.add(alarmEntity);
    }

    @Override
    public void sendAlarm(AndonAlarmReq andonAlarmReq){
        String deviceId = andonAlarmReq.getDeviceId();
        List<String> codeList = andonAlarmReq.getCodeList();
        List<AlarmEntity> alarmEntityList = new ArrayList<>();
        for(String code :codeList){
            AlarmEntity alarmEntity = new AlarmEntity();
            alarmEntity.setCode(code);
            alarmEntity.setDeviceId(deviceId);
            alarmEntity.setOrigin(ALARM_FLAG_DEVICE);
            alarmEntityList.add(alarmEntity);
        }
        addInBatch(alarmEntityList);
    }

    @Override
    public void addInBatch(List<AlarmEntity> alarmEntityList){
        for(AlarmEntity alarmEntity :alarmEntityList){
            alarmEntity.setDescription(getErrorDescByCode(alarmEntity.getCode(),alarmEntity.getDeviceId()));
            alarmEntity.setAlarmTime(new Date(System.currentTimeMillis()));
        }
        alarmRepository.addInBatch(alarmEntityList);
    }

    @Override
    public Response query(AlarmQueryEntity alarmQueryEntity) {
        return Response.ok(alarmRepository.query(alarmQueryEntity));
    }

    @Override
    public Response queryFromDevice(AlarmQueryEntity alarmQueryEntity){
        alarmQueryEntity.setOrigin(ALARM_FLAG_DEVICE);
        return query(alarmQueryEntity);
    }

    @Override
    public Response queryFromAndon(AlarmQueryEntity alarmQueryEntity){
        alarmQueryEntity.setMachineType(ALARM_FLAG_ANDON);
        return query(alarmQueryEntity);
    }

    @Autowired
    private AlarmComparisonService alarmComparisonService;

    private String getErrorDescByCode(String code,String deviceId){
        return alarmComparisonService.getDescByCodeAndDevice(code,deviceId);
    }

    @Override
    public Response queryById(String id){
        return Response.ok(alarmRepository.queryById(id));
    }

    @Override
    public List<AlarmEntity> queryByAndonId(String andonId){
        return alarmRepository.queryByAndonId(andonId);
    }

    @Override
    public List<AlarmOutput> queryByAndonIdForExport(String andonId){
        return alarmRepository.queryByAndonIdForExport(andonId);
    }

    @Override
    public Integer downTimeQuery(DownTimeReq downTimeReq) {
        List<String> list = Lists.newArrayList();
        if(StringUtils.isNotBlank(downTimeReq.getMachineTypeId())){
            if(StringUtils.isNotBlank(downTimeReq.getEquipmentId())){
                list.add(downTimeReq.getEquipmentId());
            }else{
                //根据机种查询所有设备Id
                List<EquipmentEntity>  equipmentList = equipmentServiceI.listAvailableByMachineType(downTimeReq.getMachineTypeId());
                if(!CollectionUtils.isEmpty(equipmentList)){
                    list = equipmentList.stream().map(EquipmentEntity::getEquipmentId).collect(Collectors.toList());
                }
            }
        }
        downTimeReq.setEquipmentIds(list);
        return alarmRepository.downTimeQuery(downTimeReq);
    }
}
