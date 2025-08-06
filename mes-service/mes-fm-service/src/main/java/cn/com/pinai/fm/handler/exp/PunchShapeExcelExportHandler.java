package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.PunchShapeFeign;
import cn.com.pinai.center.bean.api.req.PunchShapePageQueryReq;
import cn.com.pinai.center.bean.api.resp.PunchShapeOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.PUNCH_SHAPE_EXPORT)
public class PunchShapeExcelExportHandler implements ExcelExportHandler<PunchShapeOutput, PunchShapePageQueryReq> {

    @Resource
    private PunchShapeFeign punchShapeFeign;

    @Override
    public Class<PunchShapeOutput> getHeadClass() {
        return PunchShapeOutput.class;
    }

    @Override
    public Class<PunchShapePageQueryReq> getParamClass() {
        return PunchShapePageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "冲外形列表";
    }

    @Override
    public FmExportApi<PunchShapeOutput, PunchShapePageQueryReq> getExportApi() {
        return punchShapeFeign;
    }
}
