package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.ProductionErrorAddReq;
import cn.com.pinai.center.bean.api.req.ProductionErrorEditReq;
import cn.com.pinai.center.bean.api.req.ProductionErrorPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ProductionErrorOutput;
import cn.com.pinai.center.bean.entity.ProductionErrorEntity;
import cn.com.pinai.center.bean.entity.ProductionErrorQueryEntity;
import cn.com.pinai.center.converter.ProductionErrorConverter;
import cn.com.pinai.center.service.ProductionErrorService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* 生产异常原因表 前端控制器
* </p>
*
* @author sw
* @since 2022-04-21 14:53:46
*/
@RestController
@RequestMapping("/production/error")
@Api(tags = "生产异常")
public class ProductionErrorController {

    @Resource
    private ProductionErrorService productionErrorService;
    @Resource
    private ProductionErrorConverter productionErrorConverter;

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated ProductionErrorAddReq productionErrorAddReq) {
        ProductionErrorEntity productionErrorEntity = productionErrorConverter.productionErrorDOAddToEntity
(productionErrorAddReq);
        productionErrorService.add(productionErrorEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated ProductionErrorEditReq productionErrorEditReq) {
        ProductionErrorEntity productionErrorEntity = productionErrorConverter.productionErrorDOEditToEntity(productionErrorEditReq);
        productionErrorService.edit(productionErrorEntity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<ProductionErrorOutput>> pageQuery(@RequestBody @Validated ProductionErrorPageQueryReq
productionErrorPageQueryReq) {
        ProductionErrorQueryEntity productionErrorQueryEntity = productionErrorConverter.productionErrorDOQueryToEntity(productionErrorPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(productionErrorPageQueryReq.getPageIndex(), productionErrorPageQueryReq.getPageSize());
        PageResult<ProductionErrorEntity> pageResult = productionErrorService.pageQuery(productionErrorQueryEntity,
pageQueryEntity);
        PageResult<ProductionErrorOutput> result = productionErrorConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response delete(@RequestParam(value = "errorCode") String errorCode) {
        productionErrorService.delete(errorCode);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "审核")
    @PostMapping(value = "audit")
    public Response audit(@RequestParam(value = "errorCode") String errorCode) {
        productionErrorService.audit(errorCode);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "反审核")
    @PostMapping(value = "cancelAudit")
    public Response cancelAudit(@RequestParam(value = "errorCode") String errorCode) {
        productionErrorService.cancelAudit(errorCode);
        return Response.OK_VOID;
    }

    /**
     * 模糊查询异常原因
     */
    @ApiOperation(value = "模糊查询异常原因")
    @GetMapping(value = "/list")
    public Response<List<ProductionErrorEntity>> errorList(@RequestParam(value = "errorReason", required = false)String errorReason) {
        return Response.ok(productionErrorService.queryErrorListByReason(errorReason));
    }

}