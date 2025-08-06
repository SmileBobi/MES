package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportTcoGaugeMachine;
import cn.com.pinai.user.feign.ExcelImportTcoGaugeMachineFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.TCO_GAUGE_MACHINE_IMPORT)
public class TcoGaugeMachineExcelImportHandler implements ExcelImportHandler<ExcelImportTcoGaugeMachine> {

    @Resource
    private ExcelImportTcoGaugeMachineFeign excelImportTcoGaugeMachineFeign;

    @Override
    public Class<ExcelImportTcoGaugeMachine> getHeadClass() {
        return ExcelImportTcoGaugeMachine.class;
    }

    @Override
    public FmImportApi<ExcelImportTcoGaugeMachine> getImportApi() {
        return excelImportTcoGaugeMachineFeign;
    }
}
