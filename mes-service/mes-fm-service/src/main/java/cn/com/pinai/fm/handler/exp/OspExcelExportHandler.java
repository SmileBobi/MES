package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.OspFeign;
import cn.com.pinai.center.bean.api.req.OspPageQueryReq;
import cn.com.pinai.center.bean.api.resp.OspOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.OSP_EXPORT)
public class OspExcelExportHandler implements ExcelExportHandler<OspOutput, OspPageQueryReq> {

    @Resource
    private OspFeign ospFeign;

    @Override
    public Class<OspOutput> getHeadClass() {
        return OspOutput.class;
    }

    @Override
    public Class<OspPageQueryReq> getParamClass() {
        return OspPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "osp列表";
    }

    @Override
    public FmExportApi<OspOutput, OspPageQueryReq> getExportApi() {
        return ospFeign;
    }
}
