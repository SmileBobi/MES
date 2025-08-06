package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.req.NonScanReportReq;
import cn.com.pinai.center.bean.api.resp.NonScanReportOutput;
import cn.com.pinai.center.bean.api.resp.NonScanReportRes;
import cn.com.pinai.center.bean.entity.NonScanReportEntity;
import cn.com.pinai.center.bean.entity.NonScanReportQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface NonScanReportRepository {
    void add(NonScanReportEntity entity);
    List<NonScanReportEntity> queryByWorkProcedureId(String orderId, String workProcedureId);
    PageResult<NonScanReportRes> query(NonScanReportQueryEntity nonScanReportQueryEntity);
    List<NonScanReportOutput> queryForExport(NonScanReportReq nonScanReportReq);
}
