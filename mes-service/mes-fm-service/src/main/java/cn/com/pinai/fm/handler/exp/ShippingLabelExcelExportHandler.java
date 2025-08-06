package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.ShippingLabelFeign;
import cn.com.pinai.center.bean.api.req.ShippingLabelQueryReq;
import cn.com.pinai.center.bean.api.resp.ShippingLabelOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.PRINT_FACTORY_LABEL_EXPORT)
public class ShippingLabelExcelExportHandler implements ExcelExportHandler<ShippingLabelOutInfo, ShippingLabelQueryReq> {

    @Resource
    private ShippingLabelFeign shippingLabelFeign;

    @Override
    public Class<ShippingLabelOutInfo> getHeadClass() {
        return ShippingLabelOutInfo.class;
    }

    @Override
    public Class<ShippingLabelQueryReq> getParamClass() {
        return ShippingLabelQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "出货标签追溯列表";
    }

    @Override
    public FmExportApi<ShippingLabelOutInfo, ShippingLabelQueryReq> getExportApi() {
        return shippingLabelFeign;
    }
}
