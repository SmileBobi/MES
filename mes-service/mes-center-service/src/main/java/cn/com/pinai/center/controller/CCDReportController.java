package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.CCDReportFeign;
import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.CCDReportOutInfo;
import cn.com.pinai.center.bean.api.resp.ReportCensusOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.*;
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
 * @date 2021/12/20 16:23
 */
@RestController
@RequestMapping("/center/CCDReport")
@Slf4j
@Api(tags = "CCD报工")
public class CCDReportController implements CCDReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private ESReportService esReportService;
    @Resource
    private MachineTypeServiceI machineTypeServiceI;
    @Resource
    private CCDReportService ccdReportService;
    @Resource
    private CrackReportService crackReportService;
    @Resource
    private NTCReportService ntcReportService;
    @Resource
    private ChipReportService chipReportService;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    @Override
    public Response<PageResult<CCDReportOutInfo>> pageQuery(MaterialProduceReportPageQueryReq param) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(param);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.CCD.getType());
        PageQueryEntity pageQueryEntity = new PageQueryEntity(param.getPageIndex(), param.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = materialProduceReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<CCDReportOutInfo> result = materialProduceReportService.CCDEntityToOutInfo(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "CCD列表导出")
    public Response<List<CCDReportOutInfo>> queryList(MaterialProduceReportPageQueryReq queryReq) {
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
        List<CCDReportOutInfo> result = materialProduceReportService.reportListToCCDOutInfos(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "CCD拍照系统数据传输")
    @PostMapping("receiveData")
    @ResponseBody
    @LogAnnotation
    public Response receiveData(@RequestBody @Validated CCDReceiveDataReq data) {
        CCDReceiveDataEntity entity = materialProduceReportConverter.CCDReqToCCDEntity(data);
        return ccdReportService.CCDReport(entity);
    }

    @ApiOperation(value = "CCD拍照系统数据统计")
    @PostMapping("censusData")
    @ResponseBody
    @LogAnnotation
    public Response<ReportCensusOutput> censusData(@RequestBody @Validated CensusDataReq data) {
        CensusDataEntity entity = materialProduceReportConverter.censusReqToEntity(data);
        ReportCensusEntity reportCensusEntity = ccdReportService.CCDCensus(entity);
        return Response.ok(materialProduceReportConverter.censusEntityToOutPut(reportCensusEntity));
    }

    @ApiOperation(value = "报工校验")
    @PostMapping("checkReport")
    @ResponseBody
    @LogAnnotation
    public Response checkReport(@RequestBody @Validated CCDCheckReportDataReq data) {
        CheckReportDataEntity entity = materialProduceReportConverter.checkReqToEntity(data);
        if (ReportTypeEnum.CCD.getType().equals(data.getReportType())) {
            return ccdReportService.checkReport(entity);
        } else if (ReportTypeEnum.CRACK.getType().equals(data.getReportType())) {
            return crackReportService.checkReport(entity);
        } else if (ReportTypeEnum.NTC.getType().equals(data.getReportType())) {
            return ntcReportService.checkReport(entity);
        } else if (ReportTypeEnum.CHIP.getType().equals(data.getReportType())) {
            return chipReportService.checkReport(entity);
        }else if (ReportTypeEnum.SOLDER_PAD.getType().equals(data.getReportType())) {
            return materialProduceReportService.checkSolderPadReport(entity);
        }
        return Response.OK_VOID;
    }

    @ApiOperation(value = "自动化焊接线报工校验")
    @PostMapping("automationCheckReport")
    @LogAnnotation
    public Response<List<CCDAutomationReturnDataEntity>> automationCheckReport(@RequestParam(value = "gaugeCode") String gaugeCode) {

        System.out.println(gaugeCode);
        List<CCDAutomationReturnDataEntity> list = new ArrayList<>();
        CCDAutomationReturnDataEntity entity = new CCDAutomationReturnDataEntity();
        entity.setSequence("HBYB40325A025440A");
        entity.setTag("上");
        list.add(entity);
        entity.setSequence("HBYB40325A025440B");
        entity.setTag("下");
        list.add(entity);

        return Response.ok(list);
    }

    @ApiOperation(value = "自动化焊接线传输数据")
    @PostMapping("automationReceiveData")
    @ResponseBody
    @LogAnnotation
    public Response automationReceiveData(@RequestBody @Validated CCDAutomationReceiveDataReq data) {

        TfofCCDReportEntity entity = materialProduceReportConverter.CCDAutomationReceiveDataReqToCCDEntity(data);
        return ccdReportService.CCDNewReport(entity);

    }
}
