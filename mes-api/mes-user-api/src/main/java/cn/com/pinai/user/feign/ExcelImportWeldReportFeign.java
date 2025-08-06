package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportCCDReport;
import cn.com.pinai.user.api.excel.ExcelImportWeldReport;
import cn.com.pinai.user.feign.fallback.ExcelImportCCDReportFallbackFactory;
import cn.com.pinai.user.feign.fallback.ExcelImportWeldReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入焊接报工数据
 *
 * @author sw
 * @date 2022/9/05
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportWeldReportFeign", fallbackFactory = ExcelImportWeldReportFallbackFactory.class)
public interface ExcelImportWeldReportFeign extends FmImportApi<ExcelImportWeldReport> {

    @Override
    @PostMapping("WeldReport/import")
    Response importSingleData(ExcelImportWeldReport data);
}


