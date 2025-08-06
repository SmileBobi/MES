package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmBatchImportApi;
import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface ExcelBatchImportHandler<T> {

    /**
     * 表头行数，默认1行
     */
    default int getHeadRowCount() {
        return 1;
    }

    /**
     * 返回表格对应的实体类
     */
    Class<T> getHeadClass();

    /**
     * 获取登录API
     */
    FmBatchImportApi<T> getBatchImportApi();

    /**
     * 保存数据，返回失败的数据
     */
    default Response saveBatchData(List<T> data, Integer importType) {
        BatchImportRequest<T> batchImportRequest = new BatchImportRequest<>(data, importType);
        return getBatchImportApi().importSingleBatchData(batchImportRequest);
    }

}
