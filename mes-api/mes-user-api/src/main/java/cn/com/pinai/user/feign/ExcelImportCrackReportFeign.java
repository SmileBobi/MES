package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportCrackReport;
import cn.com.pinai.user.feign.fallback.ExcelImportCrackReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入开裂检测报工数据
 *
 * @author sw
 * @date 2022/9/01
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportCrackReportFeign", fallbackFactory = ExcelImportCrackReportFallbackFactory.class)
public interface ExcelImportCrackReportFeign extends FmImportApi<ExcelImportCrackReport> {

    @Override
    @PostMapping("crackReport/import")
    Response importSingleData(ExcelImportCrackReport data);
}


