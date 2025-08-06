package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportCodeSecondaryRepaint;
import cn.com.pinai.user.feign.ExcelImportCodeSecondaryRepaintFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.CODE_SECONDARY_REPAINT_IMPORT)
public class CodeSecondaryRepaintExcelImportHandler implements ExcelImportHandler<ExcelImportCodeSecondaryRepaint> {

    @Resource
    private ExcelImportCodeSecondaryRepaintFeign excelImportCodeSecondaryRepaintFeign;

    @Override
    public Class<ExcelImportCodeSecondaryRepaint> getHeadClass() {
        return ExcelImportCodeSecondaryRepaint.class;
    }

    @Override
    public FmImportApi<ExcelImportCodeSecondaryRepaint> getImportApi() {
        return excelImportCodeSecondaryRepaintFeign;
    }
}
