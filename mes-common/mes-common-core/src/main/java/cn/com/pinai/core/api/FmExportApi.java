package cn.com.pinai.core.api;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface FmExportApi<R, P extends PageQueryRequest> {

    /**
     * 导出
     * @param param
     * @return
     */
    Response<PageResult<R>> pageQuery(@RequestBody P param);

    /**
     * 优化后的导出
     * @param param
     * @return
     */
    Response<List<R>> queryList(@RequestBody P param);

}
