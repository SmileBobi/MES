package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.PackageRecordsAddReq;
import cn.com.pinai.center.bean.api.req.PackageRecordsEditReq;
import cn.com.pinai.center.bean.api.req.PackageRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PackageRecordsOutput;
import cn.com.pinai.center.bean.entity.PackageRecordsEntity;
import cn.com.pinai.center.bean.entity.PackageRecordsQueryEntity;
import cn.com.pinai.center.converter.PackageRecordsConverter;
import cn.com.pinai.center.service.PackageRecordsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author pinai
 * @since 2022-04-21 10:03:33
 */
@RestController
@RequestMapping("/center/packageRecords")
@Api(tags = "包装报工记录")
public class PackageRecordsController {

    @Resource
    private PackageRecordsService packageRecordsService;
    @Resource
    private PackageRecordsConverter packageRecordsConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated PackageRecordsAddReq packageRecordsAddReq) {
        PackageRecordsEntity packageRecordsEntity = packageRecordsConverter.packageRecordsDOAddToEntity(packageRecordsAddReq);
        packageRecordsService.add(packageRecordsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated PackageRecordsEditReq packageRecordsEditReq) {
        PackageRecordsEntity packageRecordsEntity = packageRecordsConverter.packageRecordsDOEditToEntity(packageRecordsEditReq);
        packageRecordsService.edit(packageRecordsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<PackageRecordsOutput>> pageQuery(@RequestBody @Validated PackageRecordsPageQueryReq packageRecordsPageQueryReq) {
        PackageRecordsQueryEntity packageRecordsQueryEntity = packageRecordsConverter.packageRecordsDOQueryToEntity(packageRecordsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(packageRecordsPageQueryReq.getPageIndex(), packageRecordsPageQueryReq.getPageSize());
        PageResult<PackageRecordsEntity> pageResult = packageRecordsService.pageQuery(packageRecordsQueryEntity, pageQueryEntity);
        PageResult<PackageRecordsOutput> result = packageRecordsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }


    @ApiOperation(value = "查询未完成的箱号")
    @GetMapping(value = "undonePackageCode")
    public Response<List<PackageRecordsOutput>> undonePackageCode() {
        List<PackageRecordsEntity> list = packageRecordsService.getUndonePackageCode();
        return Response.ok(packageRecordsConverter.entitiesToOutList(list));
    }

    @ApiOperation(value = "所有的包装箱号")
    @GetMapping(value = "allPackageCode")
    public Response<List<PackageRecordsOutput>> allPackageCode() {
        List<PackageRecordsEntity> list = packageRecordsService.allPackageCode();
        return Response.ok(packageRecordsConverter.entitiesToOutList(list));
    }

    @ApiOperation(value = "根据箱号查询箱子信息")
    @PostMapping(value = "getRecordsByPackageCode")
    public Response<PackageRecordsOutput> getPackageRecordsByPackageCode(@RequestParam("packageCode") String packageCode) {
        PackageRecordsEntity entity = packageRecordsService.getRecordsByPackageCode(packageCode);
        return Response.ok(packageRecordsConverter.entityToOut(entity));
    }

    @ApiOperation(value = "根据料号查询未完成的箱号")
    @PostMapping(value = "getUndonePackageCodeByMaterialCode")
    public Response<List<PackageRecordsOutput>> getUndonePackageCodeByMaterialCode(@RequestParam("materialCode") String materialCode) {
        List<PackageRecordsEntity> list = packageRecordsService.getUndonePackageCodeByMaterialCode(materialCode);
        return Response.ok(packageRecordsConverter.entitiesToOutList(list));
    }

}