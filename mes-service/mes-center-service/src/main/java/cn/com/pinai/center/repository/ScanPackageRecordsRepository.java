package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 数据操作层
 * </p>
 *
 * @author pinai
 * @since 2022-04-21 10:03:33
 */
public interface ScanPackageRecordsRepository {

    boolean add(ScanPackageRecordsEntity packageRecordsEntity);

    boolean edit(ScanPackageRecordsEntity packageRecordsEntity);

    PageResult<ScanPackageRecordsEntity> pageQuery(ScanPackageRecordsQueryEntity packageRecordsQueryEntity, PageQueryEntity pageQueryEntity);

    ScanPackageRecordsEntity getPackageCodeByEntity(String packageCode);

    boolean increFinishNum(String packageCode, int finishNum);

    boolean reduceFinishNum(String packageCode,int finishNum);

    ScanPackageRecordsEntity getRecordsByPackageCode(String packageCode);

    List<ScanPackageRecordsEntity> getUndonePackageCodeByMaterialCode(String materialCode);

}
