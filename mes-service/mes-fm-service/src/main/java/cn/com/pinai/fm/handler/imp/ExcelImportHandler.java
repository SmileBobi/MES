package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;

public interface ExcelImportHandler<T> {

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
    FmImportApi<T> getImportApi();

    /**
     * 保存数据，返回失败的数据
     */
    default Response saveData(T data) {
        return getImportApi().importSingleData(data);
    }

}
