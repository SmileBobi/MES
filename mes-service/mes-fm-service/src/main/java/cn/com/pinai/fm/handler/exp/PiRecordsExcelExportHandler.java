package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.PiRecordsFeign;
import cn.com.pinai.center.bean.api.req.PiRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PiRecordsOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.PI_EXPORT)
public class PiRecordsExcelExportHandler implements ExcelExportHandler<PiRecordsOutInfo, PiRecordsPageQueryReq> {

    @Resource
    private PiRecordsFeign piRecordsFeign;

    @Override
    public Class<PiRecordsOutInfo> getHeadClass() {
        return PiRecordsOutInfo.class;
    }

    @Override
    public Class<PiRecordsPageQueryReq> getParamClass() {
        return PiRecordsPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "冲Pi列表";
    }

    @Override
    public FmExportApi<PiRecordsOutInfo, PiRecordsPageQueryReq> getExportApi() {
        return piRecordsFeign;
    }
}
