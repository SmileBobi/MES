package cn.com.pinai.user.feign;

import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import cn.com.pinai.user.api.resp.EquipmentOutInfo;
import cn.com.pinai.user.api.resp.UserDetailOutInfo;
import cn.com.pinai.user.feign.fallback.UserFallbackFactory;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(value = FeignNameConstants.CENTER, contextId = "EquipmentFeign")
public interface EquipmentFeign {

    @PostMapping(value = "getOutInfoByMachineId")
    @ApiOperation(value = "根据机台编号获取机台信息")
    public Response<EquipmentOutInfo> getOutInfoByEquipmentId(String equipmentId);

}
