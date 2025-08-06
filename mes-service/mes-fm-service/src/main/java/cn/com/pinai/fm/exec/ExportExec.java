package cn.com.pinai.fm.exec;

import cn.com.pinai.center.bean.api.entity.FirstSampleCheckDataEntity;
import cn.com.pinai.center.bean.api.entity.ProcessConditionControlExcelExportDataEntity;
import cn.com.pinai.center.bean.api.resp.FirstSampleReportOutInfo;
import cn.com.pinai.center.bean.api.resp.ProcessConditionControlRecordsOutInfo;
import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.GlobalConstant;
import cn.com.pinai.core.helper.FileHelper;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.fm.bean.entity.FirstSampleReportExportTitleEntity;
import cn.com.pinai.fm.bean.entity.FmImportExportEntity;
import cn.com.pinai.fm.bean.entity.ProcessConditionControlExportTitleEntity;
import cn.com.pinai.fm.constant.FmTaskErrorMsg;
import cn.com.pinai.fm.converter.FmImportExportConverter;
import cn.com.pinai.fm.handler.FmHandlerManage;
import cn.com.pinai.fm.handler.exp.ExcelExportHandler;
import cn.com.pinai.fm.handler.exp.FirstSampleExcelExportHandler;
import cn.com.pinai.fm.handler.exp.ProcessConditionControlExcelExportHandler;
import cn.com.pinai.fm.repository.FmImportExportRepository;
import cn.com.pinai.fm.utils.TemplateExcelUtils;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.ExcelWriter;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.metadata.data.ImageData;
import com.alibaba.excel.metadata.data.WriteCellData;
import com.alibaba.excel.support.ExcelTypeEnum;
import com.alibaba.excel.util.IoUtils;
import com.alibaba.excel.write.metadata.WriteSheet;
import com.alibaba.excel.write.metadata.fill.FillConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.springframework.core.io.ClassPathResource;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
@Slf4j
public class ExportExec {

    private static final int MAX_ROW_NUM = 200000;

    private static final String DATE_FORMAT = "MMddHHmm";

    private static final String EXPORT_FILE_SUFFIX = ".xlsx";

    @Resource
    private MinioUtil minioUtil;
    @Resource
    private FmImportExportRepository fmImportExportRepository;
    @Resource
    private FmHandlerManage fmHandlerManage;
    @Resource
    private FmImportExportConverter fmImportExportConverter;

