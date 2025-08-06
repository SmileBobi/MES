package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.SolderPadInspectionReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.req.SolderPadInspectionReportReq;
import cn.com.pinai.center.bean.api.resp.SolderPadInspectionReportOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.converter.SolderPadInspectionReportConverter;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.center.service.MachineTypeServiceI;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * 焊盘检验报工
 * @author ljz
 * @date 2024/04/11
 */
@RestController
@RequestMapping("/center/solderPadInspection")
@Slf4j
@Api(tags = "焊盘检验管理")
public class SolderPadInspectionReportController implements SolderPadInspectionReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private ESReportService esReportService;
    @Resource
    private MachineTypeServiceI machineTypeServiceI;
    @Resource
    private SolderPadInspectionReportConverter solderPadInspectionReportConverter;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    @Override
    public Response<PageResult<SolderPadInspectionReportOutput>> pageQuery(MaterialProduceReportPageQueryReq param) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(param);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.SOLDER_PAD.getType());
        PageQueryEntity pageQueryEntity = new PageQueryEntity(param.getPageIndex(), param.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = materialProduceReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<SolderPadInspectionReportOutput> result = solderPadInspectionReportConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "焊盘检验列表导出")
    public Response<List<SolderPadInspectionReportOutput>> queryList(MaterialProduceReportPageQueryReq queryReq) {
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.SOLDER_PAD.getType());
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
        List<SolderPadInspectionReportOutput> result = solderPadInspectionReportConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "焊盘检验报工")
    @PostMapping(value = "solderPadInspectionReport")
    @LogAnnotation
    public Response solderPadInspectionReport(@RequestBody SolderPadInspectionReportReq data) {
        SoldPadInspectionReceiveDataEntity entity = materialProduceReportConverter.solderPadReportReqToEntity(data);
        return materialProduceReportService.solderPadReport(entity);
    }
}
