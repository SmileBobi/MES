package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.InspectionReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.InspectionReportOutput;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.InspectionReportConverter;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.center.service.MachineTypeServiceI;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/center/report")
@Api(tags = "总检报工")
public class InspectionReportController implements InspectionReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Resource
    private InspectionReportConverter inspectionReportConverter;

    @Resource
    private MachineTypeServiceI machineTypeServiceI;

    @Resource
    private ESReportService esReportService;

    @Override
    @ApiOperation(value = "总检报工分页查询")
    @PostMapping(value = "inspectionReportPageQuery")
    public Response<PageResult<InspectionReportOutput>> pageQuery(MaterialProduceReportPageQueryReq materialProduceReportPageQueryReq) {
        if (!StringUtils.isNullOrEmpty(materialProduceReportPageQueryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(materialProduceReportPageQueryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                materialProduceReportPageQueryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(materialProduceReportPageQueryReq);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.INSPECTION.getType());
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialProduceReportPageQueryReq.getPageIndex(), materialProduceReportPageQueryReq.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = materialProduceReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<InspectionReportOutput> result = inspectionReportConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "总检报工导出")
    public Response<List<InspectionReportOutput>> queryList(MaterialProduceReportPageQueryReq queryReq) {
//        if (!StringUtils.isNullOrEmpty(materialProduceReportPageQueryReq.getMachineTypeId())) {
//            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(materialProduceReportPageQueryReq.getMachineTypeId());
//            if (entityByMachineTypeName != null) {
//                materialProduceReportPageQueryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
//            }
//        }
//        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(materialProduceReportPageQueryReq);
//        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.INSPECTION.getType());
//        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialProduceReportPageQueryReq.getPageIndex(), materialProduceReportPageQueryReq.getPageSize());
//        List<MaterialProduceReportEntity> pageResult = materialProduceReportService.queryList(materialProduceReportQueryEntity, pageQueryEntity);
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);
        //List<MaterialProduceReportEntity> pageResult = esReportService.queryList(materialProduceReportQueryEntity,Boolean.FALSE);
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
        List<InspectionReportOutput> result = materialProduceReportService.reportListToInspectionOutInfos(pageResult);
        return Response.ok(result);
    }

}
