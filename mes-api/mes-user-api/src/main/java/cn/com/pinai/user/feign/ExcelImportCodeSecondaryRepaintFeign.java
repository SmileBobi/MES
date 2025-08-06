package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportCodeRepaint;
import cn.com.pinai.user.api.excel.ExcelImportCodeSecondaryRepaint;
import cn.com.pinai.user.feign.fallback.ExcelImportCCDReportFallbackFactory;
import cn.com.pinai.user.feign.fallback.ExcelImportCodeSecondaryRepaintFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入喷码二次重绘数据
 *
 * @author sw
 * @date 2024/10/31
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportCodeSecondaryRepaintFeign", fallbackFactory = ExcelImportCodeSecondaryRepaintFallbackFactory.class)
public interface ExcelImportCodeSecondaryRepaintFeign extends FmImportApi<ExcelImportCodeSecondaryRepaint> {

    @Override
    @PostMapping("codeSecondaryRepaint/import")
    Response importSingleData(ExcelImportCodeSecondaryRepaint data);
}


