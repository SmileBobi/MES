package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportSolderPadInspectionReport;
import cn.com.pinai.user.feign.fallback.ExcelImportSolderPadInspectionReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入焊接校验报工数据
 *
 * @author ljz
 * @date 2022/9/05
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportSolderPadInspectionReportFeign", fallbackFactory = ExcelImportSolderPadInspectionReportFallbackFactory.class)
public interface ExcelImportSolderPadInspectionReportFeign extends FmImportApi<ExcelImportSolderPadInspectionReport> {

    @Override
    @PostMapping("PressFitReport/import")
    Response importSingleData(ExcelImportSolderPadInspectionReport data);
}


