package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.repository.ReportLockRepository;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.center.utils.DataCleanUtils;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import com.alibaba.excel.EasyExcel;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/dataModifyOpen")
@Slf4j
@Api(tags = "A手动修改数据")
public class DataModifyController {

    @Resource
    private MaterialProduceReportService tTempService;
    @Resource
    private ESReportService eSReportService;
    @Resource
    private ReportLockRepository reportLockRepository;

    @ApiImplicitParams({
            @ApiImplicitParam(name = "file", value = "文件流对象,接收数组格式", required = true, dataType = "MultipartFile", dataTypeClass = MultipartFile.class, paramType = "query"),
            @ApiImplicitParam(name = "oldMaterialCode", value = "替换前的料号", required = true),
            @ApiImplicitParam(name = "newMaterialCode", value = "需要替换后的料号", required = true),
            @ApiImplicitParam(name = "orderId", value = "需要替换后的订单号", required = true)
    })
    @PostMapping(value = "/replacePackage")
    @ApiOperation(value = "旧箱号替换为新箱号")
    @LogAnnotation
    public Response<List<String>> replacePackage(@RequestParam("file") MultipartFile file,
                                                 @RequestParam("oldMaterialCode") @NotBlank(message = "替换前的料号不能为空") String oldMaterialCode,
                                                 @RequestParam("newMaterialCode") @NotBlank(message = "需要替换后的料号不能为空") String newMaterialCode,
                                                 @RequestParam("orderId") @NotBlank(message = "需要替换后的订单号不能为空") String orderId) {
        List<String> msg = new ArrayList<>();
        //判断上传的文件不是excel文件
        if (file == null || file.isEmpty()) {
            Assert.isFalse(true, BasicDataResponseCode.FILE_NOT_EXISTS);
        }
        try {
            InputStream inputStream = file.getInputStream();
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<ModifyPackageDataEntity> reportDataList = EasyExcel.read(inputStream).head(ModifyPackageDataEntity.class).sheet().doReadSync();
            for (int i = 0; i < reportDataList.size(); i++) {
                String oldPackageCode = reportDataList.get(i).getPackageCode();
                // 修改后的箱号
                String packageCode = oldPackageCode.replace(oldMaterialCode, newMaterialCode);
                // 更新箱子
                try {
                    String sequence_name = packageCode.substring(0, packageCode.length() - 4);
                    String value = packageCode.substring(packageCode.length() - 4, packageCode.length());
                    // 查一下修改后的箱号是否存在，若存在，先查一下流水号到几了，流水号在此基础上往后加1
                    boolean flag = tTempService.countBySql("select count(1) from t_package_records where package_code='" + packageCode + "'") > 0;
                    while (flag) {
                        value = String.format("%04d", Integer.valueOf(value) + 1);
                        packageCode = sequence_name + value;
                        flag = tTempService.countBySql("select count(1) from t_package_records where package_code='" + packageCode + "'") > 0;
                    }

                    tTempService.updateTableBySql("update t_package_records SET package_code='" + packageCode + "',material_code='" + newMaterialCode + "' where package_code='" + oldPackageCode + "' ");
                    tTempService.updateTableBySql("update t_box_number_management SET box_number='" + packageCode + "' where box_number='" + oldPackageCode + "' ");

                    MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
                    materialProduceReportQueryEntity.setPackageCode(oldPackageCode);
                    List<MaterialProduceReportEntity> materialProduceReportEntities = eSReportService.queryList(materialProduceReportQueryEntity, Boolean.FALSE);
                    for (int j = 0; j < materialProduceReportEntities.size(); j++) {
                        MaterialProduceReportEntity temp = materialProduceReportEntities.get(j);
                        String tableName = DataCleanUtils.getTableName(temp.getMaterialProductionCode());
                        tTempService.updateTableBySql("update " + tableName + " SET material_code='" + newMaterialCode + "',order_id='" + orderId + "' where material_production_code='" + temp.getMaterialProductionCode() + "' ");
                        //tTempService.updateTableBySql("update " + tableName + " SET package_code='" + packageCode + "'  where  report_type='1004' and unbind_sign=0 and material_production_code='" + temp.getMaterialProductionCode() + "' ");
                        tTempService.updateTableBySql("update t_material_product SET package_type='" + packageCode + "',material_code='" + newMaterialCode + "',order_id='" + orderId + "' where material_product_code='" + temp.getMaterialProductionCode() + "' ");
                        // 删除包装报工信息
                        tTempService.updateTableBySql("delete from " + tableName + " where report_type='1004' and material_production_code='" + temp.getMaterialProductionCode() + "' ");
                        tTempService.updateTableBySql("delete from t_product_production_records where material_product_code='" + temp.getMaterialProductionCode() + "' ");
                    }
                    log.info("修改前的箱号----" + oldPackageCode + ";修改后的箱号----" + packageCode);
                    log.error("修改前的箱号----" + oldPackageCode + ";修改后的箱号----" + packageCode);
                    msg.add("修改前的箱号----" + oldPackageCode + ";修改后的箱号----" + packageCode);
                } catch (Exception e) {
                    log.error(e.getMessage());
                } finally {

                }

            }
        } catch (Exception e) {
            // 处理异常
            return Response.error(msg, null);
        }
        return Response.ok(msg);
    }


