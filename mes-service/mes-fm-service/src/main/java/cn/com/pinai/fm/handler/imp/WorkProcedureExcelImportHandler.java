package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.user.api.excel.ExcelImportWorkProcedure;
import cn.com.pinai.user.feign.ExcelImportWorkProcedureFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.WORK_PROCEDURE)
public class WorkProcedureExcelImportHandler implements ExcelImportHandler<ExcelImportWorkProcedure> {

    @Resource
    private ExcelImportWorkProcedureFeign excelImportWorkProcedureFeign;

    @Override
    public Class<ExcelImportWorkProcedure> getHeadClass() {
        return ExcelImportWorkProcedure.class;
    }

    @Override
    public FmImportApi<ExcelImportWorkProcedure> getImportApi() {
        return excelImportWorkProcedureFeign;
    }
}
