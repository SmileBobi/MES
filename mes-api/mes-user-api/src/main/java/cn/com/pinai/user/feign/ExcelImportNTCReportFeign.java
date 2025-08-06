package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportNTCReport;
import cn.com.pinai.user.feign.fallback.ExcelImportNTCReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入NTC报工数据
 *
 * @author sw
 * @date 2023/10/07
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportNTCReportFeign", fallbackFactory = ExcelImportNTCReportFallbackFactory.class)
public interface ExcelImportNTCReportFeign extends FmImportApi<ExcelImportNTCReport> {

    @Override
    @PostMapping("NTCReport/import")
    Response importSingleData(ExcelImportNTCReport data);
}


