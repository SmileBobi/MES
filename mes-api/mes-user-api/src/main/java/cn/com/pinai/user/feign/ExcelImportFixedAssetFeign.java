package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportFixedAsset;
import cn.com.pinai.user.feign.fallback.ExcelImportCrackReportFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入固定资产卡片数据
 *
 * @author sw
 * @date 2023/12/27
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportFixedAssetFeign", fallbackFactory = ExcelImportCrackReportFallbackFactory.class)
public interface ExcelImportFixedAssetFeign extends FmImportApi<ExcelImportFixedAsset> {

    @Override
    @PostMapping("fixedAsset/import")
    Response importSingleData(ExcelImportFixedAsset data);
}


