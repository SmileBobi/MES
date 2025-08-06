package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.HotPressingFeign;
import cn.com.pinai.center.bean.api.req.HotPressingPageQueryReq;
import cn.com.pinai.center.bean.api.resp.HotPressingOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.HOT_PRESSING_EXPORT)
public class HotPressingExcelExportHandler implements ExcelExportHandler<HotPressingOutput, HotPressingPageQueryReq> {

    @Resource
    private HotPressingFeign hotPressingFeign;

    @Override
    public Class<HotPressingOutput> getHeadClass() {
        return HotPressingOutput.class;
    }

    @Override
    public Class<HotPressingPageQueryReq> getParamClass() {
        return HotPressingPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "热压列表";
    }

    @Override
    public FmExportApi<HotPressingOutput, HotPressingPageQueryReq> getExportApi() {
        return hotPressingFeign;
    }
}
