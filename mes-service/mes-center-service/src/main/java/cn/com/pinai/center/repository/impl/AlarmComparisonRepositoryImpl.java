package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.resp.AlarmRes;
import cn.com.pinai.center.bean.dataobject.AlarmComparisonDo;
import cn.com.pinai.center.bean.dataobject.AlarmDo;
import cn.com.pinai.center.bean.dataobject.MaintenancePersonnelDo;
import cn.com.pinai.center.bean.entity.AlarmComparisonEntity;
import cn.com.pinai.center.bean.entity.AlarmComparisonQueryEntity;
import cn.com.pinai.center.bean.entity.AlarmEntity;
import cn.com.pinai.center.bean.entity.AlarmQueryEntity;
import cn.com.pinai.center.converter.AlarmComparisonConverter;
import cn.com.pinai.center.converter.AlarmConverter;
import cn.com.pinai.center.mapper.AlarmComparisonMapper;
import cn.com.pinai.center.mapper.AlarmMapper;
import cn.com.pinai.center.repository.AlarmComparisonRepository;
import cn.com.pinai.center.repository.AlarmRepository;
import cn.com.pinai.core.bean.resp.PageResult;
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
public class AlarmComparisonRepositoryImpl extends ServiceImpl<AlarmComparisonMapper, AlarmComparisonDo> implements AlarmComparisonRepository {
    @Resource
    private AlarmComparisonMapper mapper;

    @Resource
    private AlarmComparisonConverter converter;

    @Override
    public void add(AlarmComparisonEntity entity) {
        super.save(converter.entityToDo(entity));
    }

    @Override
    public void edit(AlarmComparisonEntity entity) {
        super.updateById(converter.entityToDo(entity));
    }

    @Override
    public void del(String id){
        super.removeById(id);
    }

    @Override
    public PageResult<AlarmComparisonEntity> query(AlarmComparisonQueryEntity entity){
        LambdaQueryWrapper<AlarmComparisonDo> wrapper = MybatisQueryHelper.buildQueryWrapper(entity);
        wrapper.orderByDesc(AlarmComparisonDo::getUpdateTime);
        Page<AlarmComparisonDo> page = new Page<>(entity.getPageIndex(), entity.getPageSize());
        Page<AlarmComparisonDo> pageResult = mapper.selectPage(page, wrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public AlarmComparisonEntity queryById(String id){
        return converter.doToEntity(mapper.selectById(id));
    }

    @Override
    public String getDescByCodeAndDevice(String code,String deviceId){
        LambdaQueryWrapper<AlarmComparisonDo> queryWrapper = Wrappers.lambdaQuery(AlarmComparisonDo.class);
        queryWrapper.eq(AlarmComparisonDo::getCode,code);
        queryWrapper.eq(AlarmComparisonDo::getDeviceId,deviceId);
        AlarmComparisonDo alarmComparisonDo = super.getOne(queryWrapper);
        return alarmComparisonDo==null?"未知异常":alarmComparisonDo.getDescription();
    }

    @Override
    public boolean checkExist(String deviceId,String code){
        LambdaQueryWrapper<AlarmComparisonDo> queryWrapper = Wrappers.lambdaQuery(AlarmComparisonDo.class);
        queryWrapper.eq(AlarmComparisonDo::getCode,code);
        queryWrapper.eq(AlarmComparisonDo::getDeviceId,deviceId);
        return super.count(queryWrapper) > 0;
    }

    @Override
    public boolean checkExistExcept(String deviceId,String code,String id){
        LambdaQueryWrapper<AlarmComparisonDo> queryWrapper = Wrappers.lambdaQuery(AlarmComparisonDo.class);
        queryWrapper.eq(AlarmComparisonDo::getCode,code);
        queryWrapper.eq(AlarmComparisonDo::getDeviceId,deviceId);
        queryWrapper.ne(AlarmComparisonDo::getId,id);
        return super.count(queryWrapper) > 0;
    }
}
