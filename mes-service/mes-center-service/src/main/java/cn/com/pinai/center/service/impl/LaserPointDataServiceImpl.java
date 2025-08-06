package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.LaserPointDataEntity;
import cn.com.pinai.center.repository.LaserPointDataRepository;
import cn.com.pinai.center.service.LaserPointDataService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 激光焊接点位信息服务实现类
 */
@Service
public class LaserPointDataServiceImpl implements LaserPointDataService {

    @Resource
    private LaserPointDataRepository pointDataRepository;

    @Override
    public boolean add(LaserPointDataEntity pointDataEntity) {
        return pointDataRepository.add(pointDataEntity);
    }

    @Override
    public boolean addBatch(List<LaserPointDataEntity> pointDataEntityList) {
        return pointDataRepository.addBatch(pointDataEntityList);
    }

    @Override
    public boolean edit(LaserPointDataEntity entity) {
        return pointDataRepository.edit(entity);
    }

    @Override
    public List<LaserPointDataEntity> getLaserListByGaugeCodeAndMaterialProductionCode(String abrasivesCode, List<String> productionCodes) {
        return pointDataRepository.getLaserListByGaugeCodeAndMaterialProductionCode(abrasivesCode, productionCodes);
    }

    @Override
    public LaserPointDataEntity getByCodeAndPointId(String materialProductionCode, Integer serialNum) {
        return pointDataRepository.getByCodeAndPointId(materialProductionCode, serialNum);
    }

    @Override
    public List<LaserPointDataEntity> getPointsByCode(String materialProductionCode, List<Integer> points) {
        return pointDataRepository.getPointsByCode(materialProductionCode, points);
    }

    @Override
    public List<LaserPointDataEntity> getPointsByTagAndCode(String materialProductionCode, String tag) {
        return pointDataRepository.getPointsByTagAndCode(materialProductionCode, tag);
    }

    @Override
    public Integer countByCode(String materialProductionCode) {
        return pointDataRepository.countByCode(materialProductionCode);
    }

    @Override
    public LaserPointDataEntity getByMaterialProductionCode(String materialProductionCode) {
        return pointDataRepository.getByMaterialProductionCode(materialProductionCode);
    }
}