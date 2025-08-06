package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.dataobject.TTorsionTestData;
import cn.com.pinai.center.bean.entity.excelDto.SizeControlDto;
import cn.com.pinai.center.bean.entity.excelDto.SizeControlListDto;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.mapper.TTorsionTestDataMapper;
import cn.com.pinai.center.service.ITTorsionTestDataService;
import cn.com.pinai.center.utils.BigDecimalUtils;
import cn.com.pinai.center.utils.ExcelUtils;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.fm.api.feign.FmExportFeign;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.io.IoUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.enums.WriteDirectionEnum;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.fill.FillConfig;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.io.*;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/**
 * 扭力测试数据Service业务层处理
 * 
 * @author pinai
 * @date 2024-05-28
 */
@Service
public class TTorsionTestDataServiceImpl extends ServiceImpl<TTorsionTestDataMapper, TTorsionTestData> implements ITTorsionTestDataService
{
    @Resource
    private TTorsionTestDataMapper tTorsionTestDataMapper;
    @Resource
    private MinioUtil minioUtil;
    @Resource
    private FmExportFeign fmExportFeign;

    /**
     * 查询扭力测试数据列表
     * 
     * @param tTorsionTestData 扭力测试数据
     * @return 扭力测试数据
     */
    @Override
    public List<TTorsionTestData> selectTTorsionTestDataList(TTorsionTestData tTorsionTestData)
    {
        return tTorsionTestDataMapper.selectTTorsionTestDataList(tTorsionTestData);
    }

