package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.AndonFeign;
import cn.com.pinai.center.bean.api.req.AndonQueryReq;
import cn.com.pinai.center.bean.api.resp.AndonOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.ANDON_EXPORT)
public class AndonExcelExportHandler implements ExcelExportHandler<AndonOutput, AndonQueryReq> {

    @Resource
    private AndonFeign andonFeign;

    @Override
    public Class<AndonOutput> getHeadClass() {
        return AndonOutput.class;
    }

    @Override
    public Class<AndonQueryReq> getParamClass() {
        return AndonQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "安灯列表";
    }

    @Override
    public FmExportApi<AndonOutput, AndonQueryReq> getExportApi() {
        return andonFeign;
    }
}
