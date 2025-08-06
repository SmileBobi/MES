package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.ResistanceReportFeign;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ResistanceReportOutput;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.center.bean.entity.ResistanceReceiveDataEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.center.service.MachineTypeServiceI;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.center.service.ResistanceReportService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author sw
 * @date 2021/12/20 16:23
 */
@RestController
@RequestMapping("/center/resistanceReport")
@Api(tags = "电阻报工")
@Slf4j
public class ResistanceReportController implements ResistanceReportFeign {

    @Resource
    private MaterialProduceReportService materialProduceReportService;

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;

    @Resource
    private ResistanceReportService resistanceReportService;

    @Resource
    private ESReportService esReportService;

    @Resource
    private MachineTypeServiceI machineTypeServiceI;

    @ApiOperation(value = "电阻数据传输")
    @PostMapping("receiveData")
    @LogAnnotation
    public Response receiveData(@RequestBody @Validated ResistanceReceiveDataEntity receiveDataEntity) {
        log.info("entity:[{}]", receiveDataEntity);
        resistanceReportService.resistanceReport(receiveDataEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    @Override
    public Response<PageResult<ResistanceReportOutput>> pageQuery(@RequestBody @Validated MaterialProduceReportPageQueryReq materialProduceReportPageQueryReq) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(materialProduceReportPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(materialProduceReportPageQueryReq.getPageIndex(), materialProduceReportPageQueryReq.getPageSize());
        PageResult<MaterialProduceReportEntity> materialProduceReportEntityPageResult = materialProduceReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<ResistanceReportOutput> pageResult = materialProduceReportService.detailsPageQuery(materialProduceReportEntityPageResult);
        return Response.ok(pageResult);
    }

    @Override
    @ApiOperation(value = "电阻列表导出")
    public Response<List<ResistanceReportOutput>> queryList(MaterialProduceReportPageQueryReq queryReq) {
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);
//        List<MaterialProduceReportEntity> pageResult = esReportService.queryList(materialProduceReportQueryEntity,Boolean.TRUE);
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
        List<ResistanceReportOutput> result = materialProduceReportService.reportEntitysToResistanceOuts(pageResult);
        return Response.ok(result);
    }
}
