package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.WeldReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.req.WeldBeforeReportReq;
import cn.com.pinai.center.bean.api.resp.TcoLotOutInfo;
import cn.com.pinai.center.bean.api.resp.WeldReportOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.converter.WeldReportConverter;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.center.service.MachineTypeServiceI;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import com.dtflys.forest.annotation.Get;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/center/report")
@Api(tags = "焊接报工")
public class WeldReportController implements WeldReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private WeldReportConverter weldReportConverter;
    @Resource
    private ESReportService esReportService;
    @Resource
    private MachineTypeServiceI machineTypeServiceI;

    @Override
    @ApiOperation(value = "焊接报工分页查询")
    @PostMapping(value = "weldPageQuery")
    public Response<PageResult<WeldReportOutInfo>> pageQuery(MaterialProduceReportPageQueryReq materialProduceReportPageQueryReq) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(materialProduceReportPageQueryReq);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.SOLDERING.getType());
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialProduceReportPageQueryReq.getPageIndex(), materialProduceReportPageQueryReq.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = materialProduceReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<WeldReportOutInfo> result = weldReportConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "焊接报工导出")
    public Response<List<WeldReportOutInfo>> queryList(MaterialProduceReportPageQueryReq queryReq) {
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);
//        List<MaterialProduceReportEntity> pageResult = esReportService.queryList(materialProduceReportQueryEntity, Boolean.TRUE);
//        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.SOLDERING.getType());
//        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
//        List<MaterialProduceReportEntity> pageResult = materialProduceReportService.queryList(materialProduceReportQueryEntity,pageQueryEntity);
        List<MaterialProduceReportEntity> pageResult = new ArrayList<>();
        // 导出数量为50w,超出50w不让导
        int pageSize = 100000;
        int searchCount = 0;
        for (int pageIndex = 0; pageIndex < 5; pageIndex++) {
            searchCount = pageSize * pageIndex + pageSize;
            List<MaterialProduceReportEntity> materialProduceReportEntities = esReportService.queryExportList(materialProduceReportQueryEntity, pageIndex, pageSize);
            pageResult.addAll(materialProduceReportEntities);
            if (pageResult.size() < searchCount) {
                break;
            }
        }
        List<WeldReportOutInfo> result = materialProduceReportService.reportListToWeldOutInfos(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "3514焊接线焊接前报工")
    @PostMapping(value = "weldBeforeReport")
    @LogAnnotation
    public Response weldBeforeReport(@RequestBody @Validated WeldBeforeReportReq weldBeforeReportReq) {
        WeldBeforeReportEntity weldBeforeReportEntity = materialProduceReportConverter.weldBeforeReqToEntity(weldBeforeReportReq);
        return materialProduceReportService.weldBeforeReport(weldBeforeReportEntity);
    }


    @ApiOperation(value = "3514焊接线焊接前报工校验")
    @PostMapping(value = "weldBeforeCheck")
    @LogAnnotation
    public Response weldBeforeCheck(@RequestBody @Validated WeldBeforeReportReq weldBeforeReportReq) {
        WeldBeforeReportEntity weldBeforeReportEntity = materialProduceReportConverter.weldBeforeReqToEntity(weldBeforeReportReq);
        return materialProduceReportService.weldBeforeCheck(weldBeforeReportEntity);
    }

    @ApiOperation(value = "检索TcoLot字段")
    @GetMapping(value = "queryTcoLotList")
    @LogAnnotation
    public Response<List<TcoLotOutInfo>> queryTcoLotList(@ApiParam(value = "订单编号", required = true) @RequestParam("orderId") String orderId) {
        return Response.ok(materialProduceReportService.queryTcoLotList(orderId));
    }
}
