package cn.com.pinai.center.api.feign;

import cn.com.pinai.center.bean.api.req.EquipmentOperationAddReq;
import cn.com.pinai.center.bean.api.resp.EquipmentOperationOutput;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 设备操作
 *
 * @author pinai
 * @date 2022/01/11
 */
@FeignClient(value = FeignNameConstants.CENTER, contextId = "EquipmentOperationFeign")
public interface EquipmentOperationFeign {


    @PostMapping(value = "create")
    @ApiOperation(value = "创建机台绑定操作")
    public Response<EquipmentOperationOutput> create(EquipmentOperationAddReq operationAddReq);

    @PostMapping(value = "unbind")
    @ApiOperation(value = "机台解绑操作")
    public Response unbind(@RequestParam("operationId") String operationId);

    @PostMapping(value = "getEquipmentOperation")
    @ApiOperation(value = "通过用户编号获取机台操作")
    public Response<EquipmentOperationOutput> getEquipmentOperationByUserId(@RequestParam("userId") String userId);
}
