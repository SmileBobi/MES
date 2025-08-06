package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MaintenancePersonnelDo;
import cn.com.pinai.center.bean.entity.MaintenancePersonnelEntity;
import cn.com.pinai.center.bean.entity.MaintenancePersonnelQueryEntity;
import cn.com.pinai.center.constant.MaintenancePersonnelResCode;
import cn.com.pinai.center.converter.MaintenancePersonnelConverter;
import cn.com.pinai.center.mapper.MaintenancePersonnelMapper;
import cn.com.pinai.center.repository.MaintenancePersonnelRepository;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2022/11/28 8:46
 */
@Repository

@Slf4j
public class MaintenancePersonnelRepositoryImpl extends ServiceImpl<MaintenancePersonnelMapper, MaintenancePersonnelDo> implements MaintenancePersonnelRepository {
    @Resource
    private MaintenancePersonnelMapper maintenancePersonnelMapper;

    @Resource
    private MaintenancePersonnelConverter converter;

    @Override
    public void add(MaintenancePersonnelEntity entity) {
        Assert.isTrue(null==queryByNo(entity.getPersonalNo()), MaintenancePersonnelResCode.ID_EXIST,entity.getPersonalNo());
        super.save(converter.entityToDo(entity));
    }

    @Override
    public void edit(MaintenancePersonnelEntity entity) {
        Assert.isTrue(null==queryByNoExceptSelf(entity.getPersonalNo(),entity.getId()), MaintenancePersonnelResCode.ID_EXIST,entity.getPersonalNo());
        super.updateById(converter.entityToDo(entity));
    }

    @Override
    public void del(String id){
        super.removeById(id);
    }

    @Override
    public PageResult<MaintenancePersonnelEntity> query(MaintenancePersonnelQueryEntity entity) {
        LambdaQueryWrapper<MaintenancePersonnelDo> wrapper = MybatisQueryHelper.buildQueryWrapper(entity);
        wrapper.orderByAsc(MaintenancePersonnelDo::getId);
        Page<MaintenancePersonnelDo> page = new Page<>(entity.getPageIndex(), entity.getPageSize());
        Page<MaintenancePersonnelDo> pageResult = maintenancePersonnelMapper.selectPage(page, wrapper);
        return converter.pageDoToPageEntity(pageResult);
    }

    @Override
    public MaintenancePersonnelEntity queryById(String id){
        return converter.doToEntity(maintenancePersonnelMapper.selectById(id));
    }

    @Override
    public MaintenancePersonnelEntity queryByPersonalNo(String personalNo){
        return queryByNo(personalNo);
    }

    private MaintenancePersonnelEntity queryByNo(String no){
        LambdaQueryWrapper<MaintenancePersonnelDo> queryWrapper = Wrappers.lambdaQuery(MaintenancePersonnelDo.class);
        queryWrapper.eq(MaintenancePersonnelDo::getPersonalNo,no);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    private MaintenancePersonnelEntity queryByNoAndType(String no,String type){
        LambdaQueryWrapper<MaintenancePersonnelDo> queryWrapper = Wrappers.lambdaQuery(MaintenancePersonnelDo.class);
        queryWrapper.eq(MaintenancePersonnelDo::getPersonalNo,no);
        queryWrapper.eq(MaintenancePersonnelDo::getPersonType,type);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    private MaintenancePersonnelEntity queryByNoExceptSelf(String no,String id){
        LambdaQueryWrapper<MaintenancePersonnelDo> queryWrapper = Wrappers.lambdaQuery(MaintenancePersonnelDo.class);
        queryWrapper.ne(MaintenancePersonnelDo::getId,id);
        queryWrapper.eq(MaintenancePersonnelDo::getPersonalNo,no);
        return converter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public boolean checkPersonExist(String personalNo){
        return (null!=queryByNo(personalNo));
    }

    @Override
    public boolean checkPersonExistWithType(String personalNo,String type){
        return (null!=queryByNoAndType(personalNo,type));
    }
}
