package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.CertificateApprovalUserAddReq;
import cn.com.pinai.center.bean.api.req.CertificateApprovalUserEditReq;
import cn.com.pinai.center.bean.api.req.CertificateApprovalUserPageQueryReq;
import cn.com.pinai.center.bean.api.resp.CertificateApprovalUserOutput;
import cn.com.pinai.center.bean.entity.CertificateApprovalUserEntity;
import cn.com.pinai.center.bean.entity.CertificateApprovalUserQueryEntity;
import cn.com.pinai.center.converter.CertificateApprovalUserConverter;
import cn.com.pinai.center.service.CertificateApprovalUserService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
* <p>
* 证书审批人表 前端控制器
* </p>
*
* @author pinai
* @since 2024-01-15 14:27:17
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("/center/CertificateApprovalUser")
// TODO:定义API
@Api(tags = "证书审批人")
public class CertificateApprovalUserController {

    @Resource
    private CertificateApprovalUserService certificateApprovalUserService;
    @Resource
    private CertificateApprovalUserConverter certificateApprovalUserConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated CertificateApprovalUserAddReq certificateApprovalUserAddReq) {
        CertificateApprovalUserEntity certificateApprovalUserEntity = certificateApprovalUserConverter.certificateApprovalUserDOAddToEntity
(certificateApprovalUserAddReq);
        certificateApprovalUserService.add(certificateApprovalUserEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated CertificateApprovalUserEditReq certificateApprovalUserEditReq) {
        CertificateApprovalUserEntity certificateApprovalUserEntity = certificateApprovalUserConverter.certificateApprovalUserDOEditToEntity(certificateApprovalUserEditReq);
        certificateApprovalUserService.edit(certificateApprovalUserEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<CertificateApprovalUserOutput>> pageQuery(@RequestBody @Validated CertificateApprovalUserPageQueryReq
certificateApprovalUserPageQueryReq) {
        CertificateApprovalUserQueryEntity certificateApprovalUserQueryEntity = certificateApprovalUserConverter.certificateApprovalUserDOQueryToEntity(certificateApprovalUserPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(certificateApprovalUserPageQueryReq.getPageIndex(), certificateApprovalUserPageQueryReq.getPageSize());
        PageResult<CertificateApprovalUserEntity> pageResult = certificateApprovalUserService.pageQuery(certificateApprovalUserQueryEntity,
pageQueryEntity);
        PageResult<CertificateApprovalUserOutput> result = certificateApprovalUserConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam("id") String id) {
        certificateApprovalUserService.delete(id);
        return Response.OK_VOID;
    }
}