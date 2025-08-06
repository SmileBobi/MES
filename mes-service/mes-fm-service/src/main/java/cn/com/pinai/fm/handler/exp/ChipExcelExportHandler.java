package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.ChipReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ChipReportOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.CHIP_REPORT_EXPORT)
public class ChipExcelExportHandler implements ExcelExportHandler<ChipReportOutInfo, MaterialProduceReportPageQueryReq> {

    @Resource
    private ChipReportFeign chipReportFeign;

    @Override
    public Class<ChipReportOutInfo> getHeadClass() {
        return ChipReportOutInfo.class;
    }

    @Override
    public Class<MaterialProduceReportPageQueryReq> getParamClass() {
        return MaterialProduceReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {   return "开胶检测报工列表";  }

    @Override
    public FmExportApi<ChipReportOutInfo, MaterialProduceReportPageQueryReq> getExportApi() {
        return chipReportFeign;
    }
}
