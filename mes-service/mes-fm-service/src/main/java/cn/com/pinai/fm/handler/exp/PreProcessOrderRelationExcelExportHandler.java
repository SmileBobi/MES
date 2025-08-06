package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.PreProcessOrderRelationFeign;
import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PreProcessOrderRelationOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.PRE_PROCESS_ORDER_RELATION)
public class PreProcessOrderRelationExcelExportHandler implements ExcelExportHandler<PreProcessOrderRelationOutput, PreProcessOrderRelationPageQueryReq> {

    @Resource
    private PreProcessOrderRelationFeign preProcessOrderRelationFeign;

    @Override
    public Class<PreProcessOrderRelationOutput> getHeadClass() {
        return PreProcessOrderRelationOutput.class;
    }

    @Override
    public Class<PreProcessOrderRelationPageQueryReq> getParamClass() {
        return PreProcessOrderRelationPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "前制程订单关联列表";
    }

    @Override
    public FmExportApi<PreProcessOrderRelationOutput, PreProcessOrderRelationPageQueryReq> getExportApi() {
        return preProcessOrderRelationFeign;
    }
}
