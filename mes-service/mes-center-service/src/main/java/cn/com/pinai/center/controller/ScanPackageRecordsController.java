package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.ScanPackageRecordsAddReq;
import cn.com.pinai.center.bean.api.req.ScanPackageRecordsEditReq;
import cn.com.pinai.center.bean.api.req.ScanPackageRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ScanPackageRecordsOutput;
import cn.com.pinai.center.bean.entity.ScanPackageRecordsEntity;
import cn.com.pinai.center.bean.entity.ScanPackageRecordsQueryEntity;
import cn.com.pinai.center.converter.ScanPackageRecordsConverter;
import cn.com.pinai.center.service.ScanPackageRecordsService;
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
@RequestMapping("/center/scanPackageRecords")
@Api(tags = "扫码报工箱号记录")
public class ScanPackageRecordsController {

    @Resource
    private ScanPackageRecordsService packageRecordsService;
    @Resource
    private ScanPackageRecordsConverter packageRecordsConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated ScanPackageRecordsAddReq packageRecordsAddReq) {
        ScanPackageRecordsEntity packageRecordsEntity = packageRecordsConverter.packageRecordsDOAddToEntity(packageRecordsAddReq);
        packageRecordsService.add(packageRecordsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated ScanPackageRecordsEditReq packageRecordsEditReq) {
        ScanPackageRecordsEntity packageRecordsEntity = packageRecordsConverter.packageRecordsDOEditToEntity(packageRecordsEditReq);
        packageRecordsService.edit(packageRecordsEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<ScanPackageRecordsOutput>> pageQuery(@RequestBody @Validated ScanPackageRecordsPageQueryReq packageRecordsPageQueryReq) {
        ScanPackageRecordsQueryEntity packageRecordsQueryEntity = packageRecordsConverter.packageRecordsDOQueryToEntity(packageRecordsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(packageRecordsPageQueryReq.getPageIndex(), packageRecordsPageQueryReq.getPageSize());
        PageResult<ScanPackageRecordsEntity> pageResult = packageRecordsService.pageQuery(packageRecordsQueryEntity, pageQueryEntity);
        PageResult<ScanPackageRecordsOutput> result = packageRecordsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }


    @ApiOperation(value = "根据箱号查询箱子信息")
    @PostMapping(value = "getRecordsByPackageCode")
    public Response<ScanPackageRecordsOutput> getPackageRecordsByPackageCode(@RequestParam("packageCode") String packageCode) {
        ScanPackageRecordsEntity entity = packageRecordsService.getRecordsByPackageCode(packageCode);
        return Response.ok(packageRecordsConverter.entityToOut(entity));
    }

    @ApiOperation(value = "根据料号查询未完成的箱号")
    @PostMapping(value = "getUndonePackageCodeByMaterialCode")
    public Response<List<ScanPackageRecordsOutput>> getUndonePackageCodeByMaterialCode(@RequestParam("materialCode") String materialCode) {
        List<ScanPackageRecordsEntity> list = packageRecordsService.getUndonePackageCodeByMaterialCode(materialCode);
        return Response.ok(packageRecordsConverter.entitiesToOutList(list));
    }

}