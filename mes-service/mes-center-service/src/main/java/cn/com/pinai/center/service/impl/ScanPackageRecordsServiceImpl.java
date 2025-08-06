package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.ScanPackageRecordsEntity;
import cn.com.pinai.center.bean.entity.ScanPackageRecordsQueryEntity;
import cn.com.pinai.center.repository.ScanPackageRecordsRepository;
import cn.com.pinai.center.service.ScanPackageRecordsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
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
public class ScanPackageRecordsServiceImpl implements ScanPackageRecordsService {

    @Resource
    private ScanPackageRecordsRepository packageRecordsRepository;

    @Override
    public void add(ScanPackageRecordsEntity packageRecordsEntity) {
        // TODO:校验重复、生成序列号
        packageRecordsRepository.add(packageRecordsEntity);
    }

    @Override
    public void edit(ScanPackageRecordsEntity packageRecordsEntity) {
        packageRecordsRepository.edit(packageRecordsEntity);
    }

    @Override
    public PageResult<ScanPackageRecordsEntity> pageQuery(ScanPackageRecordsQueryEntity packageRecordsQueryEntity, PageQueryEntity pageQueryEntity) {
        return packageRecordsRepository.pageQuery(packageRecordsQueryEntity, pageQueryEntity);
    }

    @Override
    public ScanPackageRecordsEntity getRecordsByPackageCode(String packageCode) {
        return packageRecordsRepository.getRecordsByPackageCode(packageCode);
    }

    @Override
    public List<ScanPackageRecordsEntity> getUndonePackageCodeByMaterialCode(String materialCode) {
        return packageRecordsRepository.getUndonePackageCodeByMaterialCode(materialCode);
    }

}