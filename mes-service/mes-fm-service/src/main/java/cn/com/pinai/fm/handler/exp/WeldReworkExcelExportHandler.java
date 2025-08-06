package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.WeldReworkFeign;
import cn.com.pinai.center.bean.api.req.WeldReworkPageQueryReq;
import cn.com.pinai.center.bean.api.resp.WeldReworkOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.WELD_REWORK_EXPORT)
public class WeldReworkExcelExportHandler implements ExcelExportHandler<WeldReworkOutput, WeldReworkPageQueryReq> {

    @Resource
    private WeldReworkFeign weldReworkFeign;

    @Override
    public Class<WeldReworkOutput> getHeadClass() {
        return WeldReworkOutput.class;
    }

    @Override
    public Class<WeldReworkPageQueryReq> getParamClass() {
        return WeldReworkPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "焊接返工列表";
    }

    @Override
    public FmExportApi<WeldReworkOutput, WeldReworkPageQueryReq> getExportApi() {
        return weldReworkFeign;
    }
}
