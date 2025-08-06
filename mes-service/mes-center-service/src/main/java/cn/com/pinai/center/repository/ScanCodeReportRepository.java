package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 扫码报工表 数据操作层
 * </p>
 */
public interface ScanCodeReportRepository {

    boolean add(ScanCodeReportEntity materialProduceReportEntity);

    boolean edit(ScanCodeReportEntity materialProduceReportEntity);

    PageResult<ScanCodeReportEntity> pageQuery(ScanCodeReportQueryEntity scanCodeReportQueryEntity, PageQueryEntity pageQueryEntity);

    List<ScanCodeReportEntity> queryList(ScanCodeReportQueryEntity scanCodeReportQueryEntity, PageQueryEntity pageQueryEntity);

    boolean delete(Integer id);

    boolean checkRepeatReport(ScanCodeReportEntity scanCodeReportEntity);

    Long count(ScanCodeReportPackageCodeEntity scanCodeReportPackageCodeEntity);

    boolean forwardPackage(ScanPackageRecordsEntity recordsByPackageCode);

    boolean unbind(String packageCode);
}