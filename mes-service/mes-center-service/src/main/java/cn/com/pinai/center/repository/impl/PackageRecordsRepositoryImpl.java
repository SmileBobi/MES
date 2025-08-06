package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.PackageRecordsDO;
import cn.com.pinai.center.bean.entity.BoxNumberManagementEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsQueryEntity;
import cn.com.pinai.center.converter.PackageRecordsConverter;
import cn.com.pinai.center.mapper.PackageRecordsMapper;
import cn.com.pinai.center.repository.PackageRecordsRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.BoxNumberStatusEnum;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.mysql.cj.util.StringUtils;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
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
public class PackageRecordsRepositoryImpl extends ServiceImpl<PackageRecordsMapper, PackageRecordsDO> implements
        PackageRecordsRepository {

    @Resource
    private PackageRecordsConverter packageRecordsConverter;

    @Resource
    private IdGenerator idGenerator;
    @Resource
    private BoxNumberManagementRepositoryImpl boxNumberManagementRepositoryImpl;

    @Override
    public boolean add(PackageRecordsEntity packageRecordsEntity) {
        PackageRecordsDO packageRecordsDO = packageRecordsConverter.entityToDo(packageRecordsEntity);
        //packageRecordsDO.setPackageCode(idGenerator.generatorPackageCode());
        return super.save(packageRecordsDO);
    }

    @Override
    public PackageRecordsEntity add(String machineTypeId, PackageRecordsEntity packageRecordsEntity, Date date, Boolean isDeviation, String isLock) {
        PackageRecordsDO packageRecordsDO = packageRecordsConverter.entityToDo(packageRecordsEntity);
        String packageCode = machineTypeId + idGenerator.generatorPackageCode(machineTypeId, date, isDeviation);
        packageRecordsDO.setPackageCode(packageCode);
        if (isDeviation) {
            packageRecordsDO.setAccomplishQuantity(1);
        }
        // 状态默认标准
        packageRecordsDO.setStatus(BoxNumberStatusEnum.STANDARD.getStatus());
        super.save(packageRecordsDO);
        // 新增箱号管理信息
        if (!StringUtils.isNullOrEmpty(packageRecordsDO.getPackageCode())) {
            BoxNumberManagementEntity entity = new BoxNumberManagementEntity();
            entity.setBoxNumber(packageRecordsDO.getPackageCode());
            // 状态默认标准
            entity.setStatus(BoxNumberStatusEnum.STANDARD.getStatus());
            // 允许天数默认1天
            entity.setDaysAllowed(1);
            // 是否锁定
            entity.setIsLock(isLock);
            boxNumberManagementRepositoryImpl.add(entity);
        }
        return packageRecordsConverter.doToEntity(packageRecordsDO);
    }

    @Override
    public PackageRecordsEntity addByMaterialCode(String materialProductionCode, String materialCode, PackageRecordsEntity packageRecordsEntity, Date date, Boolean isDeviation, String isLock) {
        PackageRecordsDO packageRecordsDO = packageRecordsConverter.entityToDo(packageRecordsEntity);
        String packageCode = materialCode + idGenerator.generatorPackageCode(materialCode, date, isDeviation);
        packageRecordsDO.setPackageCode(packageCode);
        if (isDeviation) {
            packageRecordsDO.setAccomplishQuantity(1);
        }
        // 状态默认标准
        packageRecordsDO.setStatus(BoxNumberStatusEnum.STANDARD.getStatus());
        super.save(packageRecordsDO);
        // 新增箱号管理信息
        if (!StringUtils.isNullOrEmpty(packageRecordsDO.getPackageCode())) {
            BoxNumberManagementEntity entity = new BoxNumberManagementEntity();
            entity.setBoxNumber(packageRecordsDO.getPackageCode());
            // 状态默认标准
            entity.setStatus(BoxNumberStatusEnum.STANDARD.getStatus());
            // 允许天数默认1天
            entity.setDaysAllowed(1);
            // 是否锁定
            entity.setIsLock(isLock);
            // 全局搜索：产品序列号规则改完需改这边
            // 设置已经存放的产品日期
            String dateStr;
            if (materialProductionCode.contains("YK1")) {
                dateStr = materialProductionCode.substring(0, 7);
            } else if (materialProductionCode.contains("PYK") || materialProductionCode.contains("QYK") ||
                    materialProductionCode.contains("YNB")||materialProductionCode.contains("YFB")||
                    materialProductionCode.contains("YMB")||materialProductionCode.contains("YZB")) {
                dateStr = materialProductionCode.substring(0, 12);
            } else {
                dateStr = materialProductionCode.substring(0, 9);
            }
            List<String> dateList = new ArrayList<>();
            dateList.add(dateStr);
            entity.setDateAllowed(String.join(",", dateList));
            boxNumberManagementRepositoryImpl.add(entity);
        }
        return packageRecordsConverter.doToEntity(packageRecordsDO);
    }

    @Override
    public boolean edit(PackageRecordsEntity packageRecordsEntity) {
        LambdaUpdateWrapper<PackageRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new PackageRecordsDO(), updateWrapper);
    }

    @Override
    public PageResult<PackageRecordsEntity> pageQuery(PackageRecordsQueryEntity packageRecordsQueryEntity,
                                                      PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<PackageRecordsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(packageRecordsQueryEntity);
        Page<PackageRecordsDO> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return packageRecordsConverter.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<PackageRecordsEntity> list(PackageRecordsQueryEntity packageRecordsQueryEntity) {
        LambdaQueryWrapper<PackageRecordsDO> queryWrapper = MybatisQueryHelper.buildQueryWrapper(packageRecordsQueryEntity);
        return packageRecordsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public PackageRecordsEntity getPackageCodeByEntity(String packageCode) {
        LambdaQueryWrapper<PackageRecordsDO> queryWrapper = Wrappers.lambdaQuery(new PackageRecordsDO());
        queryWrapper.eq(PackageRecordsDO::getPackageCode, packageCode);
        PackageRecordsEntity packageRecordsEntity = packageRecordsConverter.doToEntity(super.getOne(queryWrapper));
        return packageRecordsEntity;
    }

    @Override
    public boolean increFinishNum(String packageCode, int finishNum) {
        LambdaUpdateWrapper<PackageRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PackageRecordsDO::getPackageCode, packageCode);
        updateWrapper.set(PackageRecordsDO::getUpdateTime, new Date());
        updateWrapper.setSql("accomplish_quantity = accomplish_quantity + " + finishNum);
        return super.update(updateWrapper);
    }

    @Override
    public boolean reduceFinishNum(String packageCode, int finishNum) {
        LambdaUpdateWrapper<PackageRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PackageRecordsDO::getPackageCode, packageCode);
        updateWrapper.set(PackageRecordsDO::getUpdateTime, new Date());
        updateWrapper.setSql("accomplish_quantity = accomplish_quantity -" + finishNum);
        return super.update(updateWrapper);
    }

    @Override
    public List<PackageRecordsEntity> getUndonePackageCode() {
        LambdaQueryWrapper<PackageRecordsDO> queryWrapper = Wrappers.lambdaQuery(new PackageRecordsDO());
        queryWrapper.apply("accomplish_quantity < package_capacity");
        return packageRecordsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public List<PackageRecordsEntity> allPackageCode() {
        return packageRecordsConverter.dosToEntities(super.list());
    }

    @Override
    public PackageRecordsEntity getRecordsByPackageCode(String packageCode) {
        LambdaQueryWrapper<PackageRecordsDO> queryWrapper = Wrappers.lambdaQuery(new PackageRecordsDO());
        queryWrapper.eq(PackageRecordsDO::getPackageCode, packageCode);
        return packageRecordsConverter.doToEntity(super.getOne(queryWrapper));
    }

    @Override
    public List<PackageRecordsEntity> getUndonePackageCodeByMaterialCode(String materialCode) {
        LambdaQueryWrapper<PackageRecordsDO> queryWrapper = Wrappers.lambdaQuery(new PackageRecordsDO());
        queryWrapper.eq(PackageRecordsDO::getMaterialCode, materialCode);
        queryWrapper.apply("accomplish_quantity < package_capacity");
        return packageRecordsConverter.dosToEntities(super.list(queryWrapper));
    }

    @Override
    public void editRecordsStatus(BoxNumberManagementEntity entity) {
        LambdaUpdateWrapper<PackageRecordsDO> updateWrapper = Wrappers.lambdaUpdate();
        updateWrapper.eq(PackageRecordsDO::getPackageCode, entity.getBoxNumber());
        updateWrapper.set(PackageRecordsDO::getStatus, entity.getStatus());
        super.update(updateWrapper);
    }
}
