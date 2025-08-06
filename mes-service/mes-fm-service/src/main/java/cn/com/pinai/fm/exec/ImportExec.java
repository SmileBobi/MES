package cn.com.pinai.fm.exec;

import cn.com.pinai.fm.bean.entity.FmImportExportEntity;
import cn.com.pinai.fm.constant.FmBatchImportTaskEnum;
import cn.com.pinai.fm.constant.FmResponseCode;
import cn.com.pinai.fm.constant.FmTaskErrorMsg;
import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CommonResponseCode;
import cn.com.pinai.core.constant.GlobalConstant;
import cn.com.pinai.core.helper.FileHelper;
import cn.com.pinai.core.helper.UuidHelper;
import cn.com.pinai.fm.handler.FmHandlerManage;
import cn.com.pinai.fm.handler.imp.ExcelBatchImportHandler;
import cn.com.pinai.fm.handler.imp.ExcelImportHandler;
import cn.com.pinai.fm.repository.FmImportExportRepository;
import cn.com.pinai.service.helper.ResponseHelper;
import cn.com.pinai.service.minio.helper.MinioUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.io.IoUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.excel.EasyExcel;
import com.alibaba.excel.context.AnalysisContext;
import com.alibaba.excel.enums.CellDataTypeEnum;
import com.alibaba.excel.exception.ExcelDataConvertException;
import com.alibaba.excel.metadata.data.ReadCellData;
import com.alibaba.excel.read.listener.ReadListener;
import com.alibaba.excel.read.metadata.holder.ReadRowHolder;
import com.alibaba.excel.write.handler.RowWriteHandler;
import com.alibaba.excel.write.metadata.holder.WriteSheetHolder;
import com.alibaba.excel.write.metadata.holder.WriteTableHolder;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Component
@Slf4j
public class ImportExec {

    @Resource
    private MinioUtil minioUtil;
    @Resource
    private FmImportExportRepository fmImportExportRepository;
    @Resource
    private FmHandlerManage fmHandlerManage;

    @Async(value = GlobalConstant.BeanNameConstant.FM_TASK_EXECUTOR)
    public void execImportTask(FmImportExportEntity importExportEntity) {

        if (FmBatchImportTaskEnum.getEnumByIdentifier(importExportEntity.getIdentifier()) != null) {
            // 根据标识获取处理器
            ExcelBatchImportHandler excelBatchImportHandler = fmHandlerManage.getBatchImportHandler(importExportEntity.getIdentifier());
            //批导入处理
            batchImportHandler(importExportEntity, excelBatchImportHandler);
        } else {
            // 根据标识获取处理器
            ExcelImportHandler excelImportHandler = fmHandlerManage.getImportHandler(importExportEntity.getIdentifier());
            //单个导入处理
            importHandler(importExportEntity, excelImportHandler);
        }
    }

    public void downloadTemplate(String identifier) throws IOException {
        HttpServletResponse response = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getResponse();
        try {
            ExcelImportHandler excelImportHandler = fmHandlerManage.getImportHandler(identifier);
            response.setContentType("application/vnd.ms-excel");
            response.setCharacterEncoding("utf-8");
            // 这里URLEncoder.encode可以防止中文乱码 当然和easyexcel没有关系
            String fileName = URLEncoder.encode("测试", "UTF-8").replaceAll("\\+", "%20");
            response.setHeader("Content-disposition", "attachment;filename*=utf-8''" + fileName + ".xlsx");
            if (excelImportHandler == null) {
                ExcelBatchImportHandler excelBatchImportHandler = fmHandlerManage.getBatchImportHandler(identifier);
                // 这里需要设置不关闭流
                EasyExcel.write(response.getOutputStream(), excelBatchImportHandler.getHeadClass()).autoCloseStream(Boolean.FALSE).sheet("模板").doWrite(Collections.emptyList());
            } else {
                // 这里需要设置不关闭流
                EasyExcel.write(response.getOutputStream(), excelImportHandler.getHeadClass()).autoCloseStream(Boolean.FALSE).sheet("模板").doWrite(Collections.emptyList());
            }
        } catch (Exception e) {
            log.error("下载模板文件异常", e);
            ResponseHelper.writeJsonInfo(response, Response.fail(FmResponseCode.DOWNLOAD_TEMPLATE_FAIL));
        }
    }

