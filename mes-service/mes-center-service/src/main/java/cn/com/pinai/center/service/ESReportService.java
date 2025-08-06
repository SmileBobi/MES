package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.YieldTrendQueryReq;
import cn.com.pinai.center.bean.api.resp.ESReportOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 报工表 服务类
 * </p>
 *
 * @author sw
 * @since 2022-10-08 21:02:32
 */
public interface ESReportService {
    PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity
            pageQueryEntity);

    PageResult<ESReportOutInfo> pageEntityToPageOut(PageResult<MaterialProduceReportEntity> pageResult);

    List<MaterialProduceReportEntity> queryList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, Boolean limitNum);

    List<MaterialProduceReportEntity> queryListByPackageCode(String packageCode, Boolean limitNum);

    List<MaterialProduceReportEntity> queryExportList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, int pageIndex, int pageSize);

    MaterialProduceReportEntity getOne(MaterialProduceReportQueryEntity materialProduceReportQueryEntity);

    List<ErrorCensusEntity> getErrorCensus(ProductionErrorCensusEntity params);

    List<MaterialProduceReportEntity> getMaterialDate(String boxNumber);

    List<MaterialProduceReportEntity> queryListByCode(List<ReportDataEntity> reportDataList, String reportType);

    List<YieldTrendEntity> getYieldTrend(YieldTrendQueryReq yieldTrendQueryReq);

    List<MaterialProduceReportEntity> queryListByPackageCodes(List<PackageCodeDataEntity> packageCodes);
}
