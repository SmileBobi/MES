package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmBatchImportApi;
import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportProcessRoute;
import cn.com.pinai.user.feign.fallback.ExcelImportProcessRouteFallbackFactory;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

/**
 * excel导入物料
 *
 * @author sw
 * @date 2021/12/30
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportProcessRouteFeign", fallbackFactory = ExcelImportProcessRouteFallbackFactory.class)
public interface ExcelImportProcessRouteFeign extends FmBatchImportApi<ExcelImportProcessRoute> {

    @Override
    @PostMapping("processRoute/import")
    Response importSingleBatchData(@RequestBody BatchImportRequest<ExcelImportProcessRoute> batchImportRequest);
}


