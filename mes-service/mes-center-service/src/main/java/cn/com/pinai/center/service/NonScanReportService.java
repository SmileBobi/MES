package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.NonScanReportReq;
import cn.com.pinai.center.bean.api.resp.NonScanReportOutput;
import cn.com.pinai.center.bean.api.resp.NonScanReportRes;
import cn.com.pinai.center.bean.api.resp.PrWorkProcedureOutput;
import cn.com.pinai.center.bean.entity.NonScanReportEntity;
import cn.com.pinai.center.bean.entity.NonScanReportQueryEntity;
import cn.com.pinai.center.bean.entity.PrWorkProcedureEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface NonScanReportService {
    void report(NonScanReportEntity entity);
    int getSwitchToNum(String orderId,String workProcedureId);
    int getCurrentPassNum(String orderId,String workProcedureId);
    PageResult<NonScanReportRes> query(NonScanReportQueryEntity nonScanReportQueryEntity);
    List<NonScanReportOutput> queryForExport(NonScanReportReq nonScanReportReq);
    List<PrWorkProcedureEntity> getNonScanWorkProcedure(String materialCode);
}
