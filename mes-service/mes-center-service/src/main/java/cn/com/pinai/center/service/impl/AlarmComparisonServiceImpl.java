package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.AlarmComparisonEntity;
import cn.com.pinai.center.bean.entity.AlarmComparisonQueryEntity;
import cn.com.pinai.center.bean.entity.AlarmEntity;
import cn.com.pinai.center.constant.AndonResCode;
import cn.com.pinai.center.repository.AlarmComparisonRepository;
import cn.com.pinai.center.service.AlarmComparisonService;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.TokenHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:44
 */
@Service
public class AlarmComparisonServiceImpl implements AlarmComparisonService {

    @Autowired
    private AlarmComparisonRepository repository;

    @Override
    public void add(AlarmComparisonEntity entity) {
        Assert.isTrue(!repository.checkExist(entity.getDeviceId(),entity.getCode()), AndonResCode.ALARM_EXIST,entity.getDeviceId(),entity.getCode());
        entity.setCreateUser(TokenHelper.getUsername());
        entity.setUpdateUser(TokenHelper.getUsername());
        repository.add(entity);
    }

    @Override
    public void edit(AlarmComparisonEntity entity) {
        Assert.isTrue(!repository.checkExistExcept(entity.getDeviceId(),entity.getCode(),entity.getId()), AndonResCode.ALARM_EXIST,entity.getDeviceId(),entity.getCode());
        entity.setUpdateUser(TokenHelper.getUsername());
        repository.edit(entity);
    }

    @Override
    public void del(String id){
        repository.del(id);
    }

    @Override
    public PageResult<AlarmComparisonEntity> query(AlarmComparisonQueryEntity entity){
        return repository.query(entity);
    }

    @Override
    public AlarmComparisonEntity queryById(String id){
        return repository.queryById(id);
    }

    @Override
    public String getDescByCodeAndDevice(String code,String deviceId){
        return repository.getDescByCodeAndDevice(code,deviceId);
    }
}
