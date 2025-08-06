package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.MaterialDo;
import cn.com.pinai.center.bean.dataobject.ProcessRouteDO;
import cn.com.pinai.center.bean.dataobject.WorkProcedureDo;
import cn.com.pinai.center.bean.entity.ProcessRouteDetailsEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteQueryEntity;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.converter.ProcessRouteConverter;
import cn.com.pinai.center.enums.CheckTypeEnum;
import cn.com.pinai.center.mapper.ProcessRouteMapper;
import cn.com.pinai.center.repository.ProcessRouteRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author
 * @since 2022-01-04 10:46:23
 */
@Repository
public class ProcessRouteRepositoryImpl extends ServiceImpl<ProcessRouteMapper, ProcessRouteDO> implements
        ProcessRouteRepository {

    @Resource
    private ProcessRouteConverter processRouteConverter;

    @Resource
    private ProcessRouteMapper processRouteMapper;

    @Override
    public boolean add(ProcessRouteEntity processRouteEntity) {
        ProcessRouteDO processRouteDO = processRouteConverter.entityToDo
                (processRouteEntity);
        processRouteDO.setStatus(CheckStatusType.NO_CHECK);

        return super.save(processRouteDO);
    }

    @Override
    public boolean edit(ProcessRouteEntity processRouteEntity) {
        LambdaUpdateWrapper<ProcessRouteDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        updateWrapper.eq(ProcessRouteDO::getMaterialCode, processRouteEntity.getMaterialCode());
        updateWrapper.set(ProcessRouteDO::getName, processRouteEntity.getName());
        updateWrapper.set(ProcessRouteDO::getStepNum, processRouteEntity.getStepNum());
        return super.update(updateWrapper);
    }

    @Override
    public PageResult<ProcessRouteEntity> pageQuery(ProcessRouteQueryEntity processRouteQueryEntity,
                                                    PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ProcessRouteDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(processRouteQueryEntity);
        queryWrapper.orderByDesc(ProcessRouteDO::getCreateTime);
        Page<ProcessRouteDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return processRouteConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<ProcessRouteEntity> list(ProcessRouteQueryEntity processRouteQueryEntity) {
        LambdaQueryWrapper<ProcessRouteDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(processRouteQueryEntity);
        return processRouteConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public ProcessRouteEntity getById(Long id) {
        return processRouteConverter.doToEntity(processRouteMapper.selectById(id));
    }

    @Override
    public boolean updateProcessRoute(ProcessRouteEntity processRouteEntity) {
        ProcessRouteDO processRouteDO = processRouteConverter.entityToDo(processRouteEntity);
        processRouteDO.setUpdateUser(TokenHelper.getUsername());
        return super.updateById(processRouteDO);
    }

    @Override
    public boolean delProcessRoute(Long id) {
        return processRouteMapper.deleteById(id) >= 0;
    }

    @Override
    public ProcessRouteEntity getByMaterialCode(String materialCode) {
        LambdaQueryWrapper<ProcessRouteDO> queryWrapper = Wrappers.lambdaQuery(ProcessRouteDO.class);
        queryWrapper.eq(ProcessRouteDO::getMaterialCode, materialCode);
        return processRouteConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ProcessRouteEntity getProcessRouteByMaterialCode(String materialCode) {
        LambdaQueryWrapper<ProcessRouteDO> queryWrapper = Wrappers.lambdaQuery();
        queryWrapper.eq(ProcessRouteDO::getMaterialCode, materialCode);
        return processRouteConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public ProcessRouteDetailsEntity getDetailsByMaterialCode(String materialCode) {
        return processRouteMapper.getProcessRouteDetails(materialCode);
    }
}