package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmBatchImportApi;
import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportPullTestData;
import cn.com.pinai.user.api.excel.ExcelImportTorsionTestData;
import cn.com.pinai.user.feign.fallback.ExcelImportTorsionTestDataFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

/**
 * excel导入物料
 *
 * @author sw
 * @date 2021/12/30
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportTorsionTestDataFeign", fallbackFactory = ExcelImportTorsionTestDataFallbackFactory.class)
public interface ExcelImportTorsionTestDataFeign extends FmBatchImportApi<ExcelImportTorsionTestData> {

    @Override
    @PostMapping("import")
    Response importSingleBatchData(@RequestBody BatchImportRequest<ExcelImportTorsionTestData> batchImportRequest);
}


