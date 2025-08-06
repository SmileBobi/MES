package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.AppearanceCheckFeign;
import cn.com.pinai.center.bean.api.req.AppearanceCheckPageQueryReq;
import cn.com.pinai.center.bean.api.resp.AppearanceCheckOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.APPEARANCE_CHECK_EXPORT)
public class AppearanceCheckExcelExportHandler implements ExcelExportHandler<AppearanceCheckOutput, AppearanceCheckPageQueryReq> {

    @Resource
    private AppearanceCheckFeign appearanceCheckFeign;

    @Override
    public Class<AppearanceCheckOutput> getHeadClass() {
        return AppearanceCheckOutput.class;
    }

    @Override
    public Class<AppearanceCheckPageQueryReq> getParamClass() {
        return AppearanceCheckPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "外形校验列表";
    }

    @Override
    public FmExportApi<AppearanceCheckOutput, AppearanceCheckPageQueryReq> getExportApi() {
        return appearanceCheckFeign;
    }
}