    public void importHandler(FmImportExportEntity importExportEntity, ExcelImportHandler excelImportHandler) {

        if (excelImportHandler == null) {
            log.error("未知导入任务标识 : {}", importExportEntity.getIdentifier());
            fmImportExportRepository.executeError(importExportEntity.getFmTaskId(), FmTaskErrorMsg.UNKNOWN_IDENTIFIER);
            return;
        }

        InputStream inputStream = null;
        List<Object> allData = new ArrayList<>();
        try {
            // 读取文件
            try {
                inputStream = minioUtil.downloadFile(importExportEntity.getSaveFileName());
            } catch (Exception e) {
                log.error("读取文件异常", e);
                fmImportExportRepository.executeError(importExportEntity.getFmTaskId(), FmTaskErrorMsg.DOWNLOAD_FILE_ERROR);
                return;
            }
            // 获取识别码的处理器
            EasyExcel.read(inputStream, excelImportHandler.getHeadClass(), new ReadListener() {
                @Override
                public void invoke(Object data, AnalysisContext context) {
                    ReadRowHolder readRowHolder = context.readRowHolder();
                    boolean allEmpty = readRowHolder.getCellMap().values().stream()
                            .allMatch(cell -> cell instanceof ReadCellData<?>
                                    && ((ReadCellData<?>) cell).getType() == CellDataTypeEnum.EMPTY);
                    if (!allEmpty) {
                        allData.add(data);
                    }
                }

                @Override
                public void doAfterAllAnalysed(AnalysisContext context) {
                }
            }).autoTrim(Boolean.TRUE).ignoreEmptyRow(Boolean.TRUE).sheet().doRead();
        } catch (ExcelDataConvertException e) {
            log.error("第{}行，第{}列解析异常，数据为:{}", e.getRowIndex(), e.getColumnIndex(), e.getCellData().getStringValue());
            fmImportExportRepository.executeError(importExportEntity.getFmTaskId(), String.format(FmTaskErrorMsg.DATA_CONVERTER_ERROR, e.getRowIndex() + 1, e.getColumnIndex()));
            return;
        } catch (Exception e) {
            log.error("解析导入文件异常", e);
            fmImportExportRepository.executeError(importExportEntity.getFmTaskId(), e.getMessage());
            return;
        } finally {
            IoUtil.close(inputStream);
        }

        int total = allData.size();
        // 写入总量
        fmImportExportRepository.taskExecute(importExportEntity.getFmTaskId(), total, Boolean.TRUE);

        // 失败列表
        List<Object> failData = new ArrayList<>();
        List<String> errorMessageList = new ArrayList<>();

        for (Object data : allData) {
            if (data instanceof ImportRequest) {
                // 获取参数
                String param = importExportEntity.getParam();
                ImportRequest importRequest = JSONUtil.toBean(param, ImportRequest.class);
                ((ImportRequest) data).setImportType(importRequest.getImportType());
                ((ImportRequest) data).setUserId(importExportEntity.getCreateUser());
            }
            Response response = null;
            try {
                response = excelImportHandler.saveData(data);
            } catch (Exception e) {
                log.error("执行保存操作异常未捕获", e);
                response = Response.fail(CommonResponseCode.SERVER_ERROR);
            }
            if (!response.isSuccess()) {
                failData.add(data);
                String errorMessage = response.getMessage();
                errorMessageList.add(StrUtil.blankToDefault(errorMessage, StrUtil.EMPTY));
            }
        }

        String failFileName = StrUtil.EMPTY;

        if (CollectionUtil.isNotEmpty(failData)) {
            ByteArrayInputStream failFileInputStream = null;
            try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                EasyExcel.write(outputStream, excelImportHandler.getHeadClass()).sheet().registerWriteHandler(new RowWriteHandler() {
                    @Override
                    public void afterRowDispose(WriteSheetHolder writeSheetHolder, WriteTableHolder writeTableHolder, Row row, Integer relativeRowIndex, Boolean isHead) {
                        short lastCellNum = row.getLastCellNum();
                        CellStyle cellStyle = row.getCell(lastCellNum - 1).getCellStyle();
                        row.createCell(lastCellNum);
                        Cell cell = row.getCell(lastCellNum);
                        cell.setCellStyle(cellStyle);
                        if (isHead) {
                            cell.setCellValue("失败原因");
                        } else {
                            cell.setCellValue(errorMessageList.get(row.getRowNum() - 1));
                        }
                    }
                }).doWrite(failData);
                failFileInputStream = new ByteArrayInputStream(outputStream.toByteArray());
                failFileName = UuidHelper.getSimpleUuid() + StrUtil.DOT + FileHelper.getSuffix(importExportEntity.getOriginalFileName());
                minioUtil.uploadFile(failFileName, failFileInputStream);
            } catch (Exception e) {
                // TODO
                log.error("上传失败文件异常", e);
                log.error("导入失败数据 : {}", JSONUtil.toJsonStr(failData));
            } finally {
                IoUtil.close(failFileInputStream);
            }
        }

