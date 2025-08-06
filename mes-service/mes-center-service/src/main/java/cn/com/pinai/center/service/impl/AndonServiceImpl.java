package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.AndonAlarmReq;
import cn.com.pinai.center.bean.api.req.AndonQueryReq;
import cn.com.pinai.center.bean.api.req.AndonSignReq;
import cn.com.pinai.center.bean.api.resp.AndonOutput;
import cn.com.pinai.center.bean.api.resp.AndonRes;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.AndonResCode;
import cn.com.pinai.center.constant.MaintenancePersonnelResCode;
import cn.com.pinai.center.repository.AlarmRepository;
import cn.com.pinai.center.repository.AndonRepository;
import cn.com.pinai.center.repository.ProductionLineRepositoty;
import cn.com.pinai.center.service.AlarmService;
import cn.com.pinai.center.service.AndonService;
import cn.com.pinai.center.service.EquipmentServiceI;
import cn.com.pinai.center.service.MaintenancePersonnelService;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.helper.IdGenerator;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:44
 */
@Service
public class AndonServiceImpl implements AndonService {

    @Autowired
    private EquipmentServiceI equipmentServiceI;

    @Autowired
    private ProductionLineRepositoty productionLineRepositoty;

    @Autowired
    private AlarmService alarmService;

    @Autowired
    private AndonRepository andonRepository;

    @Autowired
    private MaintenancePersonnelService maintenancePersonnelService;

    @Resource
    private IdGenerator idGenerator;

    public static final String STATUS_CREATE = "1";
    public static final String STATUS_CREATE_ZH = "告警";
    public static final String STATUS_SIGN_IN = "2";
    public static final String STATUS_SIGN_IN_ZH = "已签到";
    public static final String STATUS_FINISH = "3";
    public static final String STATUS_FINISH_ZH = "已处理";
    public static final String ALARM_FLAG_ANDON = "andon";

    public static final String PERSON_TYPE_CHECK = "repair";
    public static final String PERSON_TYPE_CONFIRM = "confirm";

    @Override
    public void add(AndonAlarmReq andonAlarmReq){
        AndonEntity andonEntityCreate = queryByDeviceIdAndStatus(andonAlarmReq.getDeviceId(),STATUS_CREATE);
        Assert.isTrue(null==andonEntityCreate, AndonResCode.IN_CURRENT_STATUS,andonAlarmReq.getDeviceId(),STATUS_CREATE_ZH);
        AndonEntity andonEntitySignIn = queryByDeviceIdAndStatus(andonAlarmReq.getDeviceId(),STATUS_SIGN_IN);
        Assert.isTrue(null==andonEntitySignIn, AndonResCode.IN_CURRENT_STATUS,andonAlarmReq.getDeviceId(),STATUS_SIGN_IN_ZH);
        String andonId = idGenerator.generateAndonCode();
        String deviceId = andonAlarmReq.getDeviceId();
        List<String> codeList = andonAlarmReq.getCodeList();
        List<AlarmEntity> alarmEntityList = new ArrayList<>();
        for(String code :codeList){
            AlarmEntity alarmEntity = new AlarmEntity();
            alarmEntity.setCode(code);
            alarmEntity.setAndonId(andonId);
            alarmEntity.setDeviceId(deviceId);
            alarmEntity.setOrigin(ALARM_FLAG_ANDON);
            alarmEntityList.add(alarmEntity);
        }
        if(alarmEntityList.size()>0){
            alarmService.addInBatch(alarmEntityList);
        }
        AndonEntity andonEntity = new AndonEntity();
        andonEntity.setAndonNo(andonId);
        andonEntity.setStatus(STATUS_CREATE);
        andonEntity.setDeviceId(deviceId);
        andonEntity.setAlarmTime(new Date(System.currentTimeMillis()));
        andonRepository.add(andonEntity);
    }

    @Override
    public void maintainSignIn(AndonSignReq andonSignReq){
        String deviceId = andonSignReq.getDeviceId();
        String personalNo = andonSignReq.getPersonalNo();
        AndonEntity andonEntity = queryByDeviceIdAndStatus(deviceId,STATUS_CREATE);
        Assert.isTrue(null!=andonEntity, AndonResCode.NOT_IN_STATUS,STATUS_CREATE_ZH);
//        Assert.isTrue(maintenancePersonnelService.checkPersonExist(personalNo), AndonResCode.PERSONAL_NOT_EXIST,personalNo);
        Assert.isTrue(maintenancePersonnelService.checkPersonExistWithType(personalNo,PERSON_TYPE_CHECK), AndonResCode.PERSONAL_NOT_EXIST,personalNo);
        andonEntity.setStatus(STATUS_SIGN_IN);
        andonEntity.setSignInPersonalNo(personalNo);
        andonEntity.setSignInTime(new Date(System.currentTimeMillis()));
        long duration = (long) Math.ceil((andonEntity.getSignInTime().getTime() - andonEntity.getAlarmTime().getTime())/1000);
        andonEntity.setSignInDuration(String.valueOf(duration));
        andonRepository.edit(andonEntity);
    }

    @Override
    public void maintainFinish(AndonSignReq andonSignReq){
        String deviceId = andonSignReq.getDeviceId();
        String personalNo = andonSignReq.getPersonalNo();
        AndonEntity andonEntity = queryByDeviceIdAndStatus(deviceId,STATUS_SIGN_IN);
        Assert.isTrue(null!=andonEntity, AndonResCode.NOT_IN_STATUS,STATUS_SIGN_IN_ZH);
//        Assert.isTrue(maintenancePersonnelService.checkPersonExist(personalNo), AndonResCode.PERSONAL_NOT_EXIST,personalNo);
        Assert.isTrue(maintenancePersonnelService.checkPersonExistWithType(personalNo,PERSON_TYPE_CONFIRM), AndonResCode.PERSONAL_NOT_EXIST,personalNo);
        andonEntity.setStatus(STATUS_FINISH);
        andonEntity.setRemovePersonalNo(personalNo);
        andonEntity.setRemoveTime(new Date(System.currentTimeMillis()));
        long duration = (long) Math.ceil((andonEntity.getRemoveTime().getTime() - andonEntity.getSignInTime().getTime())/1000);
        andonEntity.setDealDuration(String.valueOf(duration));
        andonRepository.edit(andonEntity);
    }

    private AndonEntity queryByDeviceIdAndStatus(String deviceId,String status){
        AndonEntity andonEntity = andonRepository.queryByDeviceIdAndStatus(deviceId,status);
        return andonEntity;
    }

    @Override
    public PageResult<AndonRes> query(AndonQueryEntity andonQueryEntity){
        return andonRepository.query(andonQueryEntity);
    }

    @Override
    public AndonRes queryById(String id){
        return andonRepository.queryById(id);
    }

    @Override
    public List<AndonRes> getCountOfAllToday(){
        return andonRepository.getCountOfAllToday();
    }

    @Override
    public List<AndonRes> getCountOfRemovedToday(){
        return andonRepository.getCountByStatusToday(STATUS_FINISH);
    }

    @Override
    public List<AndonRes> getCountOfUnRemovedToday(){
        List<AndonRes> signInList = andonRepository.getCountByStatusToday(STATUS_SIGN_IN);
        List<AndonRes> createList = andonRepository.getCountByStatusToday(STATUS_CREATE);
        signInList.addAll(createList);
        return signInList;
    }

    @Override
    public List<AndonOutput> queryForExport(AndonQueryReq andonQueryReq){
        return andonRepository.queryForExport(andonQueryReq);
    }

}
