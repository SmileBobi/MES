package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.LaserPointDataEntity;

import java.util.List;

/**
 * 激光焊接点位信息数据操作层
 */
public interface LaserPointDataRepository {

    boolean add(LaserPointDataEntity pointDataEntity);

    boolean addBatch(List<LaserPointDataEntity> pointDataEntityList);

    LaserPointDataEntity getByCodeAndPointId(String materialProductionCode, Integer serialNum);

    /**
     * 根据序列号、点位查找
     *
     * @param materialProductionCode
     * @param points
     * @return
     */
    List<LaserPointDataEntity> getPointsByCode(String materialProductionCode, List<Integer> points);

    /**
     * 根据序列号、摆放位置查找
     *
     * @param materialProductionCode
     * @param tag
     * @return
     */
    List<LaserPointDataEntity> getPointsByTagAndCode(String materialProductionCode, String tag);

    /**
     * 根据序列号查找count
     *
     * @param materialProductionCode
     * @return
     */
    Integer countByCode(String materialProductionCode);

    LaserPointDataEntity getByMaterialProductionCode(String materialProductionCode);

    boolean edit(LaserPointDataEntity entity);

    List<LaserPointDataEntity> getLaserListByGaugeCodeAndMaterialProductionCode(String abrasivesCode, List<String> productionCodes);
}