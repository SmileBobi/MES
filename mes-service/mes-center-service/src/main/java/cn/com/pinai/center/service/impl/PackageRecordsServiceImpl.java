package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.repository.MaterialRepository;
import cn.com.pinai.center.repository.PackageRecordsRepository;
import cn.com.pinai.center.service.PackageRecordsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author pinai
 * @since 2022-04-21 10:03:33
 */
@Service
public class PackageRecordsServiceImpl implements PackageRecordsService {

    @Resource
    private PackageRecordsRepository packageRecordsRepository;
    @Resource
    private MaterialRepository materialRepository;

    @Override
    public void add(PackageRecordsEntity packageRecordsEntity) {
        // TODO:校验重复、生成序列号
        packageRecordsRepository.add(packageRecordsEntity);
    }

    @Override
    public void edit(PackageRecordsEntity packageRecordsEntity) {
        packageRecordsRepository.edit(packageRecordsEntity);
    }

    @Override
    public PageResult<PackageRecordsEntity> pageQuery(PackageRecordsQueryEntity packageRecordsQueryEntity, PageQueryEntity pageQueryEntity) {
        return packageRecordsRepository.pageQuery(packageRecordsQueryEntity, pageQueryEntity);
    }

    @Override
    public List<PackageRecordsEntity> getUndonePackageCode() {
        return packageRecordsRepository.getUndonePackageCode();
    }

    @Override
    public List<PackageRecordsEntity> allPackageCode() {
        return packageRecordsRepository.allPackageCode();
    }

    @Override
    public PackageRecordsEntity getRecordsByPackageCode(String packageCode) {
        return packageRecordsRepository.getRecordsByPackageCode(packageCode);
    }

    @Override
    public List<PackageRecordsEntity> getUndonePackageCodeByMaterialCode(String materialCode) {
        return packageRecordsRepository.getUndonePackageCodeByMaterialCode(materialCode);
    }

    @Override
    public void editRecordsStatus(BoxNumberManagementEntity entity) {
        packageRecordsRepository.editRecordsStatus(entity);
    }

    @Override
    public String generatorPackageRecords(PackageRecordsGenerateEntity entity) {
        //包装容量 包装料号
        PackageRecordsEntity recordsEntity = new PackageRecordsEntity(entity.getPackageCapacity(), entity.getMaterialCode());
        // 当物料锁定状态为已锁定时新生成的箱号均为已锁定状态
        MaterialEntity materialEntity = materialRepository.getByCode(entity.getMaterialCode());
        Assert.notNull(materialEntity, BasicDataResponseCode.MATERIAL_STATUS_FAIL, entity.getMaterialCode());
        // 包装箱号编码现规则：物料编码+日期+流水码（流水码根据日期重置，根据料号重置）
        return packageRecordsRepository.add(entity.getMaterialCode(), recordsEntity, DateHelper.asDate(entity.getPackageDate()), Boolean.FALSE, materialEntity.getIsLock()).getPackageCode();
    }
}