package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.CodeRepaintFeign;
import cn.com.pinai.center.bean.api.req.CodeRepaintPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CodeRepaintOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.CODE_REPAINT_EXPORT)
public class CodeRepaintExcelExportHandler implements ExcelExportHandler<CodeRepaintOutInfo, CodeRepaintPageQueryReq> {

    @Resource
    private CodeRepaintFeign codeRepaintFeign;

    @Override
    public Class<CodeRepaintOutInfo> getHeadClass() {
        return CodeRepaintOutInfo.class;
    }

    @Override
    public Class<CodeRepaintPageQueryReq> getParamClass() {
        return CodeRepaintPageQueryReq.class;
    }

    @Override
    public String getFileName() {   return "喷码重绘报表";  }

    @Override
    public FmExportApi<CodeRepaintOutInfo, CodeRepaintPageQueryReq> getExportApi() {
        return codeRepaintFeign;
    }
}
