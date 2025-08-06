package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.YieldDetailFeign;
import cn.com.pinai.center.bean.api.req.YieldDetailReq;
import cn.com.pinai.center.bean.api.resp.YieldDetailOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/2/9 15:57
 */
@Component(value = FmTaskIdentifier.YIELD_DETAIL_EXPORT)
public class YieldDetailExcelExportHandler implements ExcelExportHandler<YieldDetailOutput, YieldDetailReq>{

    @Resource
    private YieldDetailFeign feign;

    @Override
    public Class<YieldDetailOutput> getHeadClass() {
        return YieldDetailOutput.class;
    }

    @Override
    public Class<YieldDetailReq> getParamClass() {
        return YieldDetailReq.class;
    }

    @Override
    public String getFileName() {
        return "安灯列表";
    }

    @Override
    public FmExportApi<YieldDetailOutput, YieldDetailReq> getExportApi() {
        return feign;
    }

}