    @Async(value = GlobalConstant.BeanNameConstant.FM_TASK_EXECUTOR)
    public void execExportTask(FmImportExportEntity fmImportExportEntity) {
        // 获取导出任务
        ExcelExportHandler exportHandler = fmHandlerManage.getExportHandler(fmImportExportEntity.getIdentifier());
        if (exportHandler == null) {
            log.error("未知导出任务标识 {}", fmImportExportEntity.getIdentifier());
            fmImportExportRepository.executeError(fmImportExportEntity.getFmTaskId(), FmTaskErrorMsg.UNKNOWN_IDENTIFIER);
            return;
        }

        // 转换参数
        PageQueryRequest param = (PageQueryRequest) JSONUtil.toBean(fmImportExportEntity.getParam(), exportHandler.getParamClass());
        long pageSize = exportHandler.getPageSize();
        param.setPageSize(pageSize);
        param.setPageIndex(1L);

        // 实际导出的总数
        int total = 0;

        fmImportExportRepository.taskExecute(fmImportExportEntity.getFmTaskId(), fmImportExportEntity.getTotal(), Boolean.TRUE);

        ByteArrayOutputStream outputStream = null;
        ExcelWriter excelWriter = null;
        try {
            outputStream = new ByteArrayOutputStream();
            excelWriter = EasyExcel.write(outputStream, exportHandler.getHeadClass()).build();
            int sheetNo = 0;
            WriteSheet writeSheet = this.buildWriteSheet(sheetNo);
            // 获取所有需要导出的数据
            Response<List<?>> response = exportHandler.getDataList(param);
            if (!response.isSuccess()) {
                fmImportExportRepository.executeError(fmImportExportEntity.getFmTaskId(), response.getMessage());
                return;
            }
            // 获取总量
            long expectedTotal = response.getData().size();
            // 总页数
            long maxPageIndex = (long) Math.ceil((double) expectedTotal / pageSize);
            // 更新导出任务的总数、状态
            fmImportExportRepository.taskExecute(fmImportExportEntity.getFmTaskId(), (int) expectedTotal, Boolean.FALSE);
            //首检报告下载单独处理
            if(exportHandler.getClass().isAssignableFrom(FirstSampleExcelExportHandler.class)){
                //文件模板输入流，将excel模板放到resources目录下
                InputStream inputStream = new ClassPathResource("/templates/FirstSampleTemplate.xlsx").getInputStream();
                FirstSampleReportOutInfo info = null;
                if(expectedTotal > 0){
                    info = (FirstSampleReportOutInfo)response.getData().get(0);
                }
                //标题数据
                FirstSampleReportExportTitleEntity exportTitleEntity = fmImportExportConverter.outInfoToExportTitle(info);

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                exportTitleEntity.setCreateDate(sdf.format(info.getCreateTime()));

                //列表数据
                List<FirstSampleCheckDataEntity> details = info.getCheckDataEntities();

                //插入图片
                String fileAddress = info.getFileAddress();
                if(fileAddress != null){
                    WriteCellData<Void> voidWriteCellData = imageCells(fileAddress);
                    exportTitleEntity.setImageInputStream(voidWriteCellData);
                }

                excelWriter = EasyExcel.write(outputStream, exportHandler.getHeadClass()).withTemplate(inputStream).excelType(ExcelTypeEnum.XLSX).build();
                WriteSheet sheet = EasyExcel.writerSheet(0).build();
                //填充列表开启自动换行,自动换行表示每次写入一条list数据是都会重新生成一行空行,此选项默认是关闭的,需要提前设置为true
                FillConfig fillConfig = FillConfig.builder().forceNewRow(false).build();
                //填充标题
                excelWriter.fill(exportTitleEntity,sheet);
                //填充数据
                excelWriter.fill(details,fillConfig,sheet);
            }else if(exportHandler.getClass().isAssignableFrom(ProcessConditionControlExcelExportHandler.class)){
                //文件模板输入流，将excel模板放到resources目录下
                InputStream inputStream = new ClassPathResource("/templates/ProcessConditionControlTemplate.xlsx").getInputStream();
                ProcessConditionControlRecordsOutInfo info = null;
                if(expectedTotal > 0){
                    info = (ProcessConditionControlRecordsOutInfo)response.getData().get(0);
                }

                //标题数据
                ProcessConditionControlExportTitleEntity exportTitleEntity = fmImportExportConverter.infoToExportTitle(info);

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                exportTitleEntity.setCheckTime(sdf.format(info.getCheckTime()));

                //列表数据
                List<ProcessConditionControlExcelExportDataEntity> details = info.getExportDataEntities();

                excelWriter = EasyExcel.write(outputStream, exportHandler.getHeadClass()).withTemplate(inputStream).excelType(ExcelTypeEnum.XLSX).build();
                WriteSheet sheet = EasyExcel.writerSheet(0).build();
                //填充列表开启自动换行,自动换行表示每次写入一条list数据是都会重新生成一行空行,此选项默认是关闭的,需要提前设置为true
                FillConfig fillConfig = FillConfig.builder().forceNewRow(false).build();
                //填充标题
                excelWriter.fill(exportTitleEntity,sheet);
                //填充数据
                excelWriter.fill(details,fillConfig,sheet);
            } else{
                // 按照指定数量数据进行分组
                List<List<?>> exportList = splitList(response.getData(), MAX_ROW_NUM);
                // 写入后面的数据
                for (int i = 0; i < exportList.size(); i++) {

                    if (CollectionUtil.isEmpty(exportList.get(i))) {
                        break;
                    }
                    // Excel写入数据
                    excelWriter.write(exportList.get(i), writeSheet);
                    // 计算导入成功的数量
                    total += exportList.get(i).size();
                    // 新建sheet
                    sheetNo++;
                    writeSheet = buildWriteSheet(sheetNo);

                }
            }
        } catch (Exception e) {
            log.error("生成文件异常", e);
            fmImportExportRepository.executeError(fmImportExportEntity.getFmTaskId(), FmTaskErrorMsg.GENERATE_FILE_ERROR);
        } finally {
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }

        ByteArrayInputStream inputStream = null;
        try {
            if (total >= 0) {
                inputStream = new ByteArrayInputStream(outputStream.toByteArray());
                String fileName = FileHelper.getNameExcludeSuffix(fmImportExportEntity.getOriginalFileName()) + StrUtil.DASHED + UuidHelper.getSimpleUuid()
                        + StrUtil.DOT + FileHelper.getSuffix(fmImportExportEntity.getOriginalFileName());
                minioUtil.uploadFile(fileName, inputStream);
                fmImportExportRepository.taskComplete(fmImportExportEntity.getFmTaskId(), total, 0, fileName, StrUtil.EMPTY);
            }
        } catch (Exception e) {
            log.error("上传文件异常", e);
            fmImportExportRepository.executeError(fmImportExportEntity.getFmTaskId(), FmTaskErrorMsg.EXPORT_FILE_ERROR);
        } finally {
            IoUtil.close(inputStream);
            IoUtil.close(outputStream);
            if (excelWriter != null) {
                excelWriter.finish();
            }
        }
    }

    private WriteSheet buildWriteSheet(int sheetNo) {
        return EasyExcel.writerSheet(sheetNo, "Sheet" + sheetNo).build();
    }


    /**
     * 按指定大小，分隔集合，将集合按规定个数分为n个部分
     *
     * @param <T>
     * @param list
     * @param len
     * @return
     */
    public List<List<?>> splitList(List<?> list, int len) {

        if (list == null || list.isEmpty() || len < 1) {
            return Collections.emptyList();
        }

        List<List<?>> result = new ArrayList<>();

        int size = list.size();
        int count = (size + len - 1) / len;

        for (int i = 0; i < count; i++) {
            List<?> subList = list.subList(i * len, ((i + 1) * len > size ? size : len * (i + 1)));
            result.add(subList);
        }

        return result;
    }

