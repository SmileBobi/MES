package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.TcoGaugeMachineFeign;
import cn.com.pinai.center.bean.api.req.TcoGaugeMachinePageQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoGaugeMachineOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.TCO_GAUGE_MACHINE_EXPORT)
public class TcoGaugeMachineExcelExportHandler implements ExcelExportHandler<TcoGaugeMachineOutInfo, TcoGaugeMachinePageQueryReq> {

    @Resource
    private TcoGaugeMachineFeign feign;

    @Override
    public Class<TcoGaugeMachineOutInfo> getHeadClass() {
        return TcoGaugeMachineOutInfo.class;
    }

    @Override
    public Class<TcoGaugeMachinePageQueryReq> getParamClass() {
        return TcoGaugeMachinePageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "TCO治具与机种关联列表";
    }

    @Override
    public FmExportApi<TcoGaugeMachineOutInfo, TcoGaugeMachinePageQueryReq> getExportApi() {
        return feign;
    }
}
