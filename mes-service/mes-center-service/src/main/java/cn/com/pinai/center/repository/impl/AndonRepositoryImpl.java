package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.req.AndonQueryReq;
import cn.com.pinai.center.bean.api.resp.AlarmRes;
import cn.com.pinai.center.bean.api.resp.AndonOutput;
import cn.com.pinai.center.bean.api.resp.AndonRes;
import cn.com.pinai.center.bean.dataobject.AlarmDo;
import cn.com.pinai.center.bean.dataobject.AndonDo;
import cn.com.pinai.center.bean.dataobject.MaintenancePersonnelDo;
import cn.com.pinai.center.bean.entity.AndonEntity;
import cn.com.pinai.center.bean.entity.AndonQueryEntity;
import cn.com.pinai.center.converter.AndonConverter;
import cn.com.pinai.center.mapper.AndonMapper;
import cn.com.pinai.center.repository.AndonRepository;
import cn.com.pinai.center.service.AlarmService;
import cn.com.pinai.center.service.AndonService;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.checkerframework.checker.units.qual.A;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:46
 */
@Repository

@Slf4j
public class AndonRepositoryImpl extends ServiceImpl<AndonMapper, AndonDo> implements AndonRepository {

    @Resource
    private AndonConverter andonConverter;

    @Resource
    private AndonMapper andonMapper;

    @Override
    public void add(AndonEntity andonEntity) {
        super.save(andonConverter.entityToDo(andonEntity));
    }

    @Override
    public void edit(AndonEntity andonEntity){
        super.updateById(andonConverter.entityToDo(andonEntity));
    }

