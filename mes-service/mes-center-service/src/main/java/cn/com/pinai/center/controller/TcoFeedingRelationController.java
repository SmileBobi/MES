package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.TcoFeedingRelationAddReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingRelationQueryReq;
import cn.com.pinai.center.bean.api.req.TcoFeedingRelationUpdateReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingRelationOutInfo;
import cn.com.pinai.center.bean.entity.TcoFeedingRelationEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingRelationQueryEntity;
import cn.com.pinai.center.converter.TcoFeedingRelationConverter;
import cn.com.pinai.center.service.TcoFeedingRelationService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

/**
 * TCO料号型号关联
 *
 * @author ljzhong
 * @date 2022/09/29
 */
@RestController
@RequestMapping(value = "feedingRelation")
@Slf4j
@Api(tags = "TCO料号型号关联管理")
public class TcoFeedingRelationController {

    @Resource
    private TcoFeedingRelationService tcoFeedingRelationService;

    @Resource
    private TcoFeedingRelationConverter feedingConverter;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response addFeeding(@Validated @RequestBody TcoFeedingRelationAddReq req) {
        TcoFeedingRelationEntity entity = feedingConverter.addReqToFeedingRelation(req);
        tcoFeedingRelationService.add(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    @ApiOperation(value = "修改")
    public Response updateFeeding(@Validated @RequestBody TcoFeedingRelationUpdateReq req) {
        TcoFeedingRelationEntity entity = feedingConverter.updateReqToFeedingRelation(req);
        tcoFeedingRelationService.edit(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response deleteFeeding(@RequestParam("materialCode") String materialCode) {
        tcoFeedingRelationService.delete(materialCode);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<TcoFeedingRelationOutInfo>> pageQuery(@Validated @RequestBody TcoFeedingRelationQueryReq req) {
        TcoFeedingRelationQueryEntity entity = feedingConverter.feedingRelationQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<TcoFeedingRelationEntity> pageResult = tcoFeedingRelationService.pageQuery(entity, pageQueryEntity);
        PageResult<TcoFeedingRelationOutInfo> page = feedingConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @ApiOperation(value = "根据物料编码获取详情信息")
    @GetMapping(value = "relationDetail")
    public Response<TcoFeedingRelationOutInfo> relationDetail(@RequestParam("materialCode") String materialCode) {
        TcoFeedingRelationEntity entity = tcoFeedingRelationService.getEntityByMaterialCode(materialCode);
        return Response.ok(feedingConverter.entityToOut(entity));
    }
}
