package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportCCDReport;
import cn.com.pinai.user.feign.fallback.ExcelImportCCDReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入CCD报工数据
 *
 * @author sw
 * @date 2022/9/01
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportCCDReportFeign", fallbackFactory = ExcelImportCCDReportFallbackFactory.class)
public interface ExcelImportCCDReportFeign extends FmImportApi<ExcelImportCCDReport> {

    @Override
    @PostMapping("CCDReport/import")
    Response importSingleData(ExcelImportCCDReport data);
}


