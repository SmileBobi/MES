package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.ScanPackageRecordsDO;
import cn.com.pinai.center.bean.entity.ScanPackageRecordsEntity;
import cn.com.pinai.center.bean.entity.ScanPackageRecordsQueryEntity;
import cn.com.pinai.center.converter.ScanPackageRecordsConverter;
import cn.com.pinai.center.mapper.ScanPackageRecordsMapper;
import cn.com.pinai.center.repository.ScanPackageRecordsRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-21 10:03:33
 */
@Repository
public class ScanPackageRecordsRepositoryImpl extends ServiceImpl<ScanPackageRecordsMapper, ScanPackageRecordsDO> implements
        ScanPackageRecordsRepository {

    @Resource
    private ScanPackageRecordsConverter packageRecordsConverter;

    @Override
    public boolean add(ScanPackageRecordsEntity packageRecordsEntity) {
        ScanPackageRecordsDO packageRecordsDO = packageRecordsConverter.entityToDo(packageRecordsEntity);
        return super.save(packageRecordsDO);
    }

    @Override
    public boolean edit(ScanPackageRecordsEntity packageRecordsEntity) {
        LambdaUpdateWrapper<ScanPackageRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ScanPackageRecordsDO::getPackageCode, packageRecordsEntity.getPackageCode());
        updateWrapper.set(ScanPackageRecordsDO::getPackageCapacity, packageRecordsEntity.getAccomplishQuantity());
        updateWrapper.set(ScanPackageRecordsDO::getUpdateTime, new Date());
        return super.update(new ScanPackageRecordsDO(), updateWrapper);
    }

    @Override
    public PageResult<ScanPackageRecordsEntity> pageQuery(ScanPackageRecordsQueryEntity packageRecordsQueryEntity,
                                                          PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<ScanPackageRecordsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(packageRecordsQueryEntity);
        Page<ScanPackageRecordsDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return packageRecordsConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public ScanPackageRecordsEntity getPackageCodeByEntity(String packageCode) {
        LambdaQueryWrapper<ScanPackageRecordsDO> queryWrapper = Wrappers.lambdaQuery(new ScanPackageRecordsDO());
        queryWrapper.eq(ScanPackageRecordsDO::getPackageCode, packageCode);
        ScanPackageRecordsEntity packageRecordsEntity = packageRecordsConverter.doToEntity(super.getOne(queryWrapper));
        return packageRecordsEntity;
    }

    @Override
    public boolean increFinishNum(String packageCode, int finishNum) {
        LambdaUpdateWrapper<ScanPackageRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ScanPackageRecordsDO::getPackageCode, packageCode);
        updateWrapper.set(ScanPackageRecordsDO::getUpdateTime, new Date());
        updateWrapper.setSql("accomplish_quantity = accomplish_quantity + " + finishNum);
        return super.update(updateWrapper);
    }

    @Override
    public boolean reduceFinishNum(String packageCode, int finishNum) {
        LambdaUpdateWrapper<ScanPackageRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(ScanPackageRecordsDO::getPackageCode, packageCode);
        updateWrapper.set(ScanPackageRecordsDO::getUpdateTime, new Date());
        updateWrapper.setSql("accomplish_quantity = accomplish_quantity -" + finishNum);
        return super.update(updateWrapper);
    }

    @Override
    public ScanPackageRecordsEntity getRecordsByPackageCode(String packageCode) {
        LambdaQueryWrapper<ScanPackageRecordsDO> queryWrapper = Wrappers.lambdaQuery(new ScanPackageRecordsDO());
        queryWrapper.eq(ScanPackageRecordsDO::getPackageCode, packageCode);
        return packageRecordsConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<ScanPackageRecordsEntity> getUndonePackageCodeByMaterialCode(String materialCode) {
        LambdaQueryWrapper<ScanPackageRecordsDO> queryWrapper = Wrappers.lambdaQuery(new ScanPackageRecordsDO());
        queryWrapper.eq(ScanPackageRecordsDO::getMaterialCode, materialCode);
        queryWrapper.apply("accomplish_quantity < package_capacity");
        return packageRecordsConverter.dosToEntities(super.list(queryWrapper));
    }

}
