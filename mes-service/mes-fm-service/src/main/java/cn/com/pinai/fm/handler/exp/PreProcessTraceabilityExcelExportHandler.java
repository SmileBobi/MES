//package cn.com.pinai.fm.handler.exp;
//
//import cn.com.pinai.center.api.feign.PreProcessTraceabilityFeign;
//import cn.com.pinai.center.bean.api.req.PreProcessTraceabilityQueryReq;
//import cn.com.pinai.center.bean.api.resp.PreProcessTraceabilityOutInfo;
//import cn.com.pinai.core.api.FmExportApi;
//import cn.com.pinai.fm.constant.FmTaskIdentifier;
//import org.springframework.stereotype.Component;
//
//import javax.annotation.Resource;
//
//@Component(value = FmTaskIdentifier.PRE_PROCESS_TRACEABILITY)
//public class PreProcessTraceabilityExcelExportHandler implements ExcelExportHandler<PreProcessTraceabilityOutInfo, PreProcessTraceabilityQueryReq> {
//
//    @Resource
//    private PreProcessTraceabilityFeign preProcessTraceabilityFeign;
//
//    @Override
//    public Class<PreProcessTraceabilityOutInfo> getHeadClass() {
//        return PreProcessTraceabilityOutInfo.class;
//    }
//
//    @Override
//    public Class<PreProcessTraceabilityQueryReq> getParamClass() {
//        return PreProcessTraceabilityQueryReq.class;
//    }
//
//    @Override
//    public String getFileName() {
//        return "前制程追溯列表";
//    }
//
//    @Override
//    public FmExportApi<PreProcessTraceabilityOutInfo, PreProcessTraceabilityQueryReq> getExportApi() {
//        return preProcessTraceabilityFeign;
//    }
//}
