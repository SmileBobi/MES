package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportBatchReport;
import org.springframework.stereotype.Component;

@Component(FmTaskIdentifier.BATCH_CODE_QUERY_IMPORT)
public class BatchExcelImportHandler implements ExcelImportHandler<ExcelImportBatchReport> {
    @Override
    public Class<ExcelImportBatchReport> getHeadClass() {
        return ExcelImportBatchReport.class;
    }

    @Override
    public FmImportApi<ExcelImportBatchReport> getImportApi() {
        return null;
    }

}
