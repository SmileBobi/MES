package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportChipReport;
import cn.com.pinai.user.feign.fallback.ExcelImportChipReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入CCD报工数据
 *
 * @author sw
 * @date 2022/9/01
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportChipReportFeign", fallbackFactory = ExcelImportChipReportFallbackFactory.class)
public interface ExcelImportChipReportFeign extends FmImportApi<ExcelImportChipReport> {

    @Override
    @PostMapping("ChipReport/import")
    Response importSingleData(ExcelImportChipReport data);
}


