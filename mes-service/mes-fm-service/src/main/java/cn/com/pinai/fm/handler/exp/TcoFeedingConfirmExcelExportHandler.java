package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.FeedingConfirmFeign;
import cn.com.pinai.center.bean.api.req.TcoFeedingConfirmQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingConfirmOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.FEEDING_CONFIRM_EXPORT)
public class TcoFeedingConfirmExcelExportHandler implements ExcelExportHandler<TcoFeedingConfirmOutInfo, TcoFeedingConfirmQueryReq> {

    @Resource
    private FeedingConfirmFeign feedingFeign;

    @Override
    public Class<TcoFeedingConfirmOutInfo> getHeadClass() {
        return TcoFeedingConfirmOutInfo.class;
    }

    @Override
    public Class<TcoFeedingConfirmQueryReq> getParamClass() {
        return TcoFeedingConfirmQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "投料确认列表";
    }

    @Override
    public FmExportApi<TcoFeedingConfirmOutInfo, TcoFeedingConfirmQueryReq> getExportApi() {
        return feedingFeign;
    }
}
