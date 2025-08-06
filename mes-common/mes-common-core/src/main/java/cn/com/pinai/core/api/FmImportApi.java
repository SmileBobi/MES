package cn.com.pinai.core.api;

import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;

public interface FmImportApi<T> {

    @LogAnnotation
    Response importSingleData(T data);

}
