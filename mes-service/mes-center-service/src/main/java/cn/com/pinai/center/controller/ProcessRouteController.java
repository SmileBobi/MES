package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.ProcessRouteAddReq;
import cn.com.pinai.center.bean.api.req.ProcessRouteEditReq;
import cn.com.pinai.center.bean.api.req.ProcessRouteHandleReq;
import cn.com.pinai.center.bean.api.req.ProcessRoutePageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProcessRouteOutput;
import cn.com.pinai.center.bean.entity.ProcessRouteEditEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteImportEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteQueryEntity;
import cn.com.pinai.center.converter.ProcessRouteConverter;
import cn.com.pinai.center.service.ProcessRouteService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.req.BatchImportRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportProcessRoute;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.feign.ExcelImportProcessRouteFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author
 * @since 2022-01-04 10:46:23
 */
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/processRoute")
// TODO:定义API
@Api(tags = "工艺路线管理")
@Slf4j
public class ProcessRouteController implements ExcelImportProcessRouteFeign {

    @Resource
    private ProcessRouteService processRouteService;
    @Resource
    private ProcessRouteConverter processRouteConverter;

    @Override
    @LogAnnotation
    public Response<String> importSingleBatchData(BatchImportRequest<ExcelImportProcessRoute> batchImportRequest) {
        List<ProcessRouteImportEntity> entities = processRouteConverter.importDatasToEntitys(batchImportRequest.getData());
        return processRouteService.importSave(entities,batchImportRequest.getImportType());
    }

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated ProcessRouteAddReq processRouteAddReq) {
        ProcessRouteEntity processRouteEntity = processRouteConverter.processRouteDOAddToEntity
                (processRouteAddReq);
        processRouteService.add(processRouteEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response edit(@RequestBody @Validated ProcessRouteEditReq ProcessRouteEditReq) {
        ProcessRouteEditEntity processRouteEntity = processRouteConverter.processRouteReqToEidtEntity(ProcessRouteEditReq);
        return processRouteService.edit(processRouteEntity);
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<ProcessRouteOutput>> pageQuery(@RequestBody @Validated ProcessRoutePageQueryReq processRoutePageQueryReq) {
        ProcessRouteQueryEntity processRouteQueryEntity = processRouteConverter.processRouteDOQueryToEntity(processRoutePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(processRoutePageQueryReq.getPageIndex(), processRoutePageQueryReq.getPageSize());
        PageResult<ProcessRouteEntity> pageResult = processRouteService.pageQuery(processRouteQueryEntity,pageQueryEntity);
        PageResult<ProcessRouteOutput> result = processRouteConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "根据物料编码查找工艺")
    @GetMapping(value = "detailByMaterialCode")
    public Response<ProcessRouteOutput> detail(@RequestParam("materialCode") String materialCode) {
        ProcessRouteEntity processRouteEntity = processRouteService.detail(materialCode);
        return Response.ok(processRouteConverter.entityToOut(processRouteEntity));
    }

    @ApiOperation(value = "物料处理（审核,反审核,删除）")
    @PostMapping(value = "handle")
    @LogAnnotation
    public Response<HandleResultOutInfo> handle(@RequestBody @Validated ProcessRouteHandleReq processRouteHandleReq) {
        return Response.ok(processRouteService.handleProcessRoute(processRouteHandleReq));
    }


}