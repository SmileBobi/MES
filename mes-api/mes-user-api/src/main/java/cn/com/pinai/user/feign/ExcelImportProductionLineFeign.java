package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportProductionLineOrder;
import cn.com.pinai.user.feign.fallback.ExcelImportProductionLineFallbackFactory;
import cn.com.pinai.user.feign.fallback.ExcelImportTestFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入生产线
 *
 * @author pinai
 * @date 2021/12/23
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportProductionLineFeign", fallbackFactory = ExcelImportProductionLineFallbackFactory.class)
public interface ExcelImportProductionLineFeign extends FmImportApi<ExcelImportProductionLineOrder> {

    @Override
    @PostMapping("productionLine/import")
    Response importSingleData(ExcelImportProductionLineOrder data);
}


