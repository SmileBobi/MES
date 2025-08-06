package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportWorkProcedure;
import cn.com.pinai.user.feign.fallback.ExcelImportWorkProcedureFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入物料
 *
 * @author sw
 * @date 2021/12/30
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportWorkProcedureFeign", fallbackFactory = ExcelImportWorkProcedureFallbackFactory.class)
public interface ExcelImportWorkProcedureFeign extends FmImportApi<ExcelImportWorkProcedure> {

    @Override
    @PostMapping("workProcedure/import")
    Response importSingleData(ExcelImportWorkProcedure data);
}


