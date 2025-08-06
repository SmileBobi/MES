package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.LaserReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.LaserReportOutput;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.LaserReportConverter;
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
@Api(tags = "激光焊接报工")
public class LaserReportController implements LaserReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Resource
    private LaserReportConverter laserReportConverter;

    @Resource
    private MachineTypeServiceI machineTypeServiceI;

    @Resource
    private ESReportService esReportService;

    @Override
    @ApiOperation(value = "激光焊接报工分页查询")
    @PostMapping(value = "laserReportPageQuery")
    public Response<PageResult<LaserReportOutput>> pageQuery(MaterialProduceReportPageQueryReq materialProduceReportPageQueryReq) {
        if (!StringUtils.isNullOrEmpty(materialProduceReportPageQueryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(materialProduceReportPageQueryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                materialProduceReportPageQueryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(materialProduceReportPageQueryReq);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.LASER.getType());
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialProduceReportPageQueryReq.getPageIndex(), materialProduceReportPageQueryReq.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = materialProduceReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<LaserReportOutput> result = laserReportConverter.pageEntityToPageOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "激光焊接报工导出")
    public Response<List<LaserReportOutput>> queryList(MaterialProduceReportPageQueryReq materialProduceReportPageQueryReq) {
        if (!StringUtils.isNullOrEmpty(materialProduceReportPageQueryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(materialProduceReportPageQueryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                materialProduceReportPageQueryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(materialProduceReportPageQueryReq);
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
        List<LaserReportOutput> result = laserReportConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

}