        // 失败数量
        int failCount = failData.size();
        // 成功数量
        int successCount = total - failCount;
        fmImportExportRepository.taskComplete(importExportEntity.getFmTaskId(), successCount, failCount, StrUtil.EMPTY, failFileName);
    }

    public void batchImportHandler(FmImportExportEntity importExportEntity, ExcelBatchImportHandler excelImportHandler) {
        if (excelImportHandler == null) {
            log.error("未知导入任务标识 : {}", importExportEntity.getIdentifier());
            fmImportExportRepository.executeError(importExportEntity.getFmTaskId(), FmTaskErrorMsg.UNKNOWN_IDENTIFIER);
            return;
        }

        InputStream inputStream = null;
        List<Object> allData = new ArrayList<>();
        try {
            // 读取文件
            try {
                inputStream = minioUtil.downloadFile(importExportEntity.getSaveFileName());
            } catch (Exception e) {
                log.error("读取文件异常", e);
                fmImportExportRepository.executeError(importExportEntity.getFmTaskId(), FmTaskErrorMsg.DOWNLOAD_FILE_ERROR);
                return;
            }
            // 获取识别码的处理器
            EasyExcel.read(inputStream, excelImportHandler.getHeadClass(), new ReadListener() {
                @Override
                public void invoke(Object data, AnalysisContext context) {
                    allData.add(data);
                }

                @Override
                public void doAfterAllAnalysed(AnalysisContext context) {
                }
            }).autoTrim(Boolean.TRUE).ignoreEmptyRow(Boolean.TRUE).sheet().doRead();
        } catch (ExcelDataConvertException e) {
            log.error("第{}行，第{}列解析异常，数据为:{}", e.getRowIndex(), e.getColumnIndex(), e.getCellData().getStringValue());
            fmImportExportRepository.executeError(importExportEntity.getFmTaskId(), String.format(FmTaskErrorMsg.DATA_CONVERTER_ERROR,
                    e.getRowIndex() + 1, e.getColumnIndex()));
            return;
        } catch (Exception e) {
            log.error("解析导入文件异常", e);
            fmImportExportRepository.executeError(importExportEntity.getFmTaskId(), e.getMessage());
            return;
        } finally {
            IoUtil.close(inputStream);
        }

        int total = allData.size();
        // 写入总量
        fmImportExportRepository.taskExecute(importExportEntity.getFmTaskId(), total, Boolean.TRUE);

        // 失败列表
        List<Object> failData = new ArrayList<>();
        List<String> errorMessageList = new ArrayList<>();

        // 获取参数
        String param = importExportEntity.getParam();
        ImportRequest importRequest = JSONUtil.toBean(param, ImportRequest.class);
        Response response = null;
        try {
            for (Object data :
                    allData) {
                // 获取参数
                ((ImportRequest) data).setImportType(importRequest.getImportType());
                ((ImportRequest) data).setUserId(importExportEntity.getCreateUser());
            }
            response = excelImportHandler.saveBatchData(allData, importRequest.getImportType());
        } catch (Exception e) {
            log.error("执行保存操作异常未捕获", e);
            response = Response.fail(CommonResponseCode.SERVER_ERROR);
        }
        if (!response.isSuccess()) {
            failData = allData;
            String errorMessage = response.getMessage();
            errorMessageList.add(StrUtil.blankToDefault(errorMessage, StrUtil.EMPTY));
        }

        String failFileName = StrUtil.EMPTY;

        if (CollectionUtil.isNotEmpty(failData)) {
            ByteArrayInputStream failFileInputStream = null;
            try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
                EasyExcel.write(outputStream, excelImportHandler.getHeadClass()).sheet().registerWriteHandler(new RowWriteHandler() {
                    @Override
                    public void afterRowDispose(WriteSheetHolder writeSheetHolder, WriteTableHolder writeTableHolder, Row row, Integer relativeRowIndex, Boolean isHead) {
                        short lastCellNum = row.getLastCellNum();
                        CellStyle cellStyle = row.getCell(lastCellNum - 1).getCellStyle();
                        row.createCell(lastCellNum);
                        Cell cell = row.getCell(lastCellNum);
                        cell.setCellStyle(cellStyle);
                        if (isHead) {
                            cell.setCellValue("失败原因");
                        } else {
                            cell.setCellValue(errorMessageList.get(0));
                        }
                    }
                }).doWrite(failData);
                failFileInputStream = new ByteArrayInputStream(outputStream.toByteArray());
                failFileName = UuidHelper.getSimpleUuid() + StrUtil.DOT + FileHelper.getSuffix(importExportEntity.getOriginalFileName());
                minioUtil.uploadFile(failFileName, failFileInputStream);
            } catch (Exception e) {
                // TODO
                log.error("上传失败文件异常", e);
                log.error("导入失败数据 : {}", JSONUtil.toJsonStr(failData));
            } finally {
                IoUtil.close(failFileInputStream);
            }
        }

        // 失败数量
        int failCount = failData.size();
        // 成功数量
        int successCount = total - failCount;

        fmImportExportRepository.taskComplete(importExportEntity.getFmTaskId(), successCount, failCount, StrUtil.EMPTY, failFileName);
    }

}
