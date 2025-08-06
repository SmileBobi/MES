package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.ScrapOrderExportFeign;
import cn.com.pinai.center.bean.api.req.ScrapOrderPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ScrapOrderExportOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.REJECTS_SCRAP_ORDER_EXPORT)
public class RejectsScrapOrderExcelExportHandler implements ExcelExportHandler<ScrapOrderExportOutInfo, ScrapOrderPageQueryReq> {

    @Resource
    private ScrapOrderExportFeign scrapOrderExportFeign;

    @Override
    public Class<ScrapOrderExportOutInfo> getHeadClass() {
        return ScrapOrderExportOutInfo.class;
    }

    @Override
    public Class<ScrapOrderPageQueryReq> getParamClass() {
        return ScrapOrderPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "不良记录列表";
    }

    @Override
    public FmExportApi<ScrapOrderExportOutInfo, ScrapOrderPageQueryReq> getExportApi() {
        return scrapOrderExportFeign;
    }
}
