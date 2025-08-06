package cn.com.pinai.log.controller;


import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.*;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.LaserReportConverter;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.converter.PackageReportConverter;
import cn.com.pinai.center.converter.WeldReportConverter;
import cn.com.pinai.center.service.MachineTypeServiceI;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.log.service.ESReportService;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * <p>
 * 报工表 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-01-19 21:02:32
 */
@RestController
@RequestMapping("/center/EsReport")
@Api(tags = "ES报工")
public class ESReportController {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private ESReportService esReportService;
    @Resource
    private MachineTypeServiceI machineTypeServiceI;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private WeldReportConverter weldReportConverter;
    @Resource
    private LaserReportConverter laserReportConverter;
    @Resource
    private PackageReportConverter packageReportConverter;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response pageQuery(@RequestBody @Validated MaterialProduceReportPageQueryReq queryReq) {
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(queryReq.getPageIndex(), queryReq.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = esReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        if(ReportTypeEnum.SOLDERING.getType().equals(queryReq.getReportType())){
            PageResult<WeldReportOutInfo> result = weldReportConverter.pageEntityToPageOut(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.CCD.getType().equals(queryReq.getReportType())) {
            PageResult<CCDReportOutInfo> result = materialProduceReportService.CCDEntityToOutInfo(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.LASER.getType().equals(queryReq.getReportType())) {
            PageResult<LaserReportOutput> result = laserReportConverter.pageEntityToPageOut(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.RESISTOR.getType().equals(queryReq.getReportType())) {
            PageResult<ResistanceReportOutput> result = materialProduceReportService.detailsPageQuery(pageResult);
            return Response.ok(result);
        }
        if (ReportTypeEnum.PACK.getType().equals(queryReq.getReportType())) {
            PageResult<PackageReportOutInfo> result = packageReportConverter.pageEntityToPageOut(pageResult);
            return Response.ok(result);
        }

        return Response.OK_VOID;
    }

}