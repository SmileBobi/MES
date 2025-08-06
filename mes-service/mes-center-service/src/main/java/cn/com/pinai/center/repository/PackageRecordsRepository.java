package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.BoxNumberManagementEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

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
public interface PackageRecordsRepository {

    boolean add(PackageRecordsEntity packageRecordsEntity);

    PackageRecordsEntity  add(String machineTypeId, PackageRecordsEntity packageRecordsEntity, Date date, Boolean isDeviation, String isLock);

    PackageRecordsEntity  addByMaterialCode(String materialProductionCode,String materialCode, PackageRecordsEntity packageRecordsEntity, Date date, Boolean isDeviation, String isLock);

    boolean edit(PackageRecordsEntity packageRecordsEntity);

    PageResult<PackageRecordsEntity> pageQuery(PackageRecordsQueryEntity packageRecordsQueryEntity, PageQueryEntity pageQueryEntity);

    List<PackageRecordsEntity> list(PackageRecordsQueryEntity packageRecordsQueryEntity);

    PackageRecordsEntity getPackageCodeByEntity(String packageCode);

    boolean increFinishNum(String packageCode, int finishNum);

    boolean reduceFinishNum(String packageCode,int finishNum);

    List<PackageRecordsEntity> getUndonePackageCode();

    List<PackageRecordsEntity> allPackageCode();

    PackageRecordsEntity getRecordsByPackageCode(String packageCode);

    List<PackageRecordsEntity> getUndonePackageCodeByMaterialCode(String materialCode);

    void editRecordsStatus(BoxNumberManagementEntity entity);
}
