package cn.com.pinai.center.controller;

import cn.com.pinai.center.erp.*;
import cn.com.pinai.center.service.ErpService;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

@RestController
@Api(tags = "ERP数据同步服务")
@RequestMapping("/erp")
public class ErpController {
    @Resource
    private ErpService erpService;

    /**
     * 获取订单信息
     * @param orderVoList
     * @return
     */
    @PostMapping("/getProductOrder")
    @ApiOperation(value = "获取erp生产订单信息")
    public Response getProductOrders(@RequestBody List<OrderVo> orderVoList ){
        //获取token
        String token= getToken();
        if(StringUtils.isBlank(token)){
            return Response.ok("获取token失败");
        }
        //订单
        ErpResult order = erpService.getOrder(token,orderVoList);
        return Response.ok(order);
    }

    @PostMapping("/getItemMaster")
    @ApiOperation(value = "获取物料信息")
    public Response getItemMaster(@RequestBody List<ItemMasterReq> req){
        //获取token
        String token= getToken();
        if(StringUtils.isBlank(token)){
            return Response.ok("获取token失败");
        }
        ErpResult<List<ItemDto>> item = erpService.getItemMaster(token, req);
        return Response.ok(item);
    }
    /**
     * 获取工艺路线信息
     * [
     *     {"Org": {
     *       "ID": 1002208160000304,
     *       "OrgCode": "101"
     *     },
     *     "ItemMaster": {
     *       "ID": 1002209280144083,
     *       "OrgCode": "101",
     *       "Code": "10C03-02879"
     *     }}
     * ]
     *
     * @return
     */
    @PostMapping("/getRouting")
    @ApiOperation(value = "获取erp工艺路线信息")
    public Response getRouting(@RequestBody List<RoutingVo> routingVoList){
        String token= getToken();
        if(StringUtils.isBlank(token)){
            return Response.ok("获取token失败");
        }
        ErpResult routing = erpService.getRouting(token,routingVoList);
        return Response.ok(routing);
    }

    @PostMapping("/getCustomer")
    @ApiOperation(value = "获取erp客户信息")
    public Response getCustomer(@RequestBody List<CustomerVo> customerVoList){
        String token= getToken();
        if(StringUtils.isBlank(token)){
            return Response.ok("获取token失败");
        }
        ErpResult customer = erpService.getCustomer(token,customerVoList);
        return Response.ok(customer);
    }
    private String getToken(){
        ErpResult result = erpService.getAuthCode();
        if(result!=null){
            ErpResult token = erpService.getToken((String) result.getData());
            if(token!=null){
                return (String) token.getData();
            }else{
                return null;
            }
        }else {
            return null;
        }
    }
}
