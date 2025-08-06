package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportAppearanceReport;
import cn.com.pinai.user.feign.fallback.ExcelImportInspectionReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入总检报工数据
 *
 * @author sw
 * @date 2022/9/05
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportAppearanceReportFeign", fallbackFactory = ExcelImportInspectionReportFallbackFactory.class)
public interface ExcelImportAppearanceReportFeign extends FmImportApi<ExcelImportAppearanceReport> {

    @Override
    @PostMapping("appearanceReport/import")
    Response importSingleData(ExcelImportAppearanceReport data);
}


