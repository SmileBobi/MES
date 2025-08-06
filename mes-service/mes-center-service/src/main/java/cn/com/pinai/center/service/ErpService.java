package cn.com.pinai.center.service;

import cn.com.pinai.center.erp.*;
import com.dtflys.forest.annotation.*;

import java.util.List;

/**
 * erp接口调用
 */
@Address(host = "192.168.200.241",port = "80")
public interface ErpService {
    /**
     * 获取U9授权码
     * clientid=0001
     * clientsecret=49102669f39642d0a9e1de8a288a74cf
     * @return 授权码
     */
    @Get("/u9c/webapi/OAuth2/GetAuthorizeCode?clientid=0001&clientsecret=49102669f39642d0a9e1de8a288a74cf")
    ErpResult<String> getAuthCode();

    /**
     * 获取U9Token信息
     * @param code
     * @return
     */
    @Get("/u9c/webapi/OAuth2/Login?userCode=hejun&entcode=004&orgcode=101&code={0}")
    ErpResult<String> getToken(String code);

    /**
     * 获取U9生产订单信息
     * @param token
     * @return
     */
    @Post(
        url = "http://192.168.200.241/u9c/webapi/MODoc/Query",
        headers = {
                "token:${token}",
                "Content-Type:application/json"
        }
    )
    ErpResult getOrder(@Var("token")String token,@Body List<OrderVo> order);

    @Post(
            url = "http://192.168.200.241/u9c/webapi/ItemMaster/Query",
            headers = {
                    "token:${token}",
                    "Content-Type:application/json"
            }
    )
    ErpResult<List<ItemDto>> getItemMaster(@Var("token")String token,@Body List<ItemMasterReq> itemMasters);
    /**
     * 工艺路线
     * @param token
     * @param routingVoList
     * @return
     */
    @Post(
            url = "http://192.168.200.241/u9c/webapi/Routing/Query",
            headers = {
                    "token:${token}",
                    "Content-Type:application/json"
            }
    )
    ErpResult getRouting(@Var("token")String token,List<RoutingVo> routingVoList);

    @Post(
            url = "http://192.168.200.241/u9c/webapi/Customer/Query",
            headers = {
                    "token:${token}",
                    "Content-Type:application/json"
            }
    )
    ErpResult getCustomer(@Var("token")String token, List<CustomerVo> customerVoList);


}
