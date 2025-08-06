package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.WorkProcedureAddReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureHandleReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureQueryReq;
import cn.com.pinai.center.bean.api.req.WorkProcedureUpdateReq;
import cn.com.pinai.center.bean.entity.WorkProcedureEntity;
import cn.com.pinai.center.bean.entity.WorkProcedureImportEntity;
import cn.com.pinai.center.converter.WorkProcedureConverter;
import cn.com.pinai.center.service.WorkProcedureServicel;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportWorkProcedure;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.WorkProcedureOutInfo;
import cn.com.pinai.user.feign.ExcelImportWorkProcedureFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * @author sw
 * @date 2021/12/30 14:53
 */
@RestController
@RequestMapping("/center/workProcedure")
@Api(tags = "工序管理")
@Slf4j
public class WorkProcedureController implements ExcelImportWorkProcedureFeign {

    @Resource
    private WorkProcedureServicel workProcedureServicel;

    @Resource
    private WorkProcedureConverter workProcedureConverter;

    @Override
    public Response importSingleData(ExcelImportWorkProcedure data) {
        WorkProcedureImportEntity entity = workProcedureConverter.importDataToEntity(data);
        return workProcedureServicel.importSave(entity);
    }

    @ApiOperation(value = "工序列表查询")
    @PostMapping("pageQuery")
    @ResponseBody
    public Response<PageResult<WorkProcedureOutInfo>> pageQuery(@RequestBody @Validated WorkProcedureQueryReq workProcedureQueryReq){
        return Response.ok(workProcedureServicel.workProcedureQuery(workProcedureQueryReq));
    }

    @ApiOperation(value = "工序新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response<WorkProcedureOutInfo> add(@RequestBody @Validated WorkProcedureAddReq workProcedureAddReq) {
        return Response.ok(workProcedureServicel.addWorkProcedure(workProcedureAddReq));
    }

    @ApiOperation(value = "工序编辑")
    @PostMapping(value = "edit")
    @LogAnnotation
    public Response<WorkProcedureOutInfo> update(@RequestBody @Validated WorkProcedureUpdateReq workProcedureUpdateReq) {
        return Response.ok(workProcedureServicel.updateWorkProcedure(workProcedureUpdateReq));
    }

    @ApiOperation(value = "工序处理（审核,反审核,删除）")
    @PostMapping(value = "handle")
    @LogAnnotation
    public Response<HandleResultOutInfo> delete(@RequestBody @Validated WorkProcedureHandleReq factoryHandleReq) {
        return Response.ok(workProcedureServicel.handleWorkProcedure(factoryHandleReq));
    }

    @ApiOperation(value = "查询所有工序")
    @GetMapping(value = "queryAll")
    public Response<List<WorkProcedureOutInfo>> queryAll() {
        return Response.ok(workProcedureServicel.workProcedureQueryAll());
    }

    @ApiOperation(value = "查询工序详情")
    @GetMapping(value = "detail")
    public Response<WorkProcedureOutInfo> detail(@RequestParam("procedureCode") String procedureCode) {
        WorkProcedureEntity workProcedureEntity = workProcedureServicel.detail(procedureCode);
        return Response.ok(workProcedureConverter.entityToOut(workProcedureEntity));
    }

    @ApiOperation("通过物料编码查询工序")
    @GetMapping(value = "queryByMaterialCode")
    public Response<List<WorkProcedureOutInfo>> queryByMaterialCode(@RequestParam("materialCode") String materialCode){
        return Response.ok(workProcedureServicel.queryByMaterialCode(materialCode));
    }

}
