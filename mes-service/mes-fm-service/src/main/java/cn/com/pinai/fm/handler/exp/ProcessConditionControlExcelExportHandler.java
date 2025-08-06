package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.center.api.feign.ProcessConditionControlFeign;
import cn.com.pinai.center.bean.api.req.ProcessConditionControlRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProcessConditionControlRecordsOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(value = FmTaskIdentifier.PROCESS_CONDITION_CONTROL_EXPORT)
public class ProcessConditionControlExcelExportHandler implements ExcelExportHandler<ProcessConditionControlRecordsOutInfo, ProcessConditionControlRecordsPageQueryReq> {

    @Resource
    private ProcessConditionControlFeign processConditionControlFeign;

    @Override
    public Class<ProcessConditionControlRecordsOutInfo> getHeadClass() {
        return ProcessConditionControlRecordsOutInfo.class;
    }

    @Override
    public Class<ProcessConditionControlRecordsPageQueryReq> getParamClass() {
        return ProcessConditionControlRecordsPageQueryReq.class;
    }

    @Override
    public String getFileName() {
        return "进程条件管制记录列表";
    }

    @Override
    public FmExportApi<ProcessConditionControlRecordsOutInfo, ProcessConditionControlRecordsPageQueryReq> getExportApi() {
        return processConditionControlFeign;
    }
}
