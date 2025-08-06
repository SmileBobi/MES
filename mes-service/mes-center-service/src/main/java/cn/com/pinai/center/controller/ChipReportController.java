package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.ChipReportFeign;
import cn.com.pinai.center.bean.api.req.ChipReceiveDataReq;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ChipReportOutInfo;
import cn.com.pinai.center.bean.entity.ChipReceiveDataEntity;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.ChipReportService;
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
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author sw
 * @date 2023/10/12 16:23
 */
@RestController
@RequestMapping("/center/ChipReport")
@Slf4j
@Api(tags = "开胶报工")
public class ChipReportController implements ChipReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private ESReportService esReportService;
    @Resource
    private MachineTypeServiceI machineTypeServiceI;
    @Resource
    private ChipReportService chipReportService;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    @Override
    public Response<PageResult<ChipReportOutInfo>> pageQuery(MaterialProduceReportPageQueryReq param) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(param);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.CHIP.getType());
        PageQueryEntity pageQueryEntity = new PageQueryEntity(param.getPageIndex(), param.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = materialProduceReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<ChipReportOutInfo> result = materialProduceReportService.ChipEntityToOutInfo(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "开胶列表导出")
    public Response<List<ChipReportOutInfo>> queryList(MaterialProduceReportPageQueryReq queryReq) {
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);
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
        List<ChipReportOutInfo> result = materialProduceReportService.reportListToChipOutInfos(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "开胶拍照系统数据传输")
    @PostMapping("receiveData")
    @ResponseBody
    @LogAnnotation
    public Response receiveData(@RequestBody @Validated ChipReceiveDataReq data) {
        ChipReceiveDataEntity entity = materialProduceReportConverter.ChipReqToChipEntity(data);
        return chipReportService.ChipReport(entity);
    }
}
