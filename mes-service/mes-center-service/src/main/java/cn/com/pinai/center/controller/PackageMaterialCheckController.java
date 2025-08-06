package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.PackageMaterialCheckAddReq;
import cn.com.pinai.center.bean.api.req.PackageMaterialCheckEditReq;
import cn.com.pinai.center.bean.api.req.PackageMaterialCheckPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PackageMaterialCheckOutInfo;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MesCustomMaterialComparisonEntity;
import cn.com.pinai.center.bean.entity.PackageMaterialCheckEntity;
import cn.com.pinai.center.bean.entity.PackageMaterialCheckQueryEntity;
import cn.com.pinai.center.constant.MesLabelResponseCode;
import cn.com.pinai.center.converter.PackageMaterialCheckConverter;
import cn.com.pinai.center.repository.MaterialProduceReportRepository;
import cn.com.pinai.center.repository.MesCustomMaterialComparisonRepository;
import cn.com.pinai.center.service.PackageMaterialCheckService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping(value = "/center/packageMaterialCheck")
@Api(tags = "物料箱号校验功能")
public class PackageMaterialCheckController {

    @Resource
    private PackageMaterialCheckConverter packageMaterialCheckConverter;
    @Resource
    private PackageMaterialCheckService packageMaterialCheckService;
    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;
    @Resource
    private MesCustomMaterialComparisonRepository customMaterialComparisonRepository;

    @ApiOperation(value = "新增物料箱号校验记录")
    @PostMapping(value = "add")
    public Response add(@RequestBody PackageMaterialCheckAddReq packageMaterialCheckAddReq) {
        PackageMaterialCheckEntity packageMaterialCheckEntity = packageMaterialCheckConverter.packageMaterialCheckAddToEntity(packageMaterialCheckAddReq);
        // 内外箱标签条码不一致时提示（大弹框强提示）：外箱标签与内箱标签不一致，请检查！
        if (!packageMaterialCheckEntity.getInnerBoxLabel().equals(packageMaterialCheckEntity.getOuterBoxLabel())) {
            return Response.fail(MesLabelResponseCode.PACKAGE_LABEL_DIFFERENT, null);
        }
        // 对应物料不一致时提示（大弹框强提示）：包装箱及物料对应厂内料号不一致，请检查！
        // 内外箱对应的料号
        String materialCode = customMaterialComparisonRepository.getInfoByPrintNumber(packageMaterialCheckEntity.getInnerBoxLabel());
        if (!packageMaterialCheckEntity.getMaterialCode().equals(materialCode)) {
            return Response.fail(MesLabelResponseCode.PACKAGE_MATERIALCODE_DIFFERENT, null);
        }
        // 校验该序列号是否在该箱内，不在则提示该序列号与箱号编码不一致
        if (ObjectUtil.isNull(materialProduceReportRepository.getOneByConditions(packageMaterialCheckEntity.getSerialNumber(), packageMaterialCheckEntity.getInnerBoxLabel()))) {
            return Response.fail(MesLabelResponseCode.PACKAGE_SERIALNUMBER_DIFFERENT, null);
        }
        packageMaterialCheckService.add(packageMaterialCheckEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑物料箱号校验记录")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody PackageMaterialCheckEditReq packageMaterialCheckEditReq) {
        PackageMaterialCheckEntity packageMaterialCheckEntity = packageMaterialCheckConverter.packageMaterialCheckEditToEntity(packageMaterialCheckEditReq);
        packageMaterialCheckService.edit(packageMaterialCheckEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除物料箱号校验记录")
    @PostMapping(value = "delete")
    public Response delete(@RequestParam(value = "serialNumber") String serialNumber) {
        packageMaterialCheckService.delete(serialNumber);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<PackageMaterialCheckOutInfo>> pageQuery(@RequestBody PackageMaterialCheckPageQueryReq packageMaterialCheckPageQueryReq) {
        PackageMaterialCheckQueryEntity customMaterialComparisonQueryEntity = packageMaterialCheckConverter.packageMaterialCheckQueryToEntity(packageMaterialCheckPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(packageMaterialCheckPageQueryReq.getPageIndex(), packageMaterialCheckPageQueryReq.getPageSize());
        PageResult<PackageMaterialCheckEntity> pageResult = packageMaterialCheckService.pageQuery(customMaterialComparisonQueryEntity, pageQueryEntity);
        PageResult<PackageMaterialCheckOutInfo> customMaterialComparisonOutInfoPageResult = packageMaterialCheckConverter.pageEntityToPageOut(pageResult);
        return Response.ok(customMaterialComparisonOutInfoPageResult);
    }

    @PostMapping(value = "getOrderDetail")
    @ApiOperation(value = "根据产品序列号获取报工信息")
    public Response<MaterialProduceReportEntity> getOrderDetail(@RequestParam(value = "serialNumber") String serialNumber) {
        return Response.ok(materialProduceReportRepository.productionCodeQueryReport(serialNumber));
    }

    @PostMapping(value = "getCustomDetail")
    @ApiOperation(value = "根据标签获取客户信息")
    public Response<MesCustomMaterialComparisonEntity> getCustomDetail(@RequestParam(value = "printNumber") String printNumber) {
        return Response.ok(customMaterialComparisonRepository.getOneByPrintNumber(printNumber));
    }
}
