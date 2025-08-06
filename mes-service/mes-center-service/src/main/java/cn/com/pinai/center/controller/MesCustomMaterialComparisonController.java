package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.FactoryLabelAddReq;
import cn.com.pinai.center.bean.api.req.MesCustomMaterialComparisonAddReq;
import cn.com.pinai.center.bean.api.req.MesCustomMaterialComparisonEditReq;
import cn.com.pinai.center.bean.api.req.MesCustomMaterialComparisonPageQueryReq;
import cn.com.pinai.center.bean.api.resp.MesCustomMaterialComparisonOutInfo;
import cn.com.pinai.center.bean.entity.FactoryLabelEntity;
import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonEntity;
import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonQueryEntity;
import cn.com.pinai.center.constant.MesLabelResponseCode;
import cn.com.pinai.center.converter.FactoryLabelConverter;
import cn.com.pinai.center.converter.MesCustomMaterialComparisonConverter;
import cn.com.pinai.center.service.FactoryLabelService;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.center.service.MesCustomMaterialComparisonService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.service.helper.IdGenerator;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping(value = "/center/customMaterialComparison")
@Api(tags = "客户物料对照功能")
public class MesCustomMaterialComparisonController {

    @Resource
    private MesCustomMaterialComparisonConverter customMaterialComparisonConverter;
    @Resource
    private MesCustomMaterialComparisonService customMaterialComparisonService;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private IdGenerator idGenerator;
    @Resource
    private FactoryLabelService factoryLabelService;
    @Resource
    private FactoryLabelConverter factoryLabelConverter;


