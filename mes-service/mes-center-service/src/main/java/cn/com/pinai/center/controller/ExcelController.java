package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.entity.ResistanceDataEntity;
import cn.com.pinai.center.bean.api.resp.*;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.PackageCodeDataEntity;
import cn.com.pinai.center.bean.entity.ReportDataEntity;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.*;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.center.utils.ExcelUtils;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.fm.api.feign.FmExportFeign;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.IoUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.fastjson.JSON;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiImplicitParam;
import io.swagger.annotations.ApiImplicitParams;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/excel")
@Slf4j
@Api(tags = "根据序列号批量导出数据")
public class ExcelController {
    @Resource
    private ESReportService esReportService;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private FmExportFeign fmExportFeign;
    @Resource
    private MinioUtil minioUtil;
    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private CCDReportConverter ccdReportConverter;
    @Resource
    private PackageReportConverter packageReportConverter;
    @Resource
    private LaserReportConverter laserReportConverter;
    @Resource
    private PressFitReportConverter pressFitReportConverter;
    @Resource
    private SolderPadInspectionReportConverter solderPadInspectionReportConverter;


    @ApiOperation(value = "根据箱号批量查询报工信息")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "file", value = "文件流对象,接收数组格式", required = true,dataType = "MultipartFile",dataTypeClass = MultipartFile.class,paramType = "query")
    })
    @PostMapping(value = "/packageCode")
    public Response<String> createImportPackageCode(@RequestParam("file") MultipartFile file) {
        Date start = DateUtil.date();
        //判断上传的文件不是excel文件
        if (file == null || file.isEmpty()) {
            Assert.isFalse(true, BasicDataResponseCode.FILE_NOT_EXISTS);
        }
        try {
            InputStream inputStream = file.getInputStream();
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<PackageCodeDataEntity> packageCodes = EasyExcel.read(inputStream).head(PackageCodeDataEntity.class).sheet().doReadSync();
            // 去除packageCode为空的数据
            packageCodes = packageCodes.stream().filter(packageCodeDataEntity -> !StringUtils.isNullOrEmpty(packageCodeDataEntity.getPackageCode())).collect(Collectors.toList());
            int batchSize = 100; // 每次处理的批次大小
            //包装报工
            List<PackageReportOutInfo> reportOutputs = new ArrayList<>();
            // 按照指定数量数据进行分组
            List<List<PackageCodeDataEntity>> batchList = splitList(packageCodes, batchSize);
            for (List<PackageCodeDataEntity> batch : batchList) {
                //根据箱号查询报工记录信息
                List<MaterialProduceReportEntity> list= esReportService.queryListByPackageCodes(batch);
                for (MaterialProduceReportEntity reportEntity :list) {
                    PackageReportOutInfo out = materialProduceReportConverter.packageDataEntityToOut(reportEntity);
                    out.setResultDesc(OkNgEnum.getDescByCode(out.getResult()));
                    reportOutputs.add(out);
                }
            }
            if(CollectionUtil.isEmpty(reportOutputs)){
                return Response.fail(CommonResponseCode.NOT_FOUND);
            }
            writeExcelPackage(reportOutputs, "根据箱号查询",start);
            return Response.ok("创建箱号查询批量导出任务成功");

        } catch (Exception e) {
            // 处理异常
            return Response.ok("创建批量导出任务失败"+e.getMessage());
        }
    }

    private void writeExcelPackage(List<PackageReportOutInfo> reportOutputs, String desc, Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, PackageReportOutInfo.class).build();
            excelWriter.write(reportOutputs,EasyExcel.writerSheet(0, "包装报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,reportOutputs.size(),start);
    }


    @ApiOperation(value = "根据序列号批量查询报工信息")
    @ApiImplicitParams({
        @ApiImplicitParam(name = "file", value = "文件流对象,接收数组格式", required = true,dataType = "MultipartFile",dataTypeClass = MultipartFile.class,paramType = "query"),
        @ApiImplicitParam(name = "reportType", value = "工序", required = true)
     })
    @PostMapping(value = "/code")
    public Response<String> createImportCode(@RequestParam("file") MultipartFile file, @RequestParam("reportType") @NotBlank(message = "查询工序不能为空") String reportType) {
        Date start = DateUtil.date();
        //判断上传的文件不是excel文件
        if (file == null || file.isEmpty()) {
            Assert.isFalse(true, BasicDataResponseCode.FILE_NOT_EXISTS);
        }
        try {
            InputStream inputStream = file.getInputStream();
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<ReportDataEntity> reportDataList = EasyExcel.read(inputStream).head(ReportDataEntity.class).sheet().doReadSync();
            //根据序列号查询报工记录信息
            List<MaterialProduceReportEntity> list= esReportService.queryListByCode(reportDataList,reportType);
            if (ReportTypeEnum.RESISTOR.getType().equals(reportType)) {
                //电阻报工
                List<ResistanceReportOutput> reportOutputs = new ArrayList<>();
                for (MaterialProduceReportEntity reportEntity :list) {
                    ResistanceReportOutput out = materialProduceReportConverter.dataEntityToOut(reportEntity);
                    if (!StringUtils.isNullOrEmpty(reportEntity.getExtraInfo())) {
                        List<ResistanceDataEntity> entities = JSON.parseArray(reportEntity.getExtraInfo(), ResistanceDataEntity.class);
                        if (entities != null) {
                            for (int i = 0; i < entities.size(); i++) {
                                out.setResistanceData(i, entities.get(i));
                            }
                        }
                    }
                    out.setResultDesc(OkNgEnum.getDescByCode(out.getResult()));
                    reportOutputs.add(out);
                }
                if(CollectionUtil.isEmpty(reportOutputs)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcelResistance(reportOutputs, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
                return Response.ok("创建电测批量导出任务成功");
            }else if(ReportTypeEnum.CCD.getType().equals(reportType)){
                //CCD报工
                List<CCDReportOutInfo> result = ccdReportConverter.entitiesToOutList(list);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcelCcd(result, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
            }else if(ReportTypeEnum.PACK.getType().equals(reportType)){
                //包装报工
                List<PackageReportOutInfo> result = packageReportConverter.entitiesToOutList(list);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcelPack(result, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
            }else if(ReportTypeEnum.LASER.getType().equals(reportType)){
                //激光报工
                List<LaserReportOutput> result = laserReportConverter.entitiesToOutList(list);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcelLaser(result, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
            }else if(ReportTypeEnum.CHIP.getType().equals(reportType)){
                //开胶汇报单报工
                List<ChipReportOutInfo> result = materialProduceReportService.reportListToChipOutInfos(list);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcelChip(result, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
            }else if(ReportTypeEnum.NTC.getType().equals(reportType)){
                //NTC报工
                List<NTCReportOutInfo> result = materialProduceReportService.reportListToNTCOutInfos(list);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcelNtc(result, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
            }else if(ReportTypeEnum.PRESS.getType().equals(reportType)){
                //压合报工
                List<PressFitReportOutput> result = pressFitReportConverter.entitiesToOutList(list);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcelPress(result, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
            }else if(ReportTypeEnum.SOLDER_PAD.getType().equals(reportType)){
                //焊盘检验报工
                List<SolderPadInspectionReportOutput> result = solderPadInspectionReportConverter.entitiesToOutList(list);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcelSolderPad(result, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
            }else if(ReportTypeEnum.APPEARANCE.getType().equals(reportType)){
                //外观报工
                List<AppearanceReportOutput> result = materialProduceReportService.reportListToAppearanceOutInfos(list);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcelAppearance(result, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
            }else if(ReportTypeEnum.INSPECTION.getType().equals(reportType)){
                //总检报工
                List<InspectionReportOutput> result = materialProduceReportService.reportListToInspectionOutInfos(list);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcelInspection(result, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
            }else{
                //焊接报工
                List<WeldReportOutInfo> result = materialProduceReportService.reportListToWeldOutInfos(list);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                writeExcel(result, ReportTypeEnum.getEnumByType(reportType).getDesc(),start);
            }
        } catch (Exception e) {
            // 处理异常
            return Response.ok("创建批量导出任务失败"+e.getMessage());
        }
        return Response.ok("创建批量导出任务成功");
    }

    /**
     * 总检报工
     * @param result
     * @param desc
     */
    private void writeExcelInspection(List<InspectionReportOutput> result, String desc,Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, InspectionReportOutput.class).build();
            excelWriter.write(result,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,result.size(),start);
    }

    /**
     * 外观报工
     * @param result
     * @param desc
     */
    private void writeExcelAppearance(List<AppearanceReportOutput> result, String desc,Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, AppearanceReportOutput.class).build();
            excelWriter.write(result,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,result.size(),start);
    }

    /**
     * 压合报工
     * @param result
     * @param desc
     */
    private void writeExcelPress(List<PressFitReportOutput> result, String desc,Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, PressFitReportOutput.class).build();
            excelWriter.write(result,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,result.size(),start);
    }

    /**
     * 焊盘检验报工
     * @param result
     * @param desc
     */
    private void writeExcelSolderPad(List<SolderPadInspectionReportOutput> result, String desc,Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, SolderPadInspectionReportOutput.class).build();
            excelWriter.write(result,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,result.size(),start);
    }

    /**
     * NTC报工
     * @param result
     * @param desc
     */
    private void writeExcelNtc(List<NTCReportOutInfo> result, String desc,Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, NTCReportOutInfo.class).build();
            excelWriter.write(result,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,result.size(),start);
    }

    /**
     * 开胶汇报单
     * @param result
     * @param desc
     */
    private void writeExcelChip(List<ChipReportOutInfo> result, String desc,Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, ChipReportOutInfo.class).build();
            excelWriter.write(result,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,result.size(),start);
    }

    /**
     * 激光焊接
     * @param result
     * @param desc
     */
    private void writeExcelLaser(List<LaserReportOutput> result, String desc,Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, LaserReportOutput.class).build();
            excelWriter.write(result,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,result.size(),start);
    }

    /**
     * 电测
     * @param reportOutputs
     * @param desc
     */
    private void writeExcelResistance(List<ResistanceReportOutput> reportOutputs, String desc,Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, ResistanceReportOutput.class).build();
            excelWriter.write(reportOutputs,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,reportOutputs.size(),start);
    }
    /**
     * 包装
     * 将List<PackageReportOutInfo>类型的报告输出写入Excel文件
     * @param reportOutputs 报告输出列表
     * @param desc 描述信息
     */
    private void writeExcelPack(List<PackageReportOutInfo> reportOutputs, String desc,Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, PackageReportOutInfo.class).build();
            excelWriter.write(reportOutputs,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,reportOutputs.size(),start);
    }

    /**
     * CCD
     * @param ccdReportOutInfos
     * @param desc
     */
    private void writeExcelCcd(List<CCDReportOutInfo> ccdReportOutInfos, String desc,Date start) {
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, CCDReportOutInfo.class).build();
            excelWriter.write(ccdReportOutInfos,EasyExcel.writerSheet(0, "CCD报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,desc,ccdReportOutInfos.size(),start);
    }

    /**
     * 写excel
     * @param result
     */
    private void writeExcel(List<WeldReportOutInfo> result,String name,Date start){
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, WeldReportOutInfo.class).build();
            excelWriter.write(result,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        uploadMino(outputStream,name,result.size(),start);
    }

    @ApiOperation(value = "根据序列号批量查询报工时间")
    @ApiImplicitParams({
            @ApiImplicitParam(name = "file", value = "文件流对象,接收数组格式", required = true,dataType = "MultipartFile",dataTypeClass = MultipartFile.class,paramType = "query")
    })
    @PostMapping(value = "/date")
    public Response<String> createImportDate(@RequestParam("file") MultipartFile file) {
        Date start = DateUtil.date();
        //判断上传的文件不是excel文件
        if (file == null || file.isEmpty()) {
            Assert.isFalse(true, BasicDataResponseCode.FILE_NOT_EXISTS);
        }
        //从文件中读取序列号信息
        try {
            InputStream inputStream = file.getInputStream();
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<ReportDataEntity> reportDataList = EasyExcel.read(inputStream).head(ReportDataEntity.class).sheet().doReadSync();
            List<String> queryList = new ArrayList<>();
            if(CollectionUtil.isNotEmpty(reportDataList)){
                queryList= reportDataList.stream().map(ReportDataEntity::getMaterialProductionCode).filter(s -> !s.trim().isEmpty()).collect(Collectors.toList());
                List<ReportDateOutInfo> result = materialProduceReportService.getMaterialProduceReportByCode(queryList);
                if(CollectionUtil.isEmpty(result)){
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
                //导出报工记录信息
                //String fileName = "simpleWrite" + System.currentTimeMillis() + ".xlsx";
                //EasyExcel.write(fileName,ReportDateOutInfo.class).sheet("报工时间").doWrite(result);
                writeExcelDate(result,"报工时间",start);
            }
        } catch (IOException e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }
        return Response.ok("创建批量导出任务成功");
    }

    /**
     * 写excel 报工时间
     * @param result
     * @param name
     */
    private void writeExcelDate(List<ReportDateOutInfo> result,String name,Date start){
        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter =null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, ReportDateOutInfo.class).build();
            excelWriter.write(result,EasyExcel.writerSheet(0, "报工记录").build());
        } catch (Exception e) {
            // 处理异常
            log.error("读取excel信息错误{}",e.getMessage());
        }finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
        //保存文件到minio
        uploadMino(outputStream,name,result.size(),start);
    }

    /**
     * 读取流信息，上传到minio
     * @param outputStream
     * @param name
     * @param total
     */
    private void uploadMino(ByteArrayOutputStream outputStream,String name,int total,Date start){
        ByteArrayInputStream byteArrayInputStream = null;
        String fileName = name+"-"+ System.currentTimeMillis() + ".xlsx";
        //保存文件到minio
        try{
            byteArrayInputStream = new ByteArrayInputStream(outputStream.toByteArray());
            minioUtil.uploadFile(fileName, byteArrayInputStream);
            Date end = DateUtil.date();
            fmExportFeign.createExportFeign(fileName,total,start,end);
        }catch (Exception e){
            log.error("上传文件到minio异常{}",e.getMessage());
        }finally {
            IoUtil.close(byteArrayInputStream);
            IoUtil.close(outputStream);
        }
    }

    /**
     * 根据序列号批量修改报工时间
     */
    @ApiOperation(value = "根据序列号批量修改报工时间")
    @PostMapping(value = "/changeDate")
    public Response<String> updateImportDate(@RequestParam("file") MultipartFile file, @RequestParam("startTimeInterval") List<LocalDateTime> startTimeInterval){
        Date start = DateUtil.date();
        //判断上传的文件不是excel文件
        if (file== null || file.isEmpty()) {
            Assert.isFalse(true, BasicDataResponseCode.FILE_NOT_EXISTS);
        }
        if (startTimeInterval == null || startTimeInterval.size() % 2 != 0 || startTimeInterval.size() <= 1) {
            throw new IllegalArgumentException("时间间隔列表必须包含偶数个元素，并且成对出现");
        }
        //时间校验是否存在重叠
        Assert.isTrue(cn.com.pinai.center.utils.DateUtil.hasNoIntersection(startTimeInterval), ReportResponseCode.PARAM_ERROR);
        try  (InputStream inputStream = file.getInputStream()){
            // 调用EasyExcel的read方法进行读取，同步方式，一次读取完毕
            List<ReportDataEntity> reportDataList = EasyExcel.read(inputStream).head(ReportDataEntity.class).sheet().doReadSync();
            if(CollectionUtil.isNotEmpty(reportDataList)){
                //根据序列号查询焊接工站报工记录信息
                List<MaterialProduceReportEntity> list= esReportService.queryListByCode(reportDataList,"1001");
                if(CollectionUtils.isNotEmpty(list)){
                    //治具编码
                    List<String> gaugeCodeList = list.stream().map(MaterialProduceReportEntity::getExtraInfo).distinct().collect(Collectors.toList());
                    log.info("治具数量：{}",gaugeCodeList.size());
                    if(gaugeCodeList.size()>2){
                        // 计算治具列表的大小
                        int size = gaugeCodeList.size();
                        int midIndex = size / 2;
                        // 分割成两个子列表
                        List<String> firstHalf = gaugeCodeList.subList(0, midIndex);
                        List<String> secondHalf = gaugeCodeList.subList(midIndex, size);

                        //待处理数据也分2组处理
                        int dataSize = reportDataList.size();
                        int dataMidIndex = dataSize / 2;
                        List<ReportDataEntity> firstHalfData = reportDataList.subList(0, dataMidIndex);
                        List<ReportDataEntity> secondHalfData = reportDataList.subList(dataMidIndex, dataSize);
                        //增加报工时间是否充足校验
                        if(235+(dataMidIndex*15)>cn.com.pinai.center.utils.DateUtil.calculateTotalSeconds(startTimeInterval)){
                            return Response.fail(CommonResponseCode.DATE_IS_NOT_ENOUGH);
                        }
                        //第一组数据处理
                        processLists(firstHalfData,firstHalf,startTimeInterval,"1");
                        //第二组数据处理
                        processLists(secondHalfData,secondHalf,startTimeInterval,"2");
                    }else{
                        log.info("==========================只有一个治具==============================");
                        //增加报工时间是否充足校验
                        if(235+(reportDataList.size()*15)>cn.com.pinai.center.utils.DateUtil.calculateTotalSeconds(startTimeInterval)){
                            return Response.fail(CommonResponseCode.DATE_IS_NOT_ENOUGH);
                        }
                        processLists(reportDataList,gaugeCodeList,startTimeInterval,"1");
                    }
                    //上传minio
                    minioUtil.uploadFile(file.getOriginalFilename(),file);
                    Date end = DateUtil.date();
                    fmExportFeign.createExportFeign(file.getOriginalFilename(),reportDataList.size(),start,end);
                    return Response.ok("批量修改成功");
                }else{
                    return Response.fail(CommonResponseCode.NOT_FOUND);
                }
            }else{
                return Response.fail(CommonResponseCode.NOT_FOUND);
            }
        } catch (IOException e) {
            log.error("读取文件流时发生IO异常: {}", e.getMessage(), e);
        } catch (RuntimeException e) {
            log.error("读取Excel信息时发生运行时异常: {}", e.getMessage(), e);
        } catch (Exception e) {
            log.error("读取Excel信息时发生未知异常: {}", e.getMessage(), e);
        }
        return Response.ok("批量修改成功");
    }

    /**
     * 每次获取2条数据
     * @param entityList
     * @param gauges 治具
     * @param dates 时间区间
     * type 1：第一组数据，2：第二组数据
     */
    private void processLists(List<ReportDataEntity> entityList, List<String> gauges,List<LocalDateTime> dates,String type) {
        // 将 Date 列表转换为 LocalDateTime 列表用于比较
        List<LocalDateTime> timeIntervals = new ArrayList<>();
        for (LocalDateTime date : dates) {
            timeIntervals.add(date);
        }
        String equipmentIdHj,equipmentIdJg,equipmentIdCcd,equipmentNameHj,equipmentNameJg,equipmentNameCcd;
        if("1".equals(type)){
            equipmentIdHj = "EC1907HJ002";
            equipmentNameHj = "EC1907扫码02";
            equipmentIdJg = "EC1907JGHJ002";
            equipmentNameJg = "EC1907激光焊接002";
            equipmentIdCcd = "EC1907CCD002";
            equipmentNameCcd = "EC1907CCD002";
        }else{
            equipmentIdHj = "EC1907HJ009";
            equipmentNameHj = "EC1907扫码09";
            equipmentIdJg = "EC1907JGHJ009";
            equipmentNameJg = "EC1907激光焊接009";
            equipmentIdCcd = "EC1907CCD009";
            equipmentNameCcd = "EC1907CCD009";
        }
        LocalDateTime startTime = timeIntervals.get(0);
        int entityIndex = 0;
        int gaugeIndex =0;
        int dateIndex =0;
        int listSize = gauges.size();
        while (entityIndex < entityList.size()) {
            int endIndex = Math.min(entityIndex + 2, entityList.size());
            List<ReportDataEntity> subList = entityList.subList(entityIndex, endIndex);
            for (ReportDataEntity entity : subList) {
                String gauge="";
                LocalDateTime secondTime = cn.com.pinai.center.utils.DateUtil.addRandomSeconds(startTime, 30, 45);
                if(secondTime.isAfter(timeIntervals.get(dateIndex+1))){
                    dateIndex++;
                    secondTime = timeIntervals.get(dateIndex);
                }
                LocalDateTime threeTime = cn.com.pinai.center.utils.DateUtil.addRandomSeconds(secondTime, 170, 190);
                if (threeTime.isAfter(timeIntervals.get(dateIndex+1))){
                    dateIndex++;
                    threeTime = timeIntervals.get(dateIndex);
                }
                gauge = ExcelUtils.readNextValue(gauges);
                log.info("==============使用治具：{}==================",gauge);
                //焊接报工
                MaterialProduceReportEntity entity1001 = new MaterialProduceReportEntity();
                entity1001.setMaterialProductionCode(entity.getMaterialProductionCode());
                entity1001.setEquipmentId(equipmentIdHj);
                entity1001.setEquipmentName(equipmentNameHj);
                entity1001.setOperationTime(Date.from(startTime.atZone(ZoneId.systemDefault()).toInstant()));
                entity1001.setReportType(ReportTypeEnum.SOLDERING.getType());
                entity1001.setExtraInfo(gauge);
                materialProduceReportService.updateTimeByCode(entity1001);
                //激光焊接
                MaterialProduceReportEntity entity1005 = new MaterialProduceReportEntity();
                entity1005.setMaterialProductionCode(entity.getMaterialProductionCode());
                entity1005.setEquipmentId(equipmentIdJg);
                entity1005.setEquipmentName(equipmentNameJg);
                entity1005.setOperationTime(Date.from(secondTime.atZone(ZoneId.systemDefault()).toInstant()));
                entity1005.setReportType(ReportTypeEnum.LASER.getType());
                materialProduceReportService.updateTimeByCode(entity1005);
                //ccd报工
                MaterialProduceReportEntity entity1002 = new MaterialProduceReportEntity();
                entity1002.setMaterialProductionCode(entity.getMaterialProductionCode());
                entity1002.setEquipmentId(equipmentIdCcd);
                entity1002.setEquipmentName(equipmentNameCcd);
                entity1002.setOperationTime(Date.from(threeTime.atZone(ZoneId.systemDefault()).toInstant()));
                entity1002.setReportType(ReportTypeEnum.CCD.getType());
                materialProduceReportService.updateTimeByCode(entity1002);
                startTime = startTime.plusSeconds(1L);
                 //大于结束时间
                if(startTime.isAfter(timeIntervals.get(dateIndex+1))){
                    dateIndex++;
                    startTime = timeIntervals.get(dateIndex);
                }
            }
            entityIndex += 2;
            //每次增加10秒钟
            startTime = startTime.plusSeconds(10);
        }
    }

    private List<List<PackageCodeDataEntity>> splitList(List<PackageCodeDataEntity> list, int len) {
        if (list == null || list.isEmpty() || len < 1) {
            return Collections.emptyList();
        }

        List<List<PackageCodeDataEntity>> result = new ArrayList<>();

        int size = list.size();
        int count = (size + len - 1) / len;

        for (int i = 0; i < count; i++) {
            List<PackageCodeDataEntity> subList = list.subList(i * len, ((i + 1) * len > size ? size : len * (i + 1)));
            result.add(subList);
        }

        return result;
    }
}
