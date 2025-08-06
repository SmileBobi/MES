package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.CertificateAddReq;
import cn.com.pinai.center.bean.api.req.CertificateEditReq;
import cn.com.pinai.center.bean.api.req.CertificatePageQueryReq;
import cn.com.pinai.center.bean.api.resp.CertificateOutput;
import cn.com.pinai.center.bean.entity.CertificateEntity;
import cn.com.pinai.center.bean.entity.CertificateQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.converter.CertificateConverter;
import cn.com.pinai.center.converter.GaugeConverter;
import cn.com.pinai.center.service.CertificateService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.req.BatchRequest;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.service.batch.BatchTypeEnum;
import cn.com.pinai.service.helper.BatchHelper;
import cn.com.pinai.user.api.resp.MaterialOutInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
* <p>
* 物料表 前端控制器
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:09
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/Certificate")
// TODO:定义API
@Api(tags = "证书审批")
public class CertificateController {

    @Resource
    private CertificateService certificateService;
    @Resource
    private CertificateConverter certificateConverter;
    @Resource
    private GaugeConverter gaugeConverter;
    @Resource
    private BatchHelper batchHelper;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated CertificateAddReq certificateAddReq) {
        CertificateEntity certificateEntity = certificateConverter.certificateDOAddToEntity
(certificateAddReq);
        certificateService.add(certificateEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated CertificateEditReq certificateEditReq) {
        CertificateEntity certificateEntity = certificateConverter.certificateDOEditToEntity(certificateEditReq);
        certificateService.edit(certificateEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<CertificateOutput>> pageQuery(@RequestBody @Validated CertificatePageQueryReq
certificatePageQueryReq) {
        CertificateQueryEntity certificateQueryEntity = certificateConverter.certificateDOQueryToEntity(certificatePageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(certificatePageQueryReq.getPageIndex(), certificatePageQueryReq.getPageSize());
        PageResult<CertificateEntity> pageResult = certificateService.pageQuery(certificateQueryEntity,
pageQueryEntity);
        PageResult<CertificateOutput> result = certificateConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

    @PostMapping(value = "batchHandle")
    @LogAnnotation
    @ApiOperation(value = "批量审核处理")
    public Response batchHandle(@RequestBody @Validated BatchRequest req) {
        BatchEntity batchEntity = gaugeConverter.batchToEntity(req);
        BatchHandleEntity handleEntity = batchHelper.handler(BatchTypeEnum.CERTIFICATE.getType(), batchEntity);
        return Response.ok(handleEntity);
    }


    @ApiOperation(value = "根据物料编码获取详情信息")
    @GetMapping(value = "detail")
    public Response<CertificateEntity> detail(@RequestParam("materialCode") String materialCode) {
        CertificateEntity certificateEntity = certificateService.detail(materialCode);
        return Response.ok(certificateEntity);
    }
}