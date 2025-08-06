package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportCodeRepaint;
import cn.com.pinai.user.feign.ExcelImportCodeRepaintFeign;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component(FmTaskIdentifier.CODE_REPAINT_IMPORT)
public class CodeRepaintExcelImportHandler implements ExcelImportHandler<ExcelImportCodeRepaint> {

    @Resource
    private ExcelImportCodeRepaintFeign excelImportCodeRepaintFeign;

    @Override
    public Class<ExcelImportCodeRepaint> getHeadClass() {
        return ExcelImportCodeRepaint.class;
    }

    @Override
    public FmImportApi<ExcelImportCodeRepaint> getImportApi() {
        return excelImportCodeRepaintFeign;
    }
}
