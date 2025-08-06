package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.req.DownTimeReq;
import cn.com.pinai.center.bean.api.resp.AlarmOutput;
import cn.com.pinai.center.bean.api.resp.AlarmRes;
import cn.com.pinai.center.bean.dataobject.AlarmDo;
import cn.com.pinai.center.bean.dataobject.MaintenancePersonnelDo;
import cn.com.pinai.center.bean.entity.AlarmEntity;
import cn.com.pinai.center.bean.entity.AlarmQueryEntity;
import cn.com.pinai.center.constant.MaintenancePersonnelResCode;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.converter.AlarmConverter;
import cn.com.pinai.center.mapper.AlarmMapper;
import cn.com.pinai.center.repository.AlarmRepository;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:46
 */
@Repository

@Slf4j
public class AlarmRepositoryImpl extends ServiceImpl<AlarmMapper, AlarmDo> implements AlarmRepository {
    @Resource
    private AlarmMapper alarmMapper;

    @Resource
    private AlarmConverter alarmConverter;

    @Override
    public void add(AlarmEntity alarmEntity) {
        super.save(alarmConverter.entityToDo(alarmEntity));
    }
    @Override
    public void addInBatch(List<AlarmEntity> alarmEntityList){
        List<AlarmDo> alarmDoList = new ArrayList<>();
        for(AlarmEntity alarmEntity : alarmEntityList){
            alarmDoList.add(alarmConverter.entityToDo(alarmEntity));
        }
        super.saveBatch(alarmDoList);
    }

//    @Override
//    public PageResult<AlarmEntity> query(AlarmQueryEntity alarmQueryEntity) {
//        LambdaQueryWrapper<AlarmDo> wrapper = MybatisQueryHelper.buildQueryWrapper(alarmQueryEntity);
//        wrapper.orderByDesc(AlarmDo::getAlarmTime);
//        Page<AlarmDo> page = new Page<>(alarmQueryEntity.getPageIndex(), alarmQueryEntity.getPageSize());
//        Page<AlarmDo> pageResult = alarmMapper.selectPage(page, wrapper);
//        return alarmConverter.pageDoToPageEntity(pageResult);
//    }

    /**
     * 主动告警查询
     * @param alarmQueryEntity
     * @return
     */
    @Override
    public PageResult<AlarmRes> query(AlarmQueryEntity alarmQueryEntity) {
        Page<AlarmDo> page = new Page<>(alarmQueryEntity.getPageIndex(),alarmQueryEntity.getPageSize());
        if(isNotEmpty(alarmQueryEntity.getDeviceId())){
            alarmQueryEntity.setDeviceId("%"+alarmQueryEntity.getDeviceId()+"%");
        }
        if(isNotEmpty(alarmQueryEntity.getMachineType())){
            alarmQueryEntity.setMachineType("%"+alarmQueryEntity.getMachineType()+"%");
        }
        if(isNotEmpty(alarmQueryEntity.getCode())){
            alarmQueryEntity.setCode("%"+alarmQueryEntity.getCode()+"%");
        }
        if(isNotEmpty(alarmQueryEntity.getDescription())){
            alarmQueryEntity.setDescription("%"+alarmQueryEntity.getDescription()+"%");
        }
        if(alarmQueryEntity.getAlarmTimeInterval()!=null&&alarmQueryEntity.getAlarmTimeInterval().size()>0){
            alarmQueryEntity.setAlarmTimeStart(alarmQueryEntity.getAlarmTimeInterval().get(0));
            alarmQueryEntity.setAlarmTimeEnd(alarmQueryEntity.getAlarmTimeInterval().get(1));
        }
        IPage<AlarmRes> iPage = alarmMapper.query(page,alarmQueryEntity);
        PageResult pageResult = new PageResult(alarmQueryEntity.getPageIndex(),alarmQueryEntity.getPageSize(),iPage.getTotal(),iPage.getRecords());
        return pageResult;
    }


    @Override
    public AlarmRes queryById(String id){
        return alarmMapper.queryById(id);
//        return alarmConverter.doToEntity(alarmMapper.selectById(id));
    }

    private boolean isEmpty(String s){
        return (s==null||s==""||s.trim().length()==0);
    }

    private boolean isNotEmpty(String s){
        return !isEmpty(s);
    }

    @Override
    public List<AlarmEntity> queryByAndonId(String andonId){
        LambdaQueryWrapper<AlarmDo> queryWrapper = Wrappers.lambdaQuery(AlarmDo.class);
        queryWrapper.eq(AlarmDo::getAndonId,andonId);
        return alarmConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<AlarmOutput> queryByAndonIdForExport(String andonId){
        LambdaQueryWrapper<AlarmDo> queryWrapper = Wrappers.lambdaQuery(AlarmDo.class);
        queryWrapper.eq(AlarmDo::getAndonId,andonId);
        List<AlarmDo> alarmDoList = super.list(queryWrapper);
        List<AlarmOutput> alarmOutputList = new ArrayList<>();
        for(AlarmDo alarmDo :alarmDoList){
            AlarmOutput alarmOutput = new AlarmOutput(alarmDo.getId(),alarmDo.getCode(),alarmDo.getDescription());
            alarmOutputList.add(alarmOutput);
        }
        return alarmOutputList;
    }

    /**
     * 宕机数量统计接口
     * @param downTimeReq
     * @return
     */
    @Override
    public Integer downTimeQuery(DownTimeReq downTimeReq) {
        return alarmMapper.downTimeQuery(downTimeReq);
    }
}
