package cn.com.pinai.fm.controller;

import cn.com.pinai.fm.api.feign.UploadFileFeign;
import cn.com.pinai.fm.bean.api.resp.UploadFileOutput;
import cn.com.pinai.fm.bean.entity.UploadFileEntity;
import cn.com.pinai.fm.converter.UploadFileConverter;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.fm.service.UploadFileService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.util.Date;

@RestController
@RequestMapping(value = "/fm")
@Slf4j
@Api(value = "上传文件接口")
public class UploadFileController implements UploadFileFeign {

    @Resource
    private UploadFileService uploadFileService;

    @Resource
    private UploadFileConverter uploadFileConverter;

    @ApiOperation(value = "上传文件(文件名为uuid)")
    @PostMapping(value = "upload")
    @LogAnnotation
    public Response<UploadFileOutput> upload(@RequestParam("file") MultipartFile file) {
        UploadFileEntity fileEntity = uploadFileService.upload(file);
        return Response.ok(uploadFileConverter.entityToOut(fileEntity));
    }

    @ApiOperation(value = "上传文件(文件名为上传的名字)")
    @PostMapping(value = "uploadFile")
    @LogAnnotation
    public Response<UploadFileOutput> uploadFile(@RequestParam("file") MultipartFile file, @RequestParam("identifying") @NotBlank(message = "唯一标识不能为空") String identifying) {
        UploadFileEntity fileEntity = uploadFileService.uploadFile(file, identifying);
        return Response.ok(uploadFileConverter.entityToOut(fileEntity));
    }

    @ApiOperation(value = "治具上传文件")
    @PostMapping(value = "gaugeUpload")
    @LogAnnotation
    public Response<UploadFileOutput> gaugeUpload(@RequestParam("file") MultipartFile file) {
        UploadFileEntity fileEntity = uploadFileService.gaugeUpload(file);
        return Response.ok(uploadFileConverter.entityToOut(fileEntity));
    }

    @ApiOperation(value = "治具图纸批量上传")
    @PostMapping(value = "gaugeBatchUpload")
    @LogAnnotation
    public Response gaugeBatchUpload(@RequestParam("file") MultipartFile[] file) {
        uploadFileService.gaugeBatchUpload(file);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "验收文件上传")
    @PostMapping(value = "acceptanceFileUpload")
    @LogAnnotation
    public Response acceptanceFileUpload(@RequestParam("file") MultipartFile file, @RequestParam("gaugeCode") String gaugeCode, @RequestParam("gaugeName") String gaugeName, @RequestParam("acceptTime") Date acceptTime) {
        uploadFileService.acceptanceFileUpload(file, gaugeCode, gaugeName, acceptTime);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "工程试做文件上传")
    @PostMapping(value = "engineerFileUpload")
    @LogAnnotation
    public Response engineerFileUpload(@RequestParam("file") MultipartFile file, @RequestParam("gaugeCode") String gaugeCode, @RequestParam("gaugeName") String gaugeName) {
        uploadFileService.engineerFileUpload(file, gaugeCode, gaugeName);
        return Response.OK_VOID;
    }

    @Override
    @PostMapping(value = "persistent")
    public Response persistentFile(String fileAddress) {
        uploadFileService.persistentFile(fileAddress);
        return Response.OK_VOID;
    }

}