    @ApiImplicitParams({
            @ApiImplicitParam(name = "file", value = "文件流对象,接收数组格式", required = true, dataType = "MultipartFile", dataTypeClass = MultipartFile.class, paramType = "query"),
            @ApiImplicitParam(name = "materialCode", value = "料号", required = true),
            @ApiImplicitParam(name = "orderId", value = "订单号", required = true)
    })
    @PostMapping("editOrderId")
    @ApiOperation(value = "根据序列号修改订单料号(只修改主表、产品表t_material_product)")
    @LogAnnotation
    public Response<Boolean> editOrderId(@RequestParam("file") MultipartFile file,
                                         @RequestParam("materialCode") @NotBlank(message = "料号不能为空") String materialCode,
                                         @RequestParam("orderId") @NotBlank(message = "订单号不能为空") String orderId) {
        //判断上传的文件不是excel文件
        if (file == null || file.isEmpty()) {
            Assert.isFalse(true, BasicDataResponseCode.FILE_NOT_EXISTS);
        }
        try {
            InputStream inputStream = file.getInputStream();
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<ModifyDataEntity> reportDataList = EasyExcel.read(inputStream).head(ModifyDataEntity.class).sheet().doReadSync();
            for (int i = 0; i < reportDataList.size(); i++) {
                String materialProductionCode = reportDataList.get(i).getMaterialProductionCode();
                String tableName = DataCleanUtils.getTableName(materialProductionCode);
                tTempService.updateTableBySql("update " + tableName + " SET material_code='" + materialCode + "',order_id='" + orderId + "' where material_production_code='" + materialProductionCode + "' ");
                tTempService.updateTableBySql("update t_material_product SET material_code='" + materialCode + "',order_id='" + orderId + "' where material_product_code='" + materialProductionCode + "' ");
            }
        } catch (Exception e) {
            // 处理异常
            return Response.error(false, null);
        }
        return Response.ok(true);

    }

    @ApiImplicitParams({
            @ApiImplicitParam(name = "file", value = "文件流对象,接收数组格式", required = true, dataType = "MultipartFile", dataTypeClass = MultipartFile.class, paramType = "query"),
            @ApiImplicitParam(name = "materialCode", value = "料号", required = true)
    })
    @PostMapping("editMaterialCode")
    @ApiOperation(value = "根据序列号修改料号(只修改主表、产品表t_material_product)")
    @LogAnnotation
    public Response<Boolean> editMaterialCode(@RequestParam("file") MultipartFile file,
                                         @RequestParam("materialCode") @NotBlank(message = "料号不能为空") String materialCode) {
        //判断上传的文件不是excel文件
        if (file == null || file.isEmpty()) {
            Assert.isFalse(true, BasicDataResponseCode.FILE_NOT_EXISTS);
        }
        try {
            InputStream inputStream = file.getInputStream();
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<ModifyDataEntity> reportDataList = EasyExcel.read(inputStream).head(ModifyDataEntity.class).sheet().doReadSync();
            for (int i = 0; i < reportDataList.size(); i++) {
                String materialProductionCode = reportDataList.get(i).getMaterialProductionCode();
                MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
                materialProduceReportQueryEntity.setMaterialProductionCode(materialProductionCode);
                List<MaterialProduceReportEntity> materialProduceReportEntities = eSReportService.queryList(materialProduceReportQueryEntity, Boolean.FALSE);
                if (materialProduceReportEntities.size() > 0) {
                    String tableName = DataCleanUtils.getTableName(materialProductionCode);
                    tTempService.updateTableBySql("update " + tableName + " SET material_code='" + materialCode + "'  where material_production_code='" + materialProductionCode + "' ");
                    tTempService.updateTableBySql("update t_material_product SET material_code='" + materialCode + "'  where material_product_code='" + materialProductionCode + "' ");
                }
            }
        } catch (Exception e) {
            // 处理异常
            return Response.error(false, null);
        }
        return Response.ok(true);

    }


