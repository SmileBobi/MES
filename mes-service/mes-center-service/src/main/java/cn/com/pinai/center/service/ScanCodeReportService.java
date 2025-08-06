package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.ScanCodeInitPackageReq;
import cn.com.pinai.center.bean.api.req.ScanCodeReportUnbindReq;
import cn.com.pinai.center.bean.api.resp.ScanCodeReportOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 扫码报工表 服务类
 * </p>
 */
public interface ScanCodeReportService {
    boolean add(ScanCodeReportEntity scanCodeReportEntity);

    boolean edit(ScanCodeReportEntity scanCodeReportEntity);

    PageResult<ScanCodeReportEntity> pageQuery(ScanCodeReportQueryEntity scanCodeReportQueryEntity, PageQueryEntity
            pageQueryEntity);

    List<ScanCodeReportEntity> queryList(ScanCodeReportQueryEntity scanCodeReportQueryEntity, PageQueryEntity
            pageQueryEntity);

    boolean delete(Integer id);

    Long count(ScanCodeReportPackageCodeEntity scanCodeReportPackageCodeEntity);

    ScanPackageRecordsEntity initPackageCode(ScanCodeInitPackageReq scanCodeInitPackageReq);

    boolean forwardPackage(String packageCode);

    List<ScanCodeReportOutput> entitiesToList(List<ScanCodeReportEntity> pageResult);

    PageResult<ScanCodeReportOutput> pageDataEntityToPageOut(PageResult<ScanCodeReportEntity> pageResult);

    boolean unbind(ScanCodeReportUnbindReq req);
}
