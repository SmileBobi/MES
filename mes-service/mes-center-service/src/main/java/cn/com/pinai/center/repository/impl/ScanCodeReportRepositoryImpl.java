package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ScanCodeReportDO;
import cn.com.pinai.center.bean.entity.ScanCodeReportEntity;
import cn.com.pinai.center.bean.entity.ScanCodeReportPackageCodeEntity;
import cn.com.pinai.center.bean.entity.ScanCodeReportQueryEntity;
import cn.com.pinai.center.bean.entity.ScanPackageRecordsEntity;
import cn.com.pinai.center.converter.ScanCodeReportConverter;
import cn.com.pinai.center.mapper.ScanCodeReportMapper;
import cn.com.pinai.center.repository.ScanCodeReportRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 扫码报工表 数据操作层
 * </p>
 */
@Repository
@Slf4j
public class ScanCodeReportRepositoryImpl extends ServiceImpl<ScanCodeReportMapper, ScanCodeReportDO> implements
        ScanCodeReportRepository {

    @Resource
    private ScanCodeReportConverter scanCodeReportConverter;

    @Override
    public boolean add(ScanCodeReportEntity scanCodeReportEntity) {
        ScanCodeReportDO scanCodeReportDO = scanCodeReportConverter.entityToDo(scanCodeReportEntity);
        return super.save(scanCodeReportDO);
    }

    @Override
    public boolean edit(ScanCodeReportEntity scanCodeReportEntity) {
        LambdaUpdateWrapper<ScanCodeReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ScanCodeReportDO::getId, scanCodeReportEntity.getId());
        updateWrapper.set(ScanCodeReportDO::getMaterialCode, scanCodeReportEntity.getMaterialCode());
        updateWrapper.set(ScanCodeReportDO::getMaterialName, scanCodeReportEntity.getMaterialName());
        updateWrapper.set(ScanCodeReportDO::getMaterialProductionCode, scanCodeReportEntity.getMaterialProductionCode());
        return super.update(updateWrapper);
    }

    @Override
    public PageResult<ScanCodeReportEntity> pageQuery(ScanCodeReportQueryEntity scanCodeReportQueryEntity,
                                                      PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ScanCodeReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(scanCodeReportQueryEntity);
        queryWrapper.orderByDesc(ScanCodeReportDO::getOperationTime);
        Page<ScanCodeReportDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return scanCodeReportConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<ScanCodeReportEntity> queryList(ScanCodeReportQueryEntity scanCodeReportQueryEntity,
                                                PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ScanCodeReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(scanCodeReportQueryEntity);
        queryWrapper.orderByDesc(ScanCodeReportDO::getOperationTime);
        queryWrapper.last(" limit 500000 ");
        return scanCodeReportConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public boolean delete(Integer id) {
        LambdaQueryWrapper<ScanCodeReportDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ScanCodeReportDO::getId, id);
        return super.remove(wrapper);
    }

    @Override
    public boolean checkRepeatReport(ScanCodeReportEntity scanCodeReportEntity) {
        LambdaQueryWrapper<ScanCodeReportDO> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(ScanCodeReportDO::getMaterialProductionCode, scanCodeReportEntity.getMaterialProductionCode());
        wrapper.eq(ScanCodeReportDO::getUnbindSign, 0);
        return super.list(wrapper).size() > 0;
    }

    @Override
    public Long count(ScanCodeReportPackageCodeEntity scanCodeReportPackageCodeEntity) {
        LambdaQueryWrapper<ScanCodeReportDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(scanCodeReportPackageCodeEntity);
        return super.count(queryWrapper);
    }

    @Override
    public boolean forwardPackage(ScanPackageRecordsEntity recordsByPackageCode) {
        LambdaUpdateWrapper<ScanCodeReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ScanCodeReportDO::getPackageCode, recordsByPackageCode.getPackageCode());
        updateWrapper.set(ScanCodeReportDO::getPackageCapacity, recordsByPackageCode.getAccomplishQuantity());
        return super.update(updateWrapper);
    }

    @Override
    public boolean unbind(String packageCode) {
        LambdaUpdateWrapper<ScanCodeReportDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ScanCodeReportDO::getPackageCode, packageCode);
        updateWrapper.set(ScanCodeReportDO::getUnbindSign, 1);
        return super.update(updateWrapper);
    }
}