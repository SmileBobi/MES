package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.WmsPackageInventoryEntity;
import cn.com.pinai.center.wms.WmsResult;
import cn.com.pinai.user.bean.api.req.AuthUserReq;
import cn.com.pinai.user.bean.api.resp.TokenOutInfo;
import com.dtflys.forest.annotation.*;
import org.springframework.context.annotation.ComponentScan;


import java.util.List;

/**
 * wms接口调用
 */
@Address(host = "192.168.202.235",port = "9082")
public interface WmsService {

    /**
     * 获取MesToken信息
     * @param
     * @return
     */
    @Post(  url = "/user/auth/login",
            headers = {
            "Content-Type:application/json"
        }
    )
    WmsResult<TokenOutInfo> getToken(@Body AuthUserReq param);

    @Get(
            url = "/business/packageInventory/getByPackageCode?packageCode={1}",
            headers = {
                    "token:${token}",
                    "Content-Type:application/x-www-form-urlencoded"
            }
    )
    WmsResult<WmsPackageInventoryEntity> getByPackageCode(@Var("token")String token, @Body("packageCode") String packageCode);



}
