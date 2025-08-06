package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.EquipmentCensusReportOutInfo;
import cn.com.pinai.center.bean.api.resp.EquipmentNgTrendOutInfo;
import cn.com.pinai.center.bean.api.resp.EquipmentOutputDetailsOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface EquipmentServiceI {
    void add(EquipmentEntity entity);

    void edit(EquipmentEntity entity);

    void delete(String equipmentId);

    PageResult<EquipmentEntity> pageQuery(EquipmentQueryEntity entity);

    List<EquipmentEntity> getMayBindEquipment();

    List<EquipmentEntity> listAvailableByMachineType(String machineTypeId);

    EquipmentEntity getEquipmentByEquipmentId(String equipmentId);

    List<EquipmentEntity> queryAll();

    List<EquipmentEntity> listAvailable();

    Response check(CheckEntity checkEntity);

    Response<PageResult<EquipmentCensusReportOutInfo>> excellentRateCensus(CensusQueryEntity censusQueryEntity);

    Response<List<EquipmentCensusReportOutInfo>> excellentRateCensusList(CensusQueryEntity censusQueryEntity);

    Response<List<EquipmentOutputDetailsOutInfo>> outputDetailsCensus(EquipmentOutputQueryEntity entity);

    Response<List<EquipmentNgTrendOutInfo>> ngTrendCensus(EquipmentNgTrendQueryEntity equipmentNgTrendQueryEntity);

    List<EquipmentEntity> listLaserWeldAvailable();

    List<EquipmentEntity> listCCDAvailable();
}
