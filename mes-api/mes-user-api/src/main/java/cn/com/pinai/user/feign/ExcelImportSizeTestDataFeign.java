package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmBatchImportApi;
import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportSizeTestData;
import cn.com.pinai.user.feign.fallback.ExcelImportSizeTestDataFallbackFactory;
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
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportSizeTestDataFeign", fallbackFactory = ExcelImportSizeTestDataFallbackFactory.class)
public interface ExcelImportSizeTestDataFeign extends FmBatchImportApi<ExcelImportSizeTestData> {

    @Override
    @PostMapping("/import")
    Response importSingleBatchData(@RequestBody BatchImportRequest<ExcelImportSizeTestData> batchImportRequest);
}


