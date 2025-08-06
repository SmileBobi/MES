package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.TcoFeedingPrintRecordAddReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingPrintRecordQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingPrintRecordOutInfo;
import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordQueryEntity;
import cn.com.pinai.center.constant.TcoFeedingRelationResponseCode;
import cn.com.pinai.center.converter.TcoFeedingPrintRecordConverter;
import cn.com.pinai.center.service.TcoFeedingPrintRecordService;
import cn.com.pinai.center.service.TcoFeedingService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.helper.IdGenerator;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * TCO投料打印记录
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@RestController
@RequestMapping(value = "feedingPrintRecord")
@Slf4j
@Api(tags = "TCO投料打印记录管理")
public class TcoFeedingPrintRecordController {

    @Resource
    private TcoFeedingPrintRecordService tcoFeedingPrintRecordService;
    @Resource
    private TcoFeedingPrintRecordConverter feedingConverter;
    @Resource
    private IdGenerator idGenerator;
    @Resource
    private TcoFeedingService tcoFeedingService;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response<TcoFeedingPrintRecordEntity> add(@Validated @RequestBody TcoFeedingPrintRecordAddReq req) {
        TcoFeedingPrintRecordEntity entity = feedingConverter.addReqToFeeding(req);
        // 校验本次打印数量不能超过剩余可打印数
        TcoFeedingEntity tcoFeedingEntity = tcoFeedingService.getOneById(req.getFeedingId());
        Assert.isFalse(entity.getCount() > (tcoFeedingEntity.getCount() - tcoFeedingEntity.getPrintedQuantity()), TcoFeedingRelationResponseCode.MORE_PRINT_QUANTITY);
        // 默认等于数量字段
        entity.setResidueCount(entity.getCount());
        String qrCode = idGenerator.getFeedingLabelCode(entity.getFinishedProductMaterialCode(), entity.getCopperPlateModel(), entity.getPrintTime(), entity.getMaterialCode(), entity.getClasses(), entity.getCount());
        entity.setQrCode(qrCode);
        entity.setShipmentItemNo(tcoFeedingEntity.getShipmentItemNo());
        tcoFeedingPrintRecordService.add(entity);
        // tco投料累加打印数量
        tcoFeedingService.addPrintQuantity(req.getFeedingId(), entity.getCount());
        return Response.ok(entity);
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    @ApiOperation(value = "修改")
    public Response edit(@Validated @RequestBody TcoFeedingPrintRecordAddReq req) {
        TcoFeedingPrintRecordEntity entity = feedingConverter.addReqToFeeding(req);
        Assert.isFalse(entity.getDeductionOfRemainingQuantity() > entity.getCount(), TcoFeedingRelationResponseCode.MORE_PRINT_COUNT);
        // 增加联动： 当已消耗数量增加时，剩余数量减少（即剩余数量=数量减去已消耗数量）
        entity.setResidueCount(entity.getCount() - entity.getDeductionOfRemainingQuantity());
        tcoFeedingPrintRecordService.edit(entity);
        // 增加联动： TCO-投料页面已消耗数量也增加，反之亦然(TCO投料已消耗数量 = TCO投料已消耗数量 - 旧的打印记录已消耗数量 + 新的打印记录已消耗数量)
        // 查出已消耗数量总和（不包含本次修改的）
        Integer deductionOfRemainingQuantity = tcoFeedingPrintRecordService.getDeductionOfRemainingQuantityByFeedingId(entity.getFeedingId(),entity.getId());
        TcoFeedingEntity tcoFeedingEntity = tcoFeedingService.getOneById(req.getFeedingId());
        tcoFeedingEntity.setDeductionOfRemainingQuantity(deductionOfRemainingQuantity + entity.getDeductionOfRemainingQuantity());
        tcoFeedingService.update(tcoFeedingEntity);
        return Response.OK_VOID;
    }


    @PostMapping(value = "rePrint")
    @LogAnnotation
    @ApiOperation(value = "补录打印")
    public Response rePrint(@RequestParam("id") String id) {
        // 打印次数+1
        tcoFeedingPrintRecordService.incrementNumber(id);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response delete(@RequestParam("id") String id) {
        tcoFeedingPrintRecordService.delete(id);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<TcoFeedingPrintRecordOutInfo>> pageQuery(@Validated @RequestBody TcoFeedingPrintRecordQueryReq req) {
        TcoFeedingPrintRecordQueryEntity entity = feedingConverter.feedingQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<TcoFeedingPrintRecordEntity> pageResult = tcoFeedingPrintRecordService.pageQuery(entity, pageQueryEntity);
        PageResult<TcoFeedingPrintRecordOutInfo> page = feedingConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

}
