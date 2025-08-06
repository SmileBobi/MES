package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportCCDReport;
import cn.com.pinai.user.api.excel.ExcelImportPackageReport;
import cn.com.pinai.user.feign.fallback.ExcelImportCCDReportFallbackFactory;
import cn.com.pinai.user.feign.fallback.ExcelImportPackageReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入包装报工数据
 *
 * @author sw
 * @date 2022/9/06
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportPackageReportFeign", fallbackFactory = ExcelImportPackageReportFallbackFactory.class)
public interface ExcelImportPackageReportFeign extends FmImportApi<ExcelImportPackageReport> {

    @Override
    @PostMapping("PackageReport/import")
    Response importSingleData(ExcelImportPackageReport data);
}


