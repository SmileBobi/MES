package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.BlisterBoxReportFeign;
import cn.com.pinai.center.bean.api.req.BlisterBoxReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.BlisterBoxReportOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.BLISTER_BOX_REPORT_EXPORT)
public class BlisterBoxExcelExportHandler implements ExcelExportHandler<BlisterBoxReportOutput, BlisterBoxReportPageQueryReq> {

    @Resource
    private BlisterBoxReportFeign blisterBoxReportFeign;

    @Override
    public Class<BlisterBoxReportOutput> getHeadClass() {
        return BlisterBoxReportOutput.class;
    }

    @Override
    public Class<BlisterBoxReportPageQueryReq> getParamClass() {
        return BlisterBoxReportPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "吸塑盒报工列表";
    }

    @Override
    public FmExportApi<BlisterBoxReportOutput, BlisterBoxReportPageQueryReq> getExportApi() {
        return blisterBoxReportFeign;
    }
}
