package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.FactoryLabelAddReq;
import cn.com.pinai.center.bean.api.req.FactoryLabelPageQueryReq;
import cn.com.pinai.center.bean.api.resp.FactoryLabelOutInfo;
import cn.com.pinai.center.bean.entity.FactoryLabelEntity;
import cn.com.pinai.center.bean.entity.FactoryLabelQueryEntity;
import cn.com.pinai.center.bean.entity.TcoFactoryLabelPrintEntity;
import cn.com.pinai.center.bean.entity.WmsPackageInventoryEntity;
import cn.com.pinai.center.constant.EquipmentResponseCode;
import cn.com.pinai.center.constant.WmsResponseCode;
import cn.com.pinai.center.converter.FactoryLabelConverter;
import cn.com.pinai.center.service.FactoryLabelService;
import cn.com.pinai.center.service.WmsService;
import cn.com.pinai.center.wms.WmsResult;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.user.bean.api.req.AuthUserReq;
import cn.com.pinai.user.bean.api.resp.TokenOutInfo;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.util.List;

@RestController
@RequestMapping(value = "/center/factoryLabel")
@Api(tags = "打印厂内标签功能")
public class FactoryLabelController {

    @Resource
    private FactoryLabelConverter factoryLabelConverter;
    @Resource
    private FactoryLabelService factoryLabelService;

    @Resource
    private WmsService wmsService;


    @ApiOperation(value = "新增厂内标签记录")
    @PostMapping(value = "add")
    public Response add(@RequestBody FactoryLabelAddReq factoryLabelAddReq) {
        FactoryLabelEntity factoryLabelEntity = factoryLabelConverter.factoryLabelAddToEntity(factoryLabelAddReq);
        factoryLabelService.add(factoryLabelEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> delete(@RequestParam("packageCode") String packageCode) {
        TokenOutInfo token = getToken();
        if (ObjectUtil.isNull(token)) {
            return Response.ok(false);
        }
        String tokenValue = token.getTokenValue();//获取mes token值
        //根据箱号查询wms库存记录
        WmsResult<WmsPackageInventoryEntity> response = wmsService.getByPackageCode(tokenValue, packageCode);
        WmsPackageInventoryEntity records = response.getData();
        Assert.isNull(records, WmsResponseCode.PACKAGE_IS_IN_WMS, packageCode);
        return Response.ok(factoryLabelService.delete(packageCode));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<FactoryLabelOutInfo>> pageQuery(@RequestBody FactoryLabelPageQueryReq factoryLabelPageQueryReq) {
        FactoryLabelQueryEntity factoryLabelQueryEntity = factoryLabelConverter.factoryLabelQueryToEntity(factoryLabelPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(factoryLabelPageQueryReq.getPageIndex(), factoryLabelPageQueryReq.getPageSize());
        PageResult<FactoryLabelEntity> pageResult = factoryLabelService.pageQuery(factoryLabelQueryEntity, pageQueryEntity);
        PageResult<FactoryLabelOutInfo> customMaterialComparisonOutInfoPageResult = factoryLabelConverter.pageEntityToPageOut(pageResult);
        return Response.ok(customMaterialComparisonOutInfoPageResult);
    }

    @ApiOperation(value = "获取场内标签信息")
    @PostMapping(value = "geOneByFactoryCode")
    public Response<FactoryLabelEntity> geOneByFactoryCode(@RequestParam("factoryCode") @NotBlank(message = "厂内料号不能为空") String factoryCode) {
        return Response.ok(factoryLabelService.geOneByFactoryCode(factoryCode));
    }

    private TokenOutInfo getToken() {
        AuthUserReq param = new AuthUserReq();
        param.setIdentification("18888888888");
        param.setPassword("666666");
        param.setType("10");
        WmsResult token = wmsService.getToken(param);
        if (token != null) {
            return (TokenOutInfo) token.getData();
        } else {
            return null;
        }
    }

}
