package cn.com.pinai.core.api;

import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface FmBatchImportApi<T> {

    @LogAnnotation
    Response importSingleBatchData(BatchImportRequest<T> batchImportRequest);

}
