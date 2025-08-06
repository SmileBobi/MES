package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.DefectiveProductRepairAddReq;
import cn.com.pinai.center.bean.api.req.DefectiveProductRepairPageQueryReq;
import cn.com.pinai.center.bean.api.resp.DefectiveProductRepairOutInfo;
import cn.com.pinai.center.bean.entity.DefectiveProductRepairEntity;
import cn.com.pinai.center.bean.entity.DefectiveProductRepairQueryEntity;
import cn.com.pinai.center.converter.DefectiveProductRepairConverter;
import cn.com.pinai.center.service.DefectiveProductRepairService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping(value = "/center/defectiveProductRepair")
@Api(tags = "不良品维修列表功能")
public class DefectiveProductRepairController {

    @Resource
    private DefectiveProductRepairConverter converter;
    @Resource
    private DefectiveProductRepairService service;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    @LogAnnotation
    public Response add(@RequestBody @Validated DefectiveProductRepairAddReq defectiveProductRepairAddReq) {
        DefectiveProductRepairEntity defectiveProductRepairEntity = converter.defectiveProductRepairAddToEntity(defectiveProductRepairAddReq);
        return Response.ok(service.add(defectiveProductRepairEntity));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(service.delete(id));
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<DefectiveProductRepairOutInfo>> pageQuery(@RequestBody DefectiveProductRepairPageQueryReq queryReq) {
        DefectiveProductRepairQueryEntity queryEntity = converter.defectiveProductRepairQueryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<DefectiveProductRepairEntity> pageResult = service.pageQuery(queryEntity, pageQueryEntity);
        PageResult<DefectiveProductRepairOutInfo> result = converter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

}