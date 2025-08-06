package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.CrackReportFeign;
import cn.com.pinai.center.bean.api.req.CrackDetectionReceiveDataReq;
import cn.com.pinai.center.bean.api.req.CrackOperationReq;
import cn.com.pinai.center.bean.api.req.MaterialProduceReportPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CrackReportOutInfo;
import cn.com.pinai.center.bean.entity.CrackDetectionReceiveDataEntity;
import cn.com.pinai.center.bean.entity.MachineTypeEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.enums.ReportLockStateEnum;
import cn.com.pinai.center.service.CrackReportService;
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
 * @date 2023/08/24 16:23
 */
@RestController
@RequestMapping("/center/crackReport")
@Slf4j
@Api(tags = "开裂检测报工")
public class CrackReportController implements CrackReportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private ESReportService esReportService;
    @Resource
    private MachineTypeServiceI machineTypeServiceI;
    @Resource
    private CrackReportService crackReportService;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    @Override
    public Response<PageResult<CrackReportOutInfo>> pageQuery(MaterialProduceReportPageQueryReq param) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(param);
        materialProduceReportQueryEntity.setReportType(ReportTypeEnum.CRACK.getType());
        PageQueryEntity pageQueryEntity = new PageQueryEntity(param.getPageIndex(), param.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = materialProduceReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<CrackReportOutInfo> result = materialProduceReportService.crackEntityToOutInfo(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "开裂检测列表导出")
    public Response<List<CrackReportOutInfo>> queryList(MaterialProduceReportPageQueryReq queryReq) {
        if (!StringUtils.isNullOrEmpty(queryReq.getMachineTypeId())) {
            MachineTypeEntity entityByMachineTypeName = machineTypeServiceI.getEntityByMachineTypeName(queryReq.getMachineTypeId());
            if (entityByMachineTypeName != null) {
                queryReq.setMachineTypeId(entityByMachineTypeName.getMachineTypeId());
            }
        }
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.materialProduceReportDOQueryToEntity(queryReq);List<MaterialProduceReportEntity> pageResult = new ArrayList<>();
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
        List<CrackReportOutInfo> result = materialProduceReportService.reportListToCrackOutInfos(pageResult);
        return Response.ok(result);
    }

    /**
     * 开裂检测（包含序列号点位表t_material_point）
     * @param data
     * @return
     */
    @ApiOperation(value = "开裂检测拍照系统数据传输")
    @PostMapping("receiveData")
    @ResponseBody
    @LogAnnotation
    public Response receiveData(@RequestBody @Validated CrackDetectionReceiveDataReq data) {
        CrackDetectionReceiveDataEntity entity = materialProduceReportConverter.crackDetectionReqToCCDEntity(data);
        return crackReportService.crackNewReport(entity);
    }

    /**
     * 开裂检测（点位替换图片
     * @param data
     * @return
     */
    @ApiOperation(value = "开裂检测图片替换")
    @PostMapping("replaceImg")
    @ResponseBody
    @LogAnnotation
    public Response replaceImg(@RequestBody @Validated CrackDetectionReceiveDataReq data) {
        CrackDetectionReceiveDataEntity entity = materialProduceReportConverter.crackDetectionReqToCCDEntity(data);
        return crackReportService.replaceImg(entity);
    }

    /**
     * 开裂检测批量锁定
     * @param data
     * @return
     */
    @ApiOperation(value = "开裂检测批量锁定")
    @PostMapping("crackBatchLock")
    @ResponseBody
    @LogAnnotation
    public Response crackBatchLock(@RequestBody @Validated CrackOperationReq data) {
        //return crackReportService.crackBatchOperation(data.getMaterialProductionCodes(), ReportLockStateEnum.LOCKED.getState());
          return crackReportService.crackBatchSave(data.getMaterialProductionCodes());
    }

    /**
     * 开裂检测批量解锁
     * @param data
     * @return
     */
    @ApiOperation(value = "开裂检测批量解锁")
    @PostMapping("crackBatchUnlock")
    @ResponseBody
    @LogAnnotation
    public Response crackBatchUnlock(@RequestBody @Validated CrackOperationReq data) {
        //return crackReportService.crackBatchOperation(data.getMaterialProductionCodes(),ReportLockStateEnum.NOT_LOCK.getState());
        return crackReportService.crackBatchDel(data.getMaterialProductionCodes());
    }

    /**
     * 开裂检测批量解锁
     * @param data
     * @return
     */
    @ApiOperation(value = "开裂检测批量修改结果")
    @PostMapping("crackBatchUpdateResult")
    @ResponseBody
    @LogAnnotation
    public Response crackBatchUpdateResult(@RequestBody @Validated CrackOperationReq data) {
        return crackReportService.crackBatchUpdateResult(data.getMaterialProductionCodes(), OkNgEnum.NG.getCode());
    }
}