    @Override
    public AndonEntity queryByDeviceIdAndStatus(String deviceId, String status) {
        LambdaQueryWrapper<AndonDo> queryWrapper = Wrappers.lambdaQuery(AndonDo.class);
        queryWrapper.eq(AndonDo::getDeviceId,deviceId);
        queryWrapper.eq(AndonDo::getStatus,status);
        return andonConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Autowired
    private AlarmService alarmService;

    @Override
    public PageResult<AndonRes> query(AndonQueryEntity andonQueryEntity){
        Page<AlarmDo> page = new Page<>(andonQueryEntity.getPageIndex(),andonQueryEntity.getPageSize());
        if(isNotEmpty(andonQueryEntity.getSignInPersonalNo())){
            andonQueryEntity.setSignInPersonalNo("%"+andonQueryEntity.getSignInPersonalNo()+"%");
        }
        if(isNotEmpty(andonQueryEntity.getRemovePersonalNo())){
            andonQueryEntity.setRemovePersonalNo("%"+andonQueryEntity.getRemovePersonalNo()+"%");
        }
        if(isNotEmpty(andonQueryEntity.getSignInDurationFrom())){
            andonQueryEntity.setSignInDurationFrom(String.valueOf((Long.parseLong(andonQueryEntity.getSignInDurationFrom()))*60));
        }
        if(isNotEmpty(andonQueryEntity.getSignInDurationTo())){
            andonQueryEntity.setSignInDurationTo(String.valueOf((Long.parseLong(andonQueryEntity.getSignInDurationTo()))*60));
        }
        if(isNotEmpty(andonQueryEntity.getDealDurationFrom())){
            andonQueryEntity.setDealDurationFrom(String.valueOf((Long.parseLong(andonQueryEntity.getDealDurationFrom()))*60));
        }
        if(isNotEmpty(andonQueryEntity.getDealDurationTo())){
            andonQueryEntity.setDealDurationTo(String.valueOf((Long.parseLong(andonQueryEntity.getDealDurationTo()))*60));
        }
        if(andonQueryEntity.getAlarmTimeInterval()!=null&&andonQueryEntity.getAlarmTimeInterval().size()>0){
            andonQueryEntity.setAlarmStartTime(andonQueryEntity.getAlarmTimeInterval().get(0));
            andonQueryEntity.setAlarmEndTime(andonQueryEntity.getAlarmTimeInterval().get(1));
        }
        IPage<AndonRes> iPage = andonMapper.query(page,andonQueryEntity);
        List<AndonRes> andonResList = iPage.getRecords();
        for(AndonRes andonRes : andonResList){
            andonRes.getAndonNo();
            andonRes.setAlarmResList( alarmService.queryByAndonId(andonRes.getAndonNo()));
        }
        iPage.setRecords(andonResList);
        PageResult pageResult = new PageResult(andonQueryEntity.getPageIndex(),andonQueryEntity.getPageSize(),iPage.getTotal(),iPage.getRecords());
        return pageResult;
    }

    @Override
    public AndonRes queryById(String id){
        AndonRes andonRes = andonMapper.queryById(id);
        andonRes.setAlarmResList(alarmService.queryByAndonId(andonRes.getAndonNo()));
        return andonRes;
    }

    private boolean isEmpty(String s){
        return (s==null||s==""||s.trim().length()==0);
    }

    private boolean isNotEmpty(String s){
        return !isEmpty(s);
    }

//    @Override
//    public int getCountOfAllToday(){
//        LambdaQueryWrapper<AndonDo> queryWrapper = Wrappers.lambdaQuery(AndonDo.class);
//        queryWrapper.gt(AndonDo::getAlarmTime,getStartTimeCurrentDay());
//        queryWrapper.lt(AndonDo::getAlarmTime,getEndTimeCurrentDay());
//        return (int)super.count(queryWrapper);
//    }

    @Override
    public List<AndonRes> getCountOfAllToday(){
        return andonMapper.queryByTimeAndStatus(getStartTimeCurrentDay(),getEndTimeCurrentDay(),null);
    }

//    @Override
//    public int getCountByStatusToday(String status){
//        LambdaQueryWrapper<AndonDo> queryWrapper = Wrappers.lambdaQuery(AndonDo.class);
//        queryWrapper.gt(AndonDo::getAlarmTime,getStartTimeCurrentDay());
//        queryWrapper.lt(AndonDo::getAlarmTime,getEndTimeCurrentDay());
//        queryWrapper.eq(AndonDo::getStatus, status);
//        return (int)super.count(queryWrapper);
//    }

    @Override
    public List<AndonRes> getCountByStatusToday(String status){
//        LambdaQueryWrapper<AndonDo> queryWrapper = Wrappers.lambdaQuery(AndonDo.class);
//        queryWrapper.gt(AndonDo::getAlarmTime,getStartTimeCurrentDay());
//        queryWrapper.lt(AndonDo::getAlarmTime,getEndTimeCurrentDay());
//        queryWrapper.eq(AndonDo::getStatus, status);
//        return (int)super.count(queryWrapper);
        return andonMapper.queryByTimeAndStatus(getStartTimeCurrentDay(),getEndTimeCurrentDay(),status);
    }

    private String getStartTimeCurrentDay(){
        Calendar todayInstance = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return simpleDateFormat.format(todayInstance.getTime()) + " 08:00:00";
    }

    private String getEndTimeCurrentDay(){
        Calendar todayInstance = Calendar.getInstance();
        todayInstance.add(Calendar.DATE,1);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return simpleDateFormat.format(todayInstance.getTime()) + " 08:00:00";
    }

    @Override
    public List<AndonOutput> queryForExport(AndonQueryReq andonQueryReq){
        if(isNotEmpty(andonQueryReq.getSignInPersonalNo())){
            andonQueryReq.setSignInPersonalNo("%"+andonQueryReq.getSignInPersonalNo()+"%");
        }
        if(isNotEmpty(andonQueryReq.getRemovePersonalNo())){
            andonQueryReq.setRemovePersonalNo("%"+andonQueryReq.getRemovePersonalNo()+"%");
        }
        if(isNotEmpty(andonQueryReq.getSignInDurationFrom())){
            andonQueryReq.setSignInDurationFrom(String.valueOf((Long.parseLong(andonQueryReq.getSignInDurationFrom()))*60));
        }
        if(isNotEmpty(andonQueryReq.getSignInDurationTo())){
            andonQueryReq.setSignInDurationTo(String.valueOf((Long.parseLong(andonQueryReq.getSignInDurationTo()))*60));
        }
        if(isNotEmpty(andonQueryReq.getDealDurationFrom())){
            andonQueryReq.setDealDurationFrom(String.valueOf((Long.parseLong(andonQueryReq.getDealDurationFrom()))*60));
        }
        if(isNotEmpty(andonQueryReq.getDealDurationTo())){
            andonQueryReq.setDealDurationTo(String.valueOf((Long.parseLong(andonQueryReq.getDealDurationTo()))*60));
        }
        if(andonQueryReq.getAlarmTimeInterval()!=null&&andonQueryReq.getAlarmTimeInterval().size()>0){
            andonQueryReq.setAlarmStartTime(andonQueryReq.getAlarmTimeInterval().get(0));
            andonQueryReq.setAlarmEndTime(andonQueryReq.getAlarmTimeInterval().get(1));
        }
        List<AndonOutput> andonOutputList = andonMapper.queryAll(andonQueryReq);
        for(AndonOutput andonOutput : andonOutputList){
            andonOutput.getAndonNo();
            andonOutput.setAlarmResList(alarmService.queryByAndonIdForExport(andonOutput.getAndonNo()));
        }
        return andonOutputList;
    }

}
