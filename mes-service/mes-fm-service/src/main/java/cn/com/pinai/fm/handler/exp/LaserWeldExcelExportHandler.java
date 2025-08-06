package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.LaserReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.LaserReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.LASER_WELD_REPORT_EXPORT)
public class LaserWeldExcelExportHandler implements ExcelExportHandler<LaserReportOutput, MaterialProduceReportPageQueryReq> {

    @Resource
    private LaserReportFeign laserReportFeign;

    @Override
    public Class<LaserReportOutput> getHeadClass() {
        return LaserReportOutput.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "激光焊接报工列表";
    }

    @Override
    public FmExportApi<LaserReportOutput, MaterialProduceReportPageQueryReq> getExportApi() {
        return laserReportFeign;
    }
}