    @ApiImplicitParams({
            @ApiImplicitParam(name = "file", value = "文件流对象,接收数组格式", required = true, dataType = "MultipartFile", dataTypeClass = MultipartFile.class, paramType = "query"),
            @ApiImplicitParam(name = "materialCode", value = "料号", required = true),
            @ApiImplicitParam(name = "orderId", value = "订单号", required = true)
    })
    @PostMapping("deletePackage")
    @ApiOperation(value = "根据序列号修改订单料号并删除包装信息(只修改主表、产品表t_material_product)")
    @LogAnnotation
    public Response<Boolean> deletePackage(@RequestParam("file") MultipartFile file,
                                           @RequestParam("materialCode") @NotBlank(message = "料号不能为空") String materialCode,
                                           @RequestParam("orderId") @NotBlank(message = "订单号不能为空") String orderId) {
        //判断上传的文件不是excel文件
        if (file == null || file.isEmpty()) {
            Assert.isFalse(true, BasicDataResponseCode.FILE_NOT_EXISTS);
        }
        try {
            InputStream inputStream = file.getInputStream();
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<ModifyDataEntity> reportDataList = EasyExcel.read(inputStream).head(ModifyDataEntity.class).sheet().doReadSync();
            for (int i = 0; i < reportDataList.size(); i++) {
                String materialProductionCode = reportDataList.get(i).getMaterialProductionCode();
                String tableName = DataCleanUtils.getTableName(materialProductionCode);
                // 修改订单、料号
                tTempService.updateTableBySql("update " + tableName + " SET material_code='" + materialCode + "',order_id='" + orderId + "' where material_production_code='" + materialProductionCode + "' ");
                tTempService.updateTableBySql("update t_material_product SET material_code='" + materialCode + "',order_id='" + orderId + "' where material_product_code='" + materialProductionCode + "' ");
                // 删除报工信息
                tTempService.updateTableBySql("delete from " + tableName + " where report_type='1004' and material_production_code='" + materialProductionCode + "' ");
                tTempService.updateTableBySql("delete from t_product_production_records where material_product_code='" + materialProductionCode + "' ");
            }
        } catch (Exception e) {
            // 处理异常
            return Response.error(false, null);
        }
        return Response.ok(true);
    }

    @ApiImplicitParams({
            @ApiImplicitParam(name = "file", value = "文件流对象,接收数组格式", required = true, dataType = "MultipartFile", dataTypeClass = MultipartFile.class, paramType = "query"),
            @ApiImplicitParam(name = "oldMaterialCode", value = "替换前的料号", required = true),
            @ApiImplicitParam(name = "newMaterialCode", value = "需要替换后的料号", required = true),
            @ApiImplicitParam(name = "orderId", value = "需要替换后的订单号", required = true)
    })
    @PostMapping(value = "/deleteMaterialPoint")
    @ApiOperation(value = "根据箱号删除开裂点位信息")
    @LogAnnotation
    public Response<Boolean> deleteMaterialPoint(@RequestParam("file") MultipartFile file,
                                                 @RequestParam("oldMaterialCode") @NotBlank(message = "替换前的料号不能为空") String oldMaterialCode,
                                                 @RequestParam("newMaterialCode") @NotBlank(message = "需要替换后的料号不能为空") String newMaterialCode,
                                                 @RequestParam("orderId") @NotBlank(message = "需要替换后的订单号不能为空") String orderId) {
        List<String> msg = new ArrayList<>();
        //判断上传的文件不是excel文件
        if (file == null || file.isEmpty()) {
            Assert.isFalse(true, BasicDataResponseCode.FILE_NOT_EXISTS);
        }
        try {
            InputStream inputStream = file.getInputStream();
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<ModifyPackageDataEntity> reportDataList = EasyExcel.read(inputStream).head(ModifyPackageDataEntity.class).sheet().doReadSync();
            for (int i = 0; i < reportDataList.size(); i++) {
                String packageCode = reportDataList.get(i).getPackageCode();
                MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
                materialProduceReportQueryEntity.setPackageCode(packageCode);
                List<MaterialProduceReportEntity> materialProduceReportEntities = eSReportService.queryList(materialProduceReportQueryEntity,Boolean.FALSE);
                for (int j = 0; j < materialProduceReportEntities.size(); j++) {
                    MaterialProduceReportEntity temp = materialProduceReportEntities.get(j);
                    tTempService.updateTableBySql("delete from t_material_point where material_production_code='" + temp.getMaterialProductionCode() + "' ");
                }
            }
        } catch (Exception e) {
            // 处理异常
            return Response.error(false, null);
        }
        return Response.ok(true);
    }

