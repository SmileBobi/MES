package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.core.api.FmBatchImportApi;
import cn.com.pinai.user.api.excel.ExcelImportProcessRoute;
import cn.com.pinai.user.feign.ExcelImportProcessRouteFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.PROCESS_ROUTE)
public class ProcessRouteExcelImportHandler implements ExcelBatchImportHandler<ExcelImportProcessRoute> {

    @Resource
    private ExcelImportProcessRouteFeign excelImportProcessRouteFeign;

    @Override
    public Class<ExcelImportProcessRoute> getHeadClass() {
        return ExcelImportProcessRoute.class;
    }

    @Override
    public FmBatchImportApi<ExcelImportProcessRoute> getBatchImportApi() {
        return excelImportProcessRouteFeign;
    }
}
