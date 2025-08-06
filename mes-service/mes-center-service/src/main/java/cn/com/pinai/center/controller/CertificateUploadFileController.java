package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.CertificateUploadFileOutput;
import cn.com.pinai.center.bean.api.resp.GaugeOutput;
import cn.com.pinai.center.bean.entity.CertificateUploadFileEntity;
import cn.com.pinai.center.bean.entity.CertificateUploadFileQueryEntity;
import cn.com.pinai.center.bean.entity.GaugeEntity;
import cn.com.pinai.center.bean.entity.GaugeQueryEntity;
import cn.com.pinai.center.converter.CertificateUploadFileConverter;
import cn.com.pinai.center.converter.GaugeConverter;
import cn.com.pinai.center.service.CertificateUploadFileService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.req.BatchRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.BatchHelper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* 证书上传文件表 前端控制器
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:24
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/CertificateUploadFile")
// TODO:定义API
@Api(tags = "证书文件")
public class CertificateUploadFileController {

    @Resource
    private CertificateUploadFileService certificateUploadFileService;
    @Resource
    private CertificateUploadFileConverter certificateUploadFileConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated CertificateUploadFileAddReq certificateUploadFileAddReq) {
        CertificateUploadFileEntity certificateUploadFileEntity = certificateUploadFileConverter.certificateUploadFileDOAddToEntity
(certificateUploadFileAddReq);
        certificateUploadFileService.add(certificateUploadFileEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated CertificateUploadFileEditReq certificateUploadFileEditReq) {
        CertificateUploadFileEntity certificateUploadFileEntity = certificateUploadFileConverter.certificateUploadFileDOEditToEntity(certificateUploadFileEditReq);
        certificateUploadFileService.edit(certificateUploadFileEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<CertificateUploadFileOutput>> pageQuery(@RequestBody @Validated CertificateUploadFilePageQueryReq
certificateUploadFilePageQueryReq) {
        CertificateUploadFileQueryEntity certificateUploadFileQueryEntity = certificateUploadFileConverter.certificateUploadFileDOQueryToEntity(certificateUploadFilePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(certificateUploadFilePageQueryReq.getPageIndex(), certificateUploadFilePageQueryReq.getPageSize());
        PageResult<CertificateUploadFileEntity> pageResult = certificateUploadFileService.pageQuery(certificateUploadFileQueryEntity,
pageQueryEntity);
        PageResult<CertificateUploadFileOutput> result = certificateUploadFileConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

//    @ApiOperation(value = "证书文件上传")
//    @PostMapping(value = "certificateUploadFile")
//    public Response certificateUploadFile(@RequestParam("files") MultipartFile[] files, @RequestParam("materialCode") String materialCode, @RequestParam("materialName") String materialName) {
//        certificateUploadFileService.certificateUploadFile(files,materialCode,materialName);
//        return Response.OK_VOID;
//    }

    @ApiOperation(value = "证书文件地址上传")
    @PostMapping(value = "certificateUploadFile")
    public Response certificateUploadFile(@RequestBody @Validated CertificateUploadFileReq certificateUploadFileReq) {
        certificateUploadFileService.certificateUploadFile(certificateUploadFileReq);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> delete(@RequestBody @Validated CertificateUploadFileDelReq certificateUploadFileDelReq) {
        return Response.ok(certificateUploadFileService.delete(certificateUploadFileDelReq));
    }

    @ApiOperation(value = "证书文件查询")
    @PostMapping(value = "queryList")
    public Response<List<CertificateUploadFileOutput>> queryList(@RequestParam("certificateId") String certificateId) {
        return Response.ok(certificateUploadFileConverter.entitiesToOutList(certificateUploadFileService.queryListByCertificateId(certificateId)));
    }
}