    @ApiOperation(value = "新增客户物料对照记录")
    @PostMapping(value = "add")
    public Response add(@RequestBody MesCustomMaterialComparisonAddReq customMaterialComparisonAddReq) {
        MesCustomMaterialComparisonEntity customMaterialComparisonEntity = customMaterialComparisonConverter.customMaterialComparisonAddToEntity(customMaterialComparisonAddReq);
        customMaterialComparisonService.add(customMaterialComparisonEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑客户物料对照记录")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody MesCustomMaterialComparisonEditReq customMaterialComparisonEditReq) {
        MesCustomMaterialComparisonEntity customMaterialComparisonEntity = customMaterialComparisonConverter.customMaterialComparisonEditToEntity(customMaterialComparisonEditReq);
        customMaterialComparisonService.edit(customMaterialComparisonEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除客户物料对照记录")
    @PostMapping(value = "delete")
    public Response delete(@RequestParam(value = "serialNumber") String serialNumber) {
        customMaterialComparisonService.delete(serialNumber);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<MesCustomMaterialComparisonOutInfo>> pageQuery(@RequestBody MesCustomMaterialComparisonPageQueryReq customMaterialComparisonPageQueryReq) {
        MesCustomMaterialComparisonQueryEntity customMaterialComparisonQueryEntity = customMaterialComparisonConverter.customMaterialComparisonQueryToEntity(customMaterialComparisonPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(customMaterialComparisonPageQueryReq.getPageIndex(), customMaterialComparisonPageQueryReq.getPageSize());
        PageResult<MesCustomMaterialComparisonEntity> pageResult = customMaterialComparisonService.pageQuery(customMaterialComparisonQueryEntity, pageQueryEntity);
        PageResult<MesCustomMaterialComparisonOutInfo> customMaterialComparisonOutInfoPageResult = customMaterialComparisonConverter.pageEntityToPageOut(pageResult);
        return Response.ok(customMaterialComparisonOutInfoPageResult);
    }

    @ApiOperation(value = "根据厂内料号查询对照关系")
    @PostMapping("getDetailByFactoryMaterialNumber")
    public Response<List<MesCustomMaterialComparisonOutInfo>> getDetailByFactoryMaterialNumber(@RequestParam(value = "factoryMaterialNumber") @NotBlank(message = "厂内料号不能为空") String factoryMaterialNumber) {
        List<MesCustomMaterialComparisonEntity> customMaterialComparisonEntityList = customMaterialComparisonService.getDetailByFactoryMaterialNumber(factoryMaterialNumber);
        return Response.ok(customMaterialComparisonConverter.entitiesToOutList(customMaterialComparisonEntityList));
    }

    @ApiOperation(value = "根据客户编码和厂内料号查询对照关系")
    @PostMapping("getDetail")
    public Response<MesCustomMaterialComparisonOutInfo> getDetail(@RequestParam(value = "customId") String customId, @RequestParam(value = "factoryMaterialNumber") @NotBlank(message = "厂内料号不能为空") String factoryMaterialNumber) {
        MesCustomMaterialComparisonEntity customMaterialComparisonEntity = customMaterialComparisonService.getDetail(customId, factoryMaterialNumber);
        return Response.ok(customMaterialComparisonConverter.entityToOut(customMaterialComparisonEntity));
    }

    @ApiOperation(value = "根据边缪获取对照关系")
    @PostMapping("getBySerialNumber")
    public Response<MesCustomMaterialComparisonOutInfo> getBySerialNumber(@RequestParam(value = "serialNumber") @NotBlank(message = "编码不能为空") String serialNumber) {
        MesCustomMaterialComparisonEntity detail = customMaterialComparisonService.getDetail(serialNumber);
        return Response.ok(customMaterialComparisonConverter.entityToOut(detail));
    }

    @ApiOperation(value = "获取打印标签信息(包装报工和列表打印)")
    @PostMapping("getPackageNumberDetails")
    public Response<MesCustomMaterialComparisonOutInfo> getPackageNumberDetails(@RequestParam(value = "materialCode") @NotBlank(message = "料号不能为空") String materialCode, @RequestParam(value = "packageNumber") @NotBlank(message = "箱号编码不能为空") String packageNumber, @RequestParam(value = "customId") @NotBlank(message = "客户ID不能为空") String customId) throws ParseException {
        MesCustomMaterialComparisonEntity entity = customMaterialComparisonService.getPackageNumberByMaterialCode(materialCode, packageNumber, customId);
//        MaterialProduceReportEntity currentReport = materialProduceReportService.getFirstProductionByPackageCode(packageNumber);
//        // 根据产品喷码规则获取喷码日期（2101、1907、1908的规则）
//        Date date = customMaterialComparisonService.getDateByProductionCode(currentReport.getMaterialProductionCode(), currentReport.getMaterialCode());
        // 日期改为与打印时间一致
        DateTime date = DateUtil.offsetHour(new Date(), -8);
        entity.setCreateTime(date);
        return Response.ok(customMaterialComparisonConverter.entityToOut(entity));
    }

    @ApiOperation(value = "获取打印标签信息(打印厂内标签)")
    @PostMapping("getPackageNumberDetail")
    public Response<List<String>> getPackageNumberDetail(@RequestBody FactoryLabelAddReq factoryLabelAddReq) {
        FactoryLabelEntity factoryLabelEntity = factoryLabelConverter.factoryLabelAddToEntity(factoryLabelAddReq);
        factoryLabelEntity.setProductionDate(DateHelper.addOneDay(factoryLabelEntity.getProductionDate()));
        String materialCode = factoryLabelEntity.getFactoryMaterialNumber();
        String customId = factoryLabelEntity.getCustomId();
        String quantity = String.valueOf(factoryLabelEntity.getQuantity());
        String dc = factoryLabelEntity.getDc();
        // 查询该料号是否有对应的客户物料对照关系
        MesCustomMaterialComparisonEntity entity = customMaterialComparisonService.getOneByMaterialCode(customId, materialCode);
        Assert.notNull(entity, MesLabelResponseCode.CUSTOM_MATERIAL_COMPARISON_NOTEXISTS, materialCode);
        List<String> packageNumberList = new ArrayList<>();
        for (int i = 0; i < factoryLabelAddReq.getPrintNum(); i++) {
            String packageNumber = idGenerator.generatorFactoryLabelCode(materialCode, new Date(), factoryLabelEntity.getProductionLine(), quantity, dc);
            // 添加厂内标签打印记录
            factoryLabelEntity.setCustomMaterialNumber(entity.getCustomMaterialNumber());
            factoryLabelEntity.setPackageCode(packageNumber);
            factoryLabelService.add(factoryLabelEntity);
            packageNumberList.add(packageNumber);
            if (i == factoryLabelAddReq.getPrintNum() - 1) {
                // 更新客户物料对照表最后一次打印的箱号
                customMaterialComparisonService.updateByMaterialCode(materialCode, packageNumber, customId);
            }
        }
        return Response.ok(packageNumberList);
    }

    @ApiOperation(value = "根据客户料号查询对照关系")
    @PostMapping("getDetailByCustomMaterialNumber")
    public Response<List<MesCustomMaterialComparisonOutInfo>> getDetailByCustomMaterialNumber(@RequestParam(value = "customMaterialNumber") @NotBlank(message = "客户料号不能为空") String customMaterialNumber) {
        List<MesCustomMaterialComparisonEntity> customMaterialComparisonEntityList = customMaterialComparisonService.getDetailByCustomMaterialNumber(customMaterialNumber);
        return Response.ok(customMaterialComparisonConverter.entitiesToOutList(customMaterialComparisonEntityList));
    }
}
