package cn.com.pinai.fm.handler.exp;

import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface ExcelExportHandler<T, Param extends PageQueryRequest> {

    default long getPageSize() {
        return 1000000;
    }
    /**
     * 返回表格对应的实体类
     */
    Class<T> getHeadClass();

    /**
     * 查询入参API
     */
    Class<Param> getParamClass();

    /**
     * 返回导出文件名称
     */
    String getFileName();

    /**
     * 导出数据获取API
     */
    FmExportApi<T, Param> getExportApi();

    /**
     * 获取数据
     */
    default Response<PageResult<T>> getData(Param param) {
        return getExportApi().pageQuery(param);
    }

    /**
     * 优化后的获取数据
     * @param param
     * @return
     */
    default Response<List<T>> getDataList(Param param) {
        return getExportApi().queryList(param);
    }
}
