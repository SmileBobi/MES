package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.ShutdownCleanMaterialFeign;
import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialQueryReq;
import cn.com.pinai.center.bean.api.resp.ShutdownCleanMaterialOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.SHUTDOWN_CLEAN_MATERIAL_EXPORT)
public class ShutdownCleanMaterialExcelExportHandler implements ExcelExportHandler<ShutdownCleanMaterialOutInfo, ShutdownCleanMaterialQueryReq> {

    @Resource
    private ShutdownCleanMaterialFeign shutdownCleanMaterialFeign;

    @Override
    public Class<ShutdownCleanMaterialOutInfo> getHeadClass() {
        return ShutdownCleanMaterialOutInfo.class;
    }

    @Override
    public Class<ShutdownCleanMaterialQueryReq> getParamClass() {
        return ShutdownCleanMaterialQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "停机清料列表";
    }

    @Override
    public FmExportApi<ShutdownCleanMaterialOutInfo, ShutdownCleanMaterialQueryReq> getExportApi() {
        return shutdownCleanMaterialFeign;
    }
}
