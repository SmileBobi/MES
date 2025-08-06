package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonEntity;
import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.text.ParseException;
import java.util.List;

public interface MesCustomMaterialComparisonRepository {

    void add(MesCustomMaterialComparisonEntity customMaterialComparisonEntity);

    void edit(MesCustomMaterialComparisonEntity customMaterialComparisonEntity);

    void delete(String serialNumber);

    PageResult<MesCustomMaterialComparisonEntity> pageQuery(MesCustomMaterialComparisonQueryEntity customMaterialComparisonQueryEntity, PageQueryEntity pageQueryEntity);

    List<MesCustomMaterialComparisonEntity> list(MesCustomMaterialComparisonQueryEntity customMaterialComparisonQueryEntity);

    MesCustomMaterialComparisonEntity getOne(String customId, String factoryMaterialNumber);

    MesCustomMaterialComparisonEntity getOne(String serialNumber);

    MesCustomMaterialComparisonEntity getPackageNumberByMaterialCode(MesCustomMaterialComparisonEntity customMaterialComparisonEntity, String packageNumber) throws ParseException;

    String getInfoByPrintNumber(String innerBoxLabel);

    MesCustomMaterialComparisonEntity getOneByPrintNumber(String printNumber);

    boolean CountByCustomId(String customId);

    boolean CountByMaterialCode(String factoryMaterialNumber);

    MesCustomMaterialComparisonEntity getOneByMaterialCode(String customId, String materialCode);

    void updateByMaterialCode(String materialCode, String packageNumber, String customId);

    List<MesCustomMaterialComparisonEntity> listByCustomMaterialNumber(String customMaterialNumber);

    List<MesCustomMaterialComparisonEntity> getDetailByFactoryMaterialNumber(String factoryMaterialNumber);
}
