package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonEntity;
import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

public interface MesCustomMaterialComparisonService {

    void add(MesCustomMaterialComparisonEntity customMaterialComparisonEntity);

    void edit(MesCustomMaterialComparisonEntity customMaterialComparisonEntity);

    void delete(String serialNumber);

    PageResult<MesCustomMaterialComparisonEntity> pageQuery(MesCustomMaterialComparisonQueryEntity customMaterialComparisonQueryEntity, PageQueryEntity pageQuery);

    MesCustomMaterialComparisonEntity getDetail(String customId, String factoryMaterialNumber);

    MesCustomMaterialComparisonEntity getDetail(String serialNumber);

    MesCustomMaterialComparisonEntity getPackageNumberByMaterialCode(String materialCode, String packageNumber, String customId) throws ParseException;

    Date getDateByProductionCode(String materialProductionCode, String materialCode) throws ParseException;

    MesCustomMaterialComparisonEntity getOneByMaterialCode(String customId,String materialCode);

    void updateByMaterialCode(String materialCode, String packageNumber, String customId);

    List<MesCustomMaterialComparisonEntity> listByCustomMaterialNumber(String customMaterialNumber);

    List<MesCustomMaterialComparisonEntity> getDetailByFactoryMaterialNumber(String factoryMaterialNumber);


    List<MesCustomMaterialComparisonEntity> getDetailByCustomMaterialNumber(String customMaterialNumber);
}
