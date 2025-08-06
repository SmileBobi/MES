package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportBlisterBoxReport;
import cn.com.pinai.user.feign.fallback.ExcelImportBlisterBoxReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入吸塑盒报工数据
 *
 * @author sw
 * @date 2022/9/01
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportBlisterBoxReportFeign", fallbackFactory = ExcelImportBlisterBoxReportFallbackFactory.class)
public interface ExcelImportBlisterBoxReportFeign extends FmImportApi<ExcelImportBlisterBoxReport> {

    @Override
    @PostMapping("blisterBoxReport/import")
    Response importSingleData(ExcelImportBlisterBoxReport data);
}