    @Override
    public String exportTorsionInfo(QualitySizeReq qualitySize) {
        String fmTaskId="";
        Date start = DateUtil.date();
        ClassPathResource classPathResource = new ClassPathResource("/templates/torsion_template.xlsx");
        List<TTorsionTestData> list = tTorsionTestDataMapper.exportTorsionInfo(qualitySize);
        Assert.isTrue(CollectionUtils.isNotEmpty(list), ReportResponseCode.DATA_NOT_EXIST);
        //按照尺寸标准分组
        Map<String, List<TTorsionTestData>> groupedList = list.stream().collect(Collectors.groupingBy(TTorsionTestData::getStandard));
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
            for (Map.Entry<String, List<TTorsionTestData>> entry : groupedList.entrySet()) {
                String key = entry.getKey(); // 获取键
                //获取值（即List<TSizeTestData>）
                List<TTorsionTestData> value = entry.getValue();
                // 打印键和列表的大小
                System.out.println("Key: " + key + ", List Size: " + value.size());
                //模板对象填充
                SizeControlDto sizeControlDto = new SizeControlDto();
                //填充list列表
                List<SizeControlListDto> templateList = Lists.newArrayList();
                if(CollectionUtils.isNotEmpty(value)){
                    TTorsionTestData testData = value.get(0);
                    sizeControlDto.setStation(testData.getProduce());
                    //尺寸标准
                    sizeControlDto.setSizeStandard(testData.getStandard());
                    sizeControlDto.setMachineNumber(testData.getMachineNumber());
                    sizeControlDto.setInspector(testData.getInspector());
                    sizeControlDto.setProductionUnit(testData.getProductionUnit());
                    sizeControlDto.setSpecification(testData.getNorms().doubleValue());
                    sizeControlDto.setCenter(testData.getNormsCore().doubleValue());
                    sizeControlDto.setUpperLimit(testData.getNormsUpperLimit().doubleValue());
                    sizeControlDto.setLowerLimit(testData.getNormsLowerLimit().doubleValue());
                    sizeControlDto.setCategory(testData.getCategory());
                    sizeControlDto.setSamplingMethod(testData.getSamplingQuantity()+"");
                    //x值求和
                    BigDecimal xSum =  value.stream().map(TTorsionTestData::getAverageValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                    //x值平均值用于计算
                    BigDecimal x = xSum.divide(BigDecimal.valueOf(value.size()), 3, BigDecimal.ROUND_HALF_UP);
                    sizeControlDto.setX(x.doubleValue());
                    //clx
                    sizeControlDto.setClx(x.doubleValue());
                    //r值求和
                    BigDecimal rSum = value.stream().map(TTorsionTestData::getRValue).reduce(BigDecimal.ZERO, BigDecimal::add);
                    //取(最大-最小差值)平均值
                    BigDecimal r = rSum.divide(BigDecimal.valueOf(value.size()), 3, BigDecimal.ROUND_HALF_UP);
                    //r值
                    sizeControlDto.setR(r.doubleValue());
                    //clr值
                    sizeControlDto.setClr(r.doubleValue());
                    //uclr值
                    sizeControlDto.setUclr(BigDecimalUtils.calculateUclr(rSum, BigDecimal.valueOf(value.size())).doubleValue());
                    //ex
                    BigDecimal ex = value.stream().map(TTorsionTestData::getSumValue).reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(value.size()), 3, BigDecimal.ROUND_HALF_UP);
                    sizeControlDto.setEx(ex.doubleValue());
                    //计算ca
                    BigDecimal ca = BigDecimalUtils.calculateExpression(xSum,BigDecimal.valueOf(value.size()),testData.getNormsCore());
                    sizeControlDto.setCa(ca.doubleValue());
                    //计算Sigma值
                    BigDecimal sigma = BigDecimalUtils.calculateStandardDeviation(value.stream().map(TTorsionTestData::getTestValue).collect(Collectors.toList()));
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
                    templateList = aggregate(value);
                }
                //导出excel
                String fileName = key+".xlsx";
                try(XSSFWorkbook workbook = new XSSFWorkbook(classPathResource.getInputStream())) {
                    XSSFSheet sheet = workbook.getSheetAt(0);
                    //设置sheet页名称
                    workbook.setSheetName(0,key);
                    // 获取工作表的绘图对象
                    XSSFDrawing drawing = sheet.createDrawingPatriarch();
                    if(sizeControlDto!=null){
                        ExcelUtils.modifyYAxis(drawing.getCharts().get(0), sizeControlDto.getLclx()-0.1d, sizeControlDto.getUclx()+0.1d); // 调用方法设置Y轴最小值为0，最大值为1
                        ExcelUtils.modifyYAxis(drawing.getCharts().get(1), 0, sizeControlDto.getUclr()+0.1d); // 调用方法设置Y轴最小值为0，最大值为1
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
        return fmTaskId;
    }

    public List<SizeControlListDto> aggregate(List<TTorsionTestData> dataList) {
        if (dataList == null || dataList.isEmpty()) {
            return new ArrayList<>();
        }
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");
        Map<String, List<TTorsionTestData>> groupedData =  new LinkedHashMap<>();

        // 第一步：将数据按照datestr和timestr的组合进行分组
        for (TTorsionTestData data : dataList) {
            String key = formatter.format(data.getDateStr()) + "|" + data.getTimeStr();
            groupedData.computeIfAbsent(key, k -> new ArrayList<>()).add(data);
        }

        // 第二步：从每个分组中选取前5个匹配的testvalue并设置到x1到x5
        List<SizeControlListDto> resultList = new ArrayList<>();
        for (Map.Entry<String, List<TTorsionTestData>> entry : groupedData.entrySet()) {
            List<TTorsionTestData> group = entry.getValue();
            if (!group.isEmpty()) {
                String[] keyParts = entry.getKey().split("\\|");
                SizeControlListDto dto = new SizeControlListDto();
                dto.setDate(keyParts[0]);
                dto.setTime(cn.com.pinai.center.utils.DateUtil.determineShift(keyParts[1]+":00"));
                for (int i = 0; i < Math.min(7, group.size()); i++) {
                    switch (i) {
                        case 0:
                            dto.setX1(group.get(i).getTestValue().doubleValue());
                            dto.setX9(group.get(i).getMaxValue().doubleValue());
                            dto.setX10(group.get(i).getMinValue().doubleValue());
                            dto.setX11(group.get(i).getSumValue().doubleValue());
                            dto.setX12(group.get(i).getAverageValue().doubleValue());
                            dto.setX13(group.get(i).getRValue().doubleValue());
                            dto.setTco(group.get(i).getTcoDc());
                            break;
                        case 1: dto.setX2(group.get(i).getTestValue().doubleValue()); break;
                        case 2: dto.setX3(group.get(i).getTestValue().doubleValue()); break;
                        case 3: dto.setX4(group.get(i).getTestValue().doubleValue()); break;
                        case 4: dto.setX5(group.get(i).getTestValue().doubleValue()); break;
                        case 5: dto.setX6(group.get(i).getTestValue().doubleValue()); break;
                        case 6: dto.setX7(group.get(i).getTestValue().doubleValue()); break;
                    }
                }
                resultList.add(dto);
            }
        }
        return resultList;
    }
}
