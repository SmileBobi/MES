package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportMaterial;
import cn.com.pinai.user.api.excel.ExcelImportPreProcessOrderRelation;
import cn.com.pinai.user.feign.fallback.ExcelImportMaterialFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入物料
 *
 * @author sw
 * @date 2021/12/30
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportPreProcessOrderRelationFeign", fallbackFactory = ExcelImportMaterialFallbackFactory.class)
public interface ExcelImportPreProcessOrderRelationFeign extends FmImportApi<ExcelImportPreProcessOrderRelation> {

    @Override
    @PostMapping("preProcessOrderRelation/import")
    Response importSingleData(ExcelImportPreProcessOrderRelation data);
}


