package cn.com.pinai.user.feign;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.excel.ExcelImportTcoGaugeMachine;
import cn.com.pinai.user.feign.fallback.ExcelImportTcoGaugeMachineFallbackFactory;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * excel导入TCO治具与机种关联表数据
 *
 * @author ljz
 * @date 2024/11/18
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "ExcelImportTcoGaugeMachineFeign", fallbackFactory = ExcelImportTcoGaugeMachineFallbackFactory.class)
public interface ExcelImportTcoGaugeMachineFeign extends FmImportApi<ExcelImportTcoGaugeMachine> {

    @Override
    @PostMapping("tcoGaugeMachine/import")
    Response importSingleData(ExcelImportTcoGaugeMachine data);
}


