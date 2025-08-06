package cn.com.pinai.fm.controller;

import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.fm.api.feign.FmExportFeign;
import cn.com.pinai.fm.bean.api.req.FmExportTaskCreateReq;
import cn.com.pinai.fm.bean.api.req.FmImportExportPageQueryReq;
import cn.com.pinai.fm.bean.api.resp.FmImportExportOutInfo;
import cn.com.pinai.fm.bean.entity.FmImportExportEntity;
import cn.com.pinai.fm.bean.entity.FmImportExportQueryEntity;
import cn.com.pinai.fm.constant.FmResponseCode;
import cn.com.pinai.fm.converter.FmImportExportConverter;
import cn.com.pinai.fm.service.FmService;
import cn.com.pinai.service.minio.helper.MinioUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.IOException;
import java.util.Date;

@RestController
@RequestMapping(value = "/fm")
@Slf4j
@Api(value = "导入导出接口")
public class FmController implements FmExportFeign {

    @Resource
    private FmService fmService;
    @Resource
    private FmImportExportConverter fmImportExportConverter;
    @Resource
    private MinioUtil minioUtil;

    @ApiOperation(value = "创建导入任务")
    @PostMapping(value = "createImportTask")
    public Response<FmImportExportOutInfo> createImportTask(@RequestParam("file") MultipartFile file, @RequestParam("identifier") String identifier, @RequestParam("param") String param) {
        FmImportExportEntity taskEntity = fmService.createImportTask(file, identifier, param);
        return Response.ok(fmImportExportConverter.entityToOut(taskEntity));
    }

    @ApiOperation(value = "创建导出任务")
    @PostMapping(value = "createExportTask")
    public Response<FmImportExportOutInfo> createExportTask(@RequestBody FmExportTaskCreateReq fmExportTaskCreateReq) {
        FmImportExportEntity exportTask = fmService.createExportTask(fmExportTaskCreateReq);
        return Response.ok(fmImportExportConverter.entityToOut(exportTask));
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<FmImportExportOutInfo>> pageQuery(@RequestBody FmImportExportPageQueryReq fmImportExportPageQueryReq) {
        FmImportExportQueryEntity fmImportExportQueryEntity = fmImportExportConverter.fmQueryReqToEntity(fmImportExportPageQueryReq);
        fmImportExportQueryEntity.setCreateUser(TokenHelper.getUserId());
        PageQueryEntity pageQueryEntity = new PageQueryEntity(fmImportExportPageQueryReq.getPageIndex(), fmImportExportPageQueryReq.getPageSize());
        return Response.ok(fmImportExportConverter.pageEntityToPageOut(fmService.pageQuery(fmImportExportQueryEntity, pageQueryEntity)));
    }

    @ApiOperation(value = "下载文件")
    @PostMapping(value = "download")
    public Response downloadFile(@RequestParam(value = "fmTaskId") String fmTaskId, @RequestParam(value = "fileName") String fileName) {
        // TODO:是否需要权限校验
        try {
            String shareUrl = minioUtil.getShareUrl(fileName);
            return Response.ok(shareUrl);
        } catch (Exception e) {
            log.error("获取分享链接失败", e);
            return Response.fail(FmResponseCode.GET_DOWNLOAD_URL_FAIL);
        }
    }

    @ApiOperation(value = "下载模板文件")
    @GetMapping(value = "downloadTemplate")
    public void downloadTemplate(@RequestParam(value = "identifier") String identifier) throws IOException {
        fmService.downloadTemplate(identifier);
    }

    /**
     * 新增导出任务
     * @param fileAddress
     * @param total
     * @return
     */
    @Override
    public Response createExportFeign(String fileAddress, int total, Date start, Date end) {
        FmImportExportEntity taskEntity = fmService.createExportFeign(fileAddress,total,start,end);
        return Response.ok(taskEntity.getFmTaskId());
    }

    @Override
    public Response createCopyFeign(String fileAddress, int total, Date start, String fmTaskId) {
        FmImportExportEntity taskEntity = fmService.createCopyFeign(fileAddress,total,start,fmTaskId);
        return Response.ok(taskEntity.getFmTaskId());
    }

    @Override
    public Response updateFmFeign(String fmTaskId, String status,int total, int error) {
        return Response.ok(fmService.updateFmFeign(fmTaskId,status,total,error));
    }
}
