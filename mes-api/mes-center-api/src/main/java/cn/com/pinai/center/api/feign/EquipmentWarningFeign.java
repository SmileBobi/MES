package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.EquipmentWarningPageQueryReq;
import cn.com.pinai.center.bean.api.resp.EquipmentWarningOutput;
import cn.com.pinai.core.api.FmExportApi;
import cn.com.pinai.core.constant.FeignNameConstants;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "EquipmentWarningFeign")
public interface EquipmentWarningFeign extends FmExportApi<EquipmentWarningOutput, EquipmentWarningPageQueryReq> {


}