    @ApiImplicitParams({
            @ApiImplicitParam(name = "file", value = "文件流对象,接收数组格式", required = true, dataType = "MultipartFile", dataTypeClass = MultipartFile.class, paramType = "query")
    })
    @PostMapping("lock")
    @ApiOperation(value = "根据序列号锁定")
    @LogAnnotation
    public Response<Boolean> lock(@RequestParam("file") MultipartFile file) {
        //判断上传的文件不是excel文件
        if (file == null || file.isEmpty()) {
            Assert.isFalse(true, BasicDataResponseCode.FILE_NOT_EXISTS);
        }
        try {
            InputStream inputStream = file.getInputStream();
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<ModifyDataEntity> reportDataList = EasyExcel.read(inputStream).head(ModifyDataEntity.class).sheet().doReadSync();
            List<ReportLockEntity> batchSaveList = new ArrayList<>();
            for (int i = 0; i < reportDataList.size(); i++) {
                String materialProductionCode = reportDataList.get(i).getMaterialProductionCode();

                ReportLockEntity reportLockEntity = new ReportLockEntity();
                reportLockEntity.setMaterialProductionCode(materialProductionCode);
                reportLockEntity.setCreateUser("1");
                reportLockEntity.setUpdateUser("1");
                reportLockEntity.setCreateTime(new Date());
                String tableName = DataCleanUtils.getTableName(materialProductionCode);
                tTempService.updateTableBySql("update " + tableName + " SET report_lock='1'  where material_production_code='" + materialProductionCode + "' and report_type = '1001' ");
                batchSaveList.add(reportLockEntity);
            }
            reportLockRepository.batchSaveReportLock(batchSaveList);
        } catch (Exception e) {
            // 处理异常
            return Response.error(false, null);
        }
        return Response.ok(true);
    }

    private static final List<String> data = new ArrayList<>();

    static {
        data.add("10C02-056292504080018");
        data.add("10C02-056292504080020");
        data.add("10C02-056292504090003");
    }

    @PostMapping("editPackageCodeAndReportTime")
    @ApiOperation(value = "旧箱号替换为新箱号2")
    public void editPackageCodeAndReportTime() {
        for (int i = 0; i < data.size(); i++) {
            String packageCode = data.get(i);
            // 修改后的箱号
            String[] split = packageCode.split(packageCode.substring(11, 17));
            packageCode = split[0] + "241203" + split[1];
            // 更新箱子
            try {
                String sequence_name = packageCode.substring(0, packageCode.length() - 4);
                String value = packageCode.substring(packageCode.length() - 4, packageCode.length());
                // 查一下修改后的箱号是否存在，若存在，先查一下流水号到几了，流水号在此基础上往后加1
                boolean flag = tTempService.countBySql("select count(1) from t_package_records where package_code='" + packageCode + "'") > 0;
                while (flag) {
                    value = String.format("%04d", Integer.valueOf(value) + 1);
                    packageCode = sequence_name + value;
                    flag = tTempService.countBySql("select count(1) from t_package_records where package_code='" + packageCode + "'") > 0;
                }

                tTempService.updateTableBySql("update t_package_records SET package_code='" + packageCode + "' where package_code='" + data.get(i) + "' ");
                tTempService.updateTableBySql("update t_box_number_management SET box_number='" + packageCode + "' where box_number='" + data.get(i) + "' ");

                MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
                materialProduceReportQueryEntity.setPackageCode(data.get(i));
                List<MaterialProduceReportEntity> materialProduceReportEntities = eSReportService.queryList(materialProduceReportQueryEntity,Boolean.FALSE);
                for (int j = 0; j < materialProduceReportEntities.size(); j++) {
                    MaterialProduceReportEntity temp = materialProduceReportEntities.get(j);
                    Date oldTime = temp.getOperationTime();
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    String oldDateStr = sdf.format(oldTime);
                    String[] splitData = oldDateStr.split(" ");
                    String dateStr = "2024-12-03 "+splitData[1];
                    // 输出结果
                    //System.out.println(dateStr);  // 输出: 2024-11-28 13:39:24
                    String tableName = DataCleanUtils.getTableName(temp.getMaterialProductionCode());
                    tTempService.updateTableBySql("update " + tableName + " SET package_code='" + packageCode + "',operation_time = '" + dateStr + "',create_time = '" + dateStr + "',update_time = '" + dateStr + "' where  report_type='1004' and unbind_sign=0 and material_production_code='" + temp.getMaterialProductionCode() + "' ");
                    tTempService.updateTableBySql("update t_material_product SET package_type='" + packageCode + "' where material_product_code='" + temp.getMaterialProductionCode() + "' ");

                }
                log.info("修改前的箱号----" + data.get(i) + ";修改后的箱号----" + packageCode);
                log.error("修改前的箱号----" + data.get(i) + ";修改后的箱号----" + packageCode);
            } catch (Exception e) {
                log.error(e.getMessage());
            } finally {

            }

        }

    }
}
