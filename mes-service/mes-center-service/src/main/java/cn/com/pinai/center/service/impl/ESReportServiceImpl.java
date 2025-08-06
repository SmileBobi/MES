package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.YieldTrendQueryReq;
import cn.com.pinai.center.bean.api.resp.ESReportOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.converter.ESReportConverter;
import cn.com.pinai.center.repository.ESReportRepository;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 日志表 服务实现类
 * </p>
 *
 * @author linpl
 * @since 2022-01-19 21:02:32
 */
@Service
public class ESReportServiceImpl implements ESReportService {

    @Resource
    private ESReportRepository esReportRepository;

    @Resource
    private ESReportConverter esReportConverter;

    @Override
    public PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity pageQueryEntity) {
        return esReportRepository.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
    }

    @Override
    public PageResult<ESReportOutInfo> pageEntityToPageOut(PageResult<MaterialProduceReportEntity> pageResult) {
        return esReportConverter.pageEntityToPageOut(pageResult);
    }

    @Override
    public List<MaterialProduceReportEntity> queryList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, Boolean limitNum) {
        return esReportRepository.queryList(materialProduceReportQueryEntity, limitNum, Boolean.TRUE,Boolean.TRUE);
    }

    @Override
    public List<MaterialProduceReportEntity> queryListByPackageCode(String packageCode, Boolean limitNum) {
        return esReportRepository.queryListByPackageCode(packageCode, limitNum, Boolean.TRUE,Boolean.TRUE);
    }

    @Override
    public List<MaterialProduceReportEntity> queryExportList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, int pageIndex, int pageSize) {
        return esReportRepository.queryExportList(materialProduceReportQueryEntity, pageIndex, pageSize);
    }

    @Override
    public MaterialProduceReportEntity getOne(MaterialProduceReportQueryEntity materialProduceReportQueryEntity) {
        return esReportRepository.getOne(materialProduceReportQueryEntity);
    }

    @Override
    public List<ErrorCensusEntity> getErrorCensus(ProductionErrorCensusEntity params) {
        return esReportRepository.getErrorCensus(params);
    }

    @Override
    public List<MaterialProduceReportEntity> getMaterialDate(String boxNumber) {
        return esReportRepository.getMaterialDate(boxNumber);
    }

    /**
     * 批量查询序列号报工信息
     * @param reportDataList
     * @param reportType
     * @return
     */
    @Override
    public List<MaterialProduceReportEntity> queryListByCode(List<ReportDataEntity> reportDataList, String reportType) {
        return esReportRepository.queryListByCode(reportDataList,reportType);
    }

    /**
     * 横轴展示日期
     * @param yieldTrendQueryReq
     * @return
     */
    @Override
    public List<YieldTrendEntity> getYieldTrend(YieldTrendQueryReq yieldTrendQueryReq) {
        return esReportRepository.getYieldTrend(yieldTrendQueryReq);
    }

    /**
     * 根据箱号批量查询序列号报工信息
     * @param packageCodes
     * @return
     */
    @Override
    public List<MaterialProduceReportEntity> queryListByPackageCodes(List<PackageCodeDataEntity> packageCodes) {
        return esReportRepository.queryListByPackageCodes(packageCodes);
    }
}