package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.AddWorkshopReq;
import cn.com.pinai.center.bean.api.req.UpdateWorkshopReq;
import cn.com.pinai.center.bean.api.req.WorkshopQueryReq;
import cn.com.pinai.center.bean.api.resp.WorkshopOutInfo;
import cn.com.pinai.center.bean.entity.WorkshopEntity;
import cn.com.pinai.center.bean.entity.WorkshopQueryEntity;
import cn.com.pinai.center.converter.WorkshopConverter;
import cn.com.pinai.center.service.WorkshopServiceI;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.req.BatchRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.BatchHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 车间控制器
 *
 * @author pinai
 * @date 2021/12/17
 */
@RestController
@RequestMapping(value = "workshop")
@Slf4j
@Api(tags = "车间管理")
public class WorkshopController {

    @Autowired
    private WorkshopServiceI workshopService;

    @Resource
    private WorkshopConverter workshopConverter;

    @Resource
    private BatchHelper batchHelper;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response addWorkshop(@Validated @RequestBody AddWorkshopReq req) {
        WorkshopEntity entity = workshopConverter.addReqToWorkshop(req);
        workshopService.add(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    @ApiOperation(value = "修改")
    public Response updateWorkshop(@Validated @RequestBody UpdateWorkshopReq req) {
        WorkshopEntity entity = workshopConverter.updateReqToWorkshop(req);
        workshopService.edit(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response deleteWorkshop(@RequestParam("workshopId") String workshopId) {
        workshopService.delete(workshopId);
        return Response.OK_VOID;
    }

    @GetMapping(value = "allWorkshop")
    @ApiOperation(value = "所有车间")
    public Response<List<WorkshopOutInfo>> allWorkshop() {
        List<WorkshopEntity> entityList = workshopService.allWorkshop();
        return Response.ok(workshopConverter.entitiesToOutList(entityList));
    }

    @PostMapping(value = "pageQuery")
    public Response<PageResult<WorkshopOutInfo>> pageQuery(@Validated @RequestBody WorkshopQueryReq req) {
        WorkshopQueryEntity entity = workshopConverter.workshopQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<WorkshopEntity> pageResult = workshopService.pageQuery(entity, pageQueryEntity);
        PageResult<WorkshopOutInfo> page = workshopConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    public Response batchHandle(@RequestBody @Validated BatchRequest req) {
        BatchEntity batchEntity = workshopConverter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.WORK_SHOP.getType(), batchEntity);
        return Response.ok(handleEntity);
    }

}
