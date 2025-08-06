package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportCodeRepaint;
import cn.com.pinai.user.feign.fallback.ExcelImportCodeRepaintFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入喷码重绘数据
 *
 * @author sw
 * @date 2022/9/14
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportCodeRepaintFeign", fallbackFactory = ExcelImportCodeRepaintFallbackFactory.class)
public interface ExcelImportCodeRepaintFeign extends FmImportApi<ExcelImportCodeRepaint> {

    @Override
    @PostMapping("codeRepaint/import")
    Response importSingleData(ExcelImportCodeRepaint data);
}