    /**
     * 从URL获取图片并转换为字节数组
     * @param imageUrl 图片的URL地址
     * @return 图片的字节数组
     * @throws Exception 网络请求或读取数据时可能抛出的异常
     */
    public static byte[] getImageBytesFromUrl(String imageUrl) throws Exception {
        URL url = new URL(imageUrl);
        try (InputStream in = url.openStream();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            // 使用 Channels 和 ByteBuffer 来高效读写数据
            ReadableByteChannel rbc = Channels.newChannel(in);
            ByteBuffer buffer = ByteBuffer.allocate(1024);
            int bytesRead;
            while ((bytesRead = rbc.read(buffer)) != -1) {
                buffer.flip();
                out.write(buffer.array(), 0, bytesRead);
                buffer.clear();
            }
            return out.toByteArray();
        }
    }

    /**
     * Excel所有图片设置
     *
     * @param fileAddress
     * @return
     * @throws IOException
     */
    public static WriteCellData<Void> imageCells(String fileAddress) throws IOException {
        byte[] bytes = null;
        URL url = new URL(fileAddress);
        try (InputStream in = url.openStream();
             ByteArrayOutputStream out = new ByteArrayOutputStream()) {

            // 使用 Channels 和 ByteBuffer 来高效读写数据
            ReadableByteChannel rbc = Channels.newChannel(in);
            ByteBuffer buffer = ByteBuffer.allocate(1024);
            int bytesRead;
            while ((bytesRead = rbc.read(buffer)) != -1) {
                buffer.flip();
                out.write(buffer.array(), 0, bytesRead);
                buffer.clear();
            }
            bytes = out.toByteArray();
        }

        WriteCellData<Void> writeCellData = new WriteCellData<>();
        // 这里可以设置为 EMPTY 则代表不需要其他数据了
        writeCellData.setType(CellDataTypeEnum.EMPTY);

        // 可以放入多个图片
        List<ImageData> imageDataList = new ArrayList<>();
        writeCellData.setImageDataList(imageDataList);


        ImageData imageData = new ImageData();
        imageDataList.add(imageData);
        // 设置图片
        imageData.setImage(bytes);

        String[] split = fileAddress.split("//.");
        String pictureType = split[split.length-1];

        // 图片类型
//        if(pictureType.equals("emf")){
//            imageData.setImageType(ImageData.ImageType.PICTURE_TYPE_EMF);
//        }else if(pictureType.equals("wmf")){
//            imageData.setImageType(ImageData.ImageType.PICTURE_TYPE_WMF);
//        }else if(pictureType.equals("pict")){
//            imageData.setImageType(ImageData.ImageType.PICTURE_TYPE_PICT);
//        }else if(pictureType.equals("jpeg")){
//            imageData.setImageType(ImageData.ImageType.PICTURE_TYPE_JPEG);
//        }else if(pictureType.equals("png")){
//            imageData.setImageType(ImageData.ImageType.PICTURE_TYPE_PNG);
//        }else if(pictureType.equals("dib")){
//            imageData.setImageType(ImageData.ImageType.PICTURE_TYPE_DIB);
//        }else {
//            log.error("未知图片类型");
//        }

        //获取远程图片的宽高
        URLConnection connection = url.openConnection();
        InputStream inputStream = connection.getInputStream();
        BufferedImage image = ImageIO.read(inputStream);
        Double imageWidth = Double.valueOf(image.getWidth());
        Double imageHight = Double.valueOf(image.getHeight());

        Integer top = 0;
        Integer left = 0;
        //厘米转换成像素
        Double rowLength = 0.6 * 28;
        Double columLength = 1.9 * 28;
        while (true){
            if(imageHight < rowLength && imageWidth < columLength){
                //计算边框值
                top = Math.toIntExact(Math.round((rowLength - imageHight)/2));
                left = Math.toIntExact(Math.round((columLength - imageWidth)/2));
                break;
            }else {
                imageHight = imageHight*0.8;
                imageWidth = imageWidth*0.8;
            }
        }

        // 上 右 下 左 需要留空，这个类似于 css 的 margin；这里实测 不能设置太大 超过单元格原始大小后 打开会提示修复。暂时未找到很好的解法。
        imageData.setTop(top);
        imageData.setRight(left);
        imageData.setBottom(top);
        imageData.setLeft(left);

        // * 设置图片的位置。Relative表示相对于当前的单元格index。first是左上点，last是对角线的右下点，这样确定一个图片的位置和大小。
        // 目前填充模板的图片变量是images，index：row=7,column=0。所有图片都基于此位置来设置相对位置
        // 第1张图片相对位置
        imageData.setRelativeFirstRowIndex(0);
        imageData.setRelativeFirstColumnIndex(0);
        imageData.setRelativeLastRowIndex(3);
        imageData.setRelativeLastColumnIndex(3);


        return writeCellData;
    }

}
