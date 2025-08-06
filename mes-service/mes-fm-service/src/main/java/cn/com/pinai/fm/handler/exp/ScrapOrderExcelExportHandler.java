package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.ScrapOrderFeign;
import cn.com.pinai.center.bean.api.req.ScrapOrderPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ScrapOrderOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.SCRAP_ORDER_EXPORT)
public class ScrapOrderExcelExportHandler implements ExcelExportHandler<ScrapOrderOutInfo, ScrapOrderPageQueryReq> {

    @Resource
    private ScrapOrderFeign scrapOrderFeign;

    @Override
    public Class<ScrapOrderOutInfo> getHeadClass() {
        return ScrapOrderOutInfo.class;
    }

    @Override
    public Class<ScrapOrderPageQueryReq> getParamClass() {
        return ScrapOrderPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "报废单列表";
    }

    @Override
    public FmExportApi<ScrapOrderOutInfo, ScrapOrderPageQueryReq> getExportApi() {
        return scrapOrderFeign;
    }
}
