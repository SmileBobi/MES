package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.CCDReportPointDataQueryEntity;
import cn.com.pinai.center.bean.entity.LaserPointDataEntity;
import cn.com.pinai.center.bean.entity.TfofCCDPointDataEntity;
import cn.com.pinai.center.repository.CCDReportPointRepository;
import cn.com.pinai.center.service.CCDReportPointService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 激光焊接点位信息服务实现类
 */
@Service
public class CCDReportPointServiceImpl implements CCDReportPointService {

    @Resource
    private CCDReportPointRepository ccdReportPointRepository;

    @Override
    public boolean add(TfofCCDPointDataEntity tfofCCDPointDataEntity) {
        return ccdReportPointRepository.add(tfofCCDPointDataEntity);
    }

    @Override
    public List<TfofCCDPointDataEntity> getPointsByTagAndCode(String materialProductionCode, String tag) {
        return ccdReportPointRepository.getPointsByTagAndCode(materialProductionCode, tag);
    }

    @Override
    public List<TfofCCDPointDataEntity> getPointsByCode(String materialProductionCode, List<Integer> points) {
        return ccdReportPointRepository.getPointsByCode(materialProductionCode, points);
    }


    @Override
    public List<TfofCCDPointDataEntity> getPointsByMaterialProductionCode(String materialProductionCode) {
        return ccdReportPointRepository.getPointsByMaterialProductionCode(materialProductionCode);
    }

    @Override
    public Long count(CCDReportPointDataQueryEntity ccdReportPointDataQueryEntity) {
        return ccdReportPointRepository.count(ccdReportPointDataQueryEntity);
    }

    @Override
    public Long getSizebyCode(String materialProductionCode) {
        return ccdReportPointRepository.getSizebyCode(materialProductionCode);
    }
}