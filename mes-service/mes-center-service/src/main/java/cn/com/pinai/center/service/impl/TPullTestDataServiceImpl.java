package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.dataobject.TPullTestData;
import cn.com.pinai.center.bean.entity.excelDto.SizeControlDto;
import cn.com.pinai.center.bean.entity.excelDto.SizeControlListDto;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.utils.BigDecimalUtils;
import cn.com.pinai.center.utils.ExcelUtils;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.fm.api.feign.FmExportFeign;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.io.unit.DataUnit;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.enums.WriteDirectionEnum;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.fill.FillConfig;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;
import cn.com.pinai.center.mapper.TPullTestDataMapper;

import cn.com.pinai.center.service.ITPullTestDataService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import javax.annotation.Resource;
import java.io.*;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 拉力测试数据Service业务层处理
 * 
 * @author pinai
 * @date 2024-05-23
 */
@Service
public class TPullTestDataServiceImpl extends ServiceImpl<TPullTestDataMapper, TPullTestData> implements ITPullTestDataService
{
    @Resource
    private TPullTestDataMapper tPullTestDataMapper;
    @Resource
    private MinioUtil minioUtil;
    @Resource
    private FmExportFeign fmExportFeign;
    /**
     * 查询拉力测试数据列表
     * 
     * @param tPullTestData 拉力测试数据
     * @return 拉力测试数据
     */
    @Override
    public List<TPullTestData> selectTPullTestDataList(TPullTestData tPullTestData)
    {
        return tPullTestDataMapper.selectTPullTestDataList(tPullTestData);
    }

