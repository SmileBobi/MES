package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.ShutdownCleanMaterialQueryReq;
import cn.com.pinai.center.bean.api.resp.ShutdownCleanMaterialOutInfo;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "ShutdownCleanMaterialFeign")
public interface ShutdownCleanMaterialFeign extends FmExportApi<ShutdownCleanMaterialOutInfo, ShutdownCleanMaterialQueryReq> {


}
