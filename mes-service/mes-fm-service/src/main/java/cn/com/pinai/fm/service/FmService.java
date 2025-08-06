package cn.com.pinai.fm.service;

import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.fm.bean.api.req.FmExportTaskCreateReq;
import cn.com.pinai.fm.bean.entity.ExcelErrorDataEntity;
import cn.com.pinai.fm.bean.entity.FmImportExportEntity;
import cn.com.pinai.fm.bean.entity.FmImportExportQueryEntity;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;

public interface FmService {

    FmImportExportEntity createImportTask(MultipartFile file, String identifier, String param);

    FmImportExportEntity createExportTask(FmExportTaskCreateReq fmExportTaskCreateReq);

    PageResult<FmImportExportEntity> pageQuery(FmImportExportQueryEntity fmImportExportQueryEntity, PageQueryEntity pageQueryEntity);

    void downloadTemplate(String identifier) throws IOException;

    FmImportExportEntity createExportFeign(String fileAddress, int total, Date start, Date end);

    /**
     * 自定义导入-生成报错文件
     * @param dataClass
     * @param file
     * @param errorDataEntity
     */
    void createImportTask(Class<?> dataClass, MultipartFile file, ExcelErrorDataEntity errorDataEntity);

    FmImportExportEntity createCopyFeign(String fileAddress, int total, Date start, String fmTaskId);

    boolean updateFmFeign(String fmTaskId, String status,int total,int error);
}
