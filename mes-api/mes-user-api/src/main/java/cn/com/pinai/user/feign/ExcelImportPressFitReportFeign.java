package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportPressFitReport;
import cn.com.pinai.user.feign.fallback.ExcelImportLaserReportFallbackFactory;
import cn.com.pinai.user.feign.fallback.ExcelImportPressFitReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入激光焊接报工数据
 *
 * @author sw
 * @date 2022/9/05
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportPressFitReportFeign", fallbackFactory = ExcelImportPressFitReportFallbackFactory.class)
public interface ExcelImportPressFitReportFeign extends FmImportApi<ExcelImportPressFitReport> {

    @Override
    @PostMapping("PressFitReport/import")
    Response importSingleData(ExcelImportPressFitReport data);
}


