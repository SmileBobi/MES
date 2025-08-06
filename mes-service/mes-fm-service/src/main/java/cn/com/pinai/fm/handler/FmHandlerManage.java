package cn.com.pinai.fm.handler;

import cn.com.pinai.fm.handler.exp.ExcelExportHandler;
import cn.com.pinai.fm.handler.imp.ExcelBatchImportHandler;
import cn.com.pinai.fm.handler.imp.ExcelImportHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class FmHandlerManage {

    @Autowired
    private Map<String, ExcelImportHandler> importHandlerMap;

    @Autowired
    private Map<String, ExcelBatchImportHandler> batchImportHandlerMap;

    @Autowired
    private Map<String, ExcelExportHandler> exportHandlerMap;

    public ExcelImportHandler getImportHandler(String identifier) {
        return importHandlerMap.get(identifier);
    }

    public ExcelBatchImportHandler getBatchImportHandler(String identifier) {
        return batchImportHandlerMap.get(identifier);
    }

    public ExcelExportHandler getExportHandler(String identifier) {
        return exportHandlerMap.get(identifier);
    }

}
