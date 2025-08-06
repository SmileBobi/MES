package cn.com.pinai.center.controller;


import cn.com.pinai.center.api.feign.PreProcessOrderRelationFeign;
import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationAddReq;
import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationDelReq;
import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationPageQueryReq;
import cn.com.pinai.center.bean.api.resp.PreProcessOrderRelationOutput;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationEntity;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationImportEntity;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationQueryEntity;
import cn.com.pinai.center.converter.PreProcessOrderRelationConverter;
import cn.com.pinai.center.service.PreProcessOrderRelationService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.excel.ExcelImportPreProcessOrderRelation;
import cn.com.pinai.user.feign.ExcelImportPreProcessOrderRelationFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
* <p>
* cu标签 前端控制器
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
@RestController
@RequestMapping("/center/preProcessOrderRelation")
@Api(tags = "前制程订单关联管理")
public class PreProcessOrderRelationController implements ExcelImportPreProcessOrderRelationFeign, PreProcessOrderRelationFeign {

    @Resource
    private PreProcessOrderRelationService preProcessOrderRelationService;
    @Resource
    private PreProcessOrderRelationConverter preProcessOrderRelationConverter;

    @Override
    public Response importSingleData(ExcelImportPreProcessOrderRelation data) {
        PreProcessOrderRelationImportEntity entity = preProcessOrderRelationConverter.importDataToEntity(data);
        return preProcessOrderRelationService.importSave(entity);
    }

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated PreProcessOrderRelationAddReq preProcessOrderRelationAddReq) {
        PreProcessOrderRelationEntity preProcessOrderRelationEntity = preProcessOrderRelationConverter.preProcessOrderRelationDOAddToEntity
        (preProcessOrderRelationAddReq);
        preProcessOrderRelationService.add(preProcessOrderRelationEntity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    public Response delete(@RequestBody PreProcessOrderRelationDelReq preProcessOrderRelationDelReq) {
        preProcessOrderRelationService.delete(preProcessOrderRelationDelReq);
        return Response.OK_VOID;
    }


    @Override
    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<PreProcessOrderRelationOutput>> pageQuery(@RequestBody @Validated PreProcessOrderRelationPageQueryReq preProcessOrderRelationPageQueryReq) {
        PreProcessOrderRelationQueryEntity preProcessOrderRelationQueryEntity = preProcessOrderRelationConverter.preProcessOrderRelationDOQueryToEntity(preProcessOrderRelationPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(preProcessOrderRelationPageQueryReq.getPageIndex(), preProcessOrderRelationPageQueryReq.getPageSize());
        PageResult<PreProcessOrderRelationEntity> pageResult = preProcessOrderRelationService.pageQuery(preProcessOrderRelationQueryEntity,
        pageQueryEntity);
        PageResult<PreProcessOrderRelationOutput> result = preProcessOrderRelationConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }


    @Override
    @ApiOperation(value = "列表导出")
    @PostMapping(value = "queryList")
    public Response<List<PreProcessOrderRelationOutput>> queryList(PreProcessOrderRelationPageQueryReq preProcessOrderRelationPageQueryReq) {
        PreProcessOrderRelationQueryEntity preProcessOrderRelationQueryEntity = preProcessOrderRelationConverter.preProcessOrderRelationDOQueryToEntity(preProcessOrderRelationPageQueryReq);
        List<PreProcessOrderRelationEntity> pageResult = preProcessOrderRelationService.listQuery(preProcessOrderRelationQueryEntity);
        List<PreProcessOrderRelationOutput> result = preProcessOrderRelationConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

}