    @Override
    public String exportPullInfo(QualitySizeReq qualitySize) {
        String fmTaskId="";
        Date start = DateUtil.date();
        ClassPathResource classPathResource =null;
        List<TPullTestData> dataList = tPullTestDataMapper.exportPullInfo(qualitySize);
        Assert.isTrue(CollectionUtils.isNotEmpty(dataList), ReportResponseCode.DATA_NOT_EXIST);
        //按照拉力标准分组
        Map<String, List<TPullTestData>> groupedList = dataList.stream().collect(Collectors.groupingBy(TPullTestData::getStandard));
        //输入流
        InputStream inputStream = null;
        //Excel对象
        ExcelWriter excelWriter = null;
        //压缩包
        String zipName = UuidHelper.getSimpleUuid() + ".zip";
        File zipFile = new File(zipName);
        ZipOutputStream zipOut = null;
        try {
            zipOut = new ZipOutputStream(new FileOutputStream(zipFile));
            for (Map.Entry<String, List<TPullTestData>> entry : groupedList.entrySet()) {
                String key = entry.getKey(); // 获取键
                //获取值（即List<TSizeTestData>）
                List<TPullTestData> value = entry.getValue();
                // 打印键和列表的大小
                System.out.println("Key: " + key + ", List Size: " + value.size());
                //模板对象填充
                SizeControlDto sizeControlDto = new SizeControlDto();
                //填充list列表
                List<SizeControlListDto> templateList = Lists.newArrayList();
                if(CollectionUtils.isNotEmpty(value)){
                    TPullTestData pullTestData = value.get(0);
                    sizeControlDto.setStation(pullTestData.getProduce());
                    //尺寸标准
                    sizeControlDto.setSizeStandard(pullTestData.getStandard());
                    sizeControlDto.setMachineNumber(pullTestData.getMachineNumber());
                    sizeControlDto.setInspector(pullTestData.getInspector());
                    sizeControlDto.setProductionUnit(pullTestData.getProductionUnit());
                    sizeControlDto.setSpecification(pullTestData.getNorms().doubleValue());
                    sizeControlDto.setCenter(pullTestData.getNormsCore().doubleValue());
                    sizeControlDto.setUpperLimit(pullTestData.getNormsUpperLimit().doubleValue());
                    sizeControlDto.setLowerLimit(pullTestData.getNormsLowerLimit().doubleValue());
                    sizeControlDto.setCategory(pullTestData.getCategory());
                    sizeControlDto.setSamplingMethod(pullTestData.getSamplingQuantity()+"");
                    classPathResource =getResourceByDays(qualitySize.getBeginTime(),qualitySize.getEndTime(),pullTestData.getPointNumber().intValue());
                    //x值求和
                    BigDecimal xSum =  value.stream().map(TPullTestData::getAverageValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                    //x值平均值用于计算
                    BigDecimal x = xSum.divide(BigDecimal.valueOf(value.size()), 3, BigDecimal.ROUND_HALF_UP);
                    sizeControlDto.setX(x.doubleValue());
                    //clx
                    sizeControlDto.setClx(x.doubleValue());
                    //r值求和
                    BigDecimal rSum = value.stream().map(TPullTestData::getRValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                    //取(最大-最小差值)平均值
                    BigDecimal r = rSum.divide(BigDecimal.valueOf(value.size()), 3, BigDecimal.ROUND_HALF_UP);
                    //r值
                    sizeControlDto.setR(r.doubleValue());
                    //clr值
                    sizeControlDto.setClr(r.doubleValue());
                    //uclr值
                    sizeControlDto.setUclr(BigDecimalUtils.calculateUclr(rSum, BigDecimal.valueOf(value.size())).doubleValue());
                    //ex
                    BigDecimal ex = value.stream().map(TPullTestData::getSumValue).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(value.size()), 3, BigDecimal.ROUND_HALF_UP);
                    sizeControlDto.setEx(ex.doubleValue());
                    //计算ca
                    BigDecimal ca = BigDecimalUtils.calculateExpression(xSum,BigDecimal.valueOf(value.size()),pullTestData.getNormsCore());
                    sizeControlDto.setCa(ca.doubleValue());
                    //计算Sigma值
                    BigDecimal sigma = BigDecimalUtils.calculateStandardDeviation(value.stream().map(TPullTestData::getTestValue).collect(Collectors.toList()));
                    sizeControlDto.setSigma(sigma.setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue());
                    //cp值计算
                    BigDecimal cp = BigDecimalUtils.calculateCp(sigma);
                    sizeControlDto.setCp(cp.doubleValue());
                    //cpk值 cp*(1-ca)
                    sizeControlDto.setCpk(BigDecimalUtils.calculateCpk(cp,ca).setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue());
                    //uclx= x+0.577*r
                    sizeControlDto.setUclx(BigDecimalUtils.calculateUclx(x,r).setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue());
                    //lclx=x-0.577*r
                    sizeControlDto.setLclx(BigDecimalUtils.calculatelclx(x,r).setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue());
                    //uclr=2.115*r
                    sizeControlDto.setUclr(r.multiply(BigDecimal.valueOf(2.115)).setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue());
                    //lclr
                    sizeControlDto.setLclr(0d);
                    //list列表
                    templateList = aggregate(value,pullTestData.getPointNumber().intValue());
                }
                //导出excel
                String fileName = key+".xlsx";
                try( XSSFWorkbook workbook = new XSSFWorkbook(classPathResource.getInputStream())){
                    XSSFSheet sheet = workbook.getSheetAt(0);
                    //设置sheet页名称
                    workbook.setSheetName(0,key);
                    // 获取工作表的绘图对象
                    XSSFDrawing drawing = sheet.createDrawingPatriarch();
                    if(sizeControlDto!=null){
                        ExcelUtils.modifyYAxis(drawing.getCharts().get(0), sizeControlDto.getLclx()-1d, sizeControlDto.getUclx()+1d); // 调用方法设置Y轴最小值为0，最大值为1
                        ExcelUtils.modifyYAxis(drawing.getCharts().get(1), 0, sizeControlDto.getUclr()+1d); // 调用方法设置Y轴最小值为0，最大值为1
                    }
                    //创建临时文件
                    //临时缓冲区
                    ByteArrayOutputStream out = new ByteArrayOutputStream();
                    workbook.write(out);
                    byte [] bookByteAry = out.toByteArray();
                    inputStream = new ByteArrayInputStream(bookByteAry);
                    File exportExcel = new File(fileName);
                    //设置输出流和模板信息
                    excelWriter = EasyExcel.write(exportExcel).withTemplate(inputStream).build();
                    WriteSheet writeSheet = EasyExcel.writerSheet().build();
                    //开启自动换行,自动换行表示每次写入一条list数据是都会重新生成一行空行,此选项默认是关闭的,需要提前设置为true
                    FillConfig fillConfig = FillConfig.builder().direction(WriteDirectionEnum.HORIZONTAL).forceNewRow(Boolean.TRUE).build();
                    //列表
                    excelWriter.fill(templateList, fillConfig, writeSheet);
                    //对象
                    excelWriter.fill(sizeControlDto, writeSheet);
                    excelWriter.finish();
                    ZipEntry zipEntry = new ZipEntry(fileName);
                    zipOut.putNextEntry(zipEntry);
                    zipOut.write(org.apache.commons.io.FileUtils.readFileToByteArray(exportExcel));
                    zipOut.closeEntry();
                    exportExcel.delete(); // 删除 Excel 文件
                }catch (Exception e){
                    log.error("excel导出异常",e);
                }finally {
                    // 千万别忘记finish 会帮忙关闭流
                    if (excelWriter != null) {
                        excelWriter.finish();
                    }
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } catch (FileNotFoundException e) {
            log.error("生成文件异常", e);
        } finally {
            IoUtil.close(zipOut);
        }
        FileInputStream input = null;
        try {
            input = new FileInputStream(zipFile);
            minioUtil.uploadFile(zipName, new MockMultipartFile(zipFile.getName(), zipFile.getName(), null, IOUtils.toByteArray(input)));
            Date end = DateUtil.date();
            fmTaskId = (String) fmExportFeign.createExportFeign(zipName,1,start,end).getData();
        } catch (Exception e) {
            log.error("上传文件异常", e);
        } finally {
            IoUtil.close(input);
            //删除压缩文件
            zipFile.delete();
        }
        return null;
    }

    /**
     *  根据日期，时间字段组装测试数据 默认5个数值
     * @param dataList
     * @param samplingQuantity 抽样数量
     * @return
     */
    public List<SizeControlListDto> aggregate(List<TPullTestData> dataList,int samplingQuantity) {
        if (dataList == null || dataList.isEmpty()) {
            return new ArrayList<>();
        }
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");
        Map<String, List<TPullTestData>> groupedData =  new LinkedHashMap<>();

        // 第一步：将数据按照datestr和timestr的组合进行分组
        for (TPullTestData data : dataList) {
            String key = formatter.format(data.getDateStr()) + "|" + data.getTimeStr();
            groupedData.computeIfAbsent(key, k -> new ArrayList<>()).add(data);
        }

        // 第二步：从每个分组中选取前5个匹配的testvalue并设置到x1到x5
        List<SizeControlListDto> resultList = new ArrayList<>();
        for (Map.Entry<String, List<TPullTestData>> entry : groupedData.entrySet()) {
            List<TPullTestData> group = entry.getValue();
            if (!group.isEmpty()) {
                String[] keyParts = entry.getKey().split("\\|");
                SizeControlListDto dto = new SizeControlListDto();
                dto.setDate(keyParts[0]);
                dto.setTime(keyParts[1]);
                switch (samplingQuantity) {
                    case 2:
                        for (int i = 0; i < Math.min(2, group.size()); i++) {
                            switch (i) {
                                case 0:
                                    dto.setX1(group.get(i).getTestValue().doubleValue());
                                    dto.setX9(group.get(i).getMaxValue().doubleValue());
                                    dto.setX10(group.get(i).getMinValue().doubleValue());
                                    dto.setX11(group.get(i).getSumValue().doubleValue());
                                    dto.setX12(group.get(i).getAverageValue().doubleValue());
                                    dto.setX13(group.get(i).getRValue().doubleValue());
                                    break;
                                case 1: dto.setX2(group.get(i).getTestValue().doubleValue()); break;
                                // 超出5个的情况不需要处理
                            }
                        }
                        break;
                    case 4:
                        for (int i = 0; i < Math.min(4, group.size()); i++) {
                            switch (i) {
                                case 0:
                                    dto.setX1(group.get(i).getTestValue().doubleValue());
                                    dto.setX9(group.get(i).getMaxValue().doubleValue());
                                    dto.setX10(group.get(i).getMinValue().doubleValue());
                                    dto.setX11(group.get(i).getSumValue().doubleValue());
                                    dto.setX12(group.get(i).getAverageValue().doubleValue());
                                    dto.setX13(group.get(i).getRValue().doubleValue());
                                    break;
                                case 1: dto.setX2(group.get(i).getTestValue().doubleValue()); break;
                                case 2: dto.setX3(group.get(i).getTestValue().doubleValue()); break;
                                case 3: dto.setX4(group.get(i).getTestValue().doubleValue()); break;
                                // 超出5个的情况不需要处理
                            }
                        }
                        break;
                    case 6:
                        for (int i = 0; i < Math.min(6, group.size()); i++) {
                            switch (i) {
                                case 0:
                                    dto.setX1(group.get(i).getTestValue().doubleValue());
                                    dto.setX9(group.get(i).getMaxValue().doubleValue());
                                    dto.setX10(group.get(i).getMinValue().doubleValue());
                                    dto.setX11(group.get(i).getSumValue().doubleValue());
                                    dto.setX12(group.get(i).getAverageValue().doubleValue());
                                    dto.setX13(group.get(i).getRValue().doubleValue());
                                    break;
                                case 1: dto.setX2(group.get(i).getTestValue().doubleValue()); break;
                                case 2: dto.setX3(group.get(i).getTestValue().doubleValue()); break;
                                case 3: dto.setX4(group.get(i).getTestValue().doubleValue()); break;
                                case 4: dto.setX5(group.get(i).getTestValue().doubleValue()); break;
                                case 5: dto.setX6(group.get(i).getTestValue().doubleValue()); break;
                                // 超出5个的情况不需要处理
                            }
                        }
                        break;
                    case 8:
                        for (int i = 0; i < Math.min(8, group.size()); i++) {
                            switch (i) {
                                case 0:
                                    dto.setX1(group.get(i).getTestValue().doubleValue());
                                    dto.setX9(group.get(i).getMaxValue().doubleValue());
                                    dto.setX10(group.get(i).getMinValue().doubleValue());
                                    dto.setX11(group.get(i).getSumValue().doubleValue());
                                    dto.setX12(group.get(i).getAverageValue().doubleValue());
                                    dto.setX13(group.get(i).getRValue().doubleValue());
                                    break;
                                case 1: dto.setX2(group.get(i).getTestValue().doubleValue()); break;
                                case 2: dto.setX3(group.get(i).getTestValue().doubleValue()); break;
                                case 3: dto.setX4(group.get(i).getTestValue().doubleValue()); break;
                                case 4: dto.setX5(group.get(i).getTestValue().doubleValue()); break;
                                case 5: dto.setX6(group.get(i).getTestValue().doubleValue()); break;
                                case 6: dto.setX7(group.get(i).getTestValue().doubleValue()); break;
                                case 7: dto.setX8(group.get(i).getTestValue().doubleValue()); break;
                                // 超出5个的情况不需要处理
                            }
                        }
                        break;
                }

                resultList.add(dto);
            }
        }
        return resultList;
    }

    /**
     * 根据时间判断是否大于7天选择不同的模板文件
     * @param beginTime
     * @param endTime
     * @param i 抽样数量
     * @return
     */
    private ClassPathResource getResourceByDays(Date beginTime, Date endTime, int i){
        String templateName = "";
        //判断查询统计的时间是否大于7天
        if(endTime.getTime()-beginTime.getTime()>7*24*60*60*1000){
            if(i==2){
                //使用月模板
                templateName ="/templates/pull_template_month_two.xlsx";
            }else if(i==4){
                templateName ="/templates/pull_template_month_four.xlsx";
            }else if(i==6){
                templateName ="/templates/pull_template_month_six.xlsx";
            }else if(i==8){
                templateName ="/templates/pull_template_month_eight.xlsx";
            }
        }else{
            if(i==2){
                templateName ="/templates/pull_template_week_two.xlsx";
            }else if(i==4){
                templateName ="/templates/pull_template_week_four.xlsx";
            }else if(i==6){
                templateName ="/templates/pull_template_week_six.xlsx";
            }else if(i==8){
                templateName ="/templates/pull_template_week_eight.xlsx";
            }
        }
        return new ClassPathResource(templateName);
    }
}
