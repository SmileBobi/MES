package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.FeedingFeign;
import cn.com.pinai.center.bean.api.req.TcoFeedingQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.Feeding_EXPORT)
public class TcoFeedingExcelExportHandler implements ExcelExportHandler<TcoFeedingOutInfo, TcoFeedingQueryReq> {

    @Resource
    private FeedingFeign feedingFeign;

    @Override
    public Class<TcoFeedingOutInfo> getHeadClass() {
        return TcoFeedingOutInfo.class;
    }

    @Override
    public Class<TcoFeedingQueryReq> getParamClass() {
        return TcoFeedingQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "治具列表";
    }

    @Override
    public FmExportApi<TcoFeedingOutInfo, TcoFeedingQueryReq> getExportApi() {
        return feedingFeign;
    }
}
