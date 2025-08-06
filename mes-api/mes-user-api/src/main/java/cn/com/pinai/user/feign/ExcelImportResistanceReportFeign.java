package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportResistanceReport;
import cn.com.pinai.user.feign.fallback.ExcelImportResistanceReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入电阻报工数据
 *
 * @author sw
 * @date 2022/9/01
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportResistanceReportFeign", fallbackFactory = ExcelImportResistanceReportFallbackFactory.class)
public interface ExcelImportResistanceReportFeign extends FmImportApi<ExcelImportResistanceReport> {

    @Override
    @PostMapping("ResistanceReport/import")
    Response importSingleData(ExcelImportResistanceReport data);
}


