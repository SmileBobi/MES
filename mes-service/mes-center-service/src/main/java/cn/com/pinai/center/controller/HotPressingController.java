package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.HotPressingFeign;
import cn.com.pinai.center.bean.api.req.HotPressingAddReq;
import cn.com.pinai.center.bean.api.req.HotPressingPageQueryReq;
import cn.com.pinai.center.bean.api.resp.HotPressingOutput;
import cn.com.pinai.center.bean.entity.HotPressingEntity;
import cn.com.pinai.center.bean.entity.HotPressingQueryEntity;
import cn.com.pinai.center.converter.HotPressingConverter;
import cn.com.pinai.center.service.HotPressingService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping(value = "/center/hotPressing")
@Api(tags = "热压列表功能")
public class HotPressingController implements HotPressingFeign {

    @Resource
    private HotPressingConverter hotPressingConverter;
    @Resource
    private HotPressingService hotPressingService;

    @ApiOperation(value = "贴膜周转标签验证")
    @PostMapping(value = "checkFilmApplication")
    @LogAnnotation
    public Response checkFilmApplication(@RequestBody @Validated HotPressingAddReq req) {
        return Response.ok(hotPressingService.checkFilmApplication(req));
    }

    @ApiOperation(value = "生产报工")
    @PostMapping(value = "report")
    @LogAnnotation
    public Response report(@RequestBody @Validated HotPressingAddReq req) {
        return Response.ok(hotPressingService.report(req));
    }

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<HotPressingOutput>> pageQuery(@RequestBody HotPressingPageQueryReq hotPressingPageQueryReq) {
        HotPressingQueryEntity hotPressingQueryEntity = hotPressingConverter.hotPressingQueryToEntity(hotPressingPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(hotPressingPageQueryReq.getPageIndex(), hotPressingPageQueryReq.getPageSize());
        PageResult<HotPressingEntity> pageResult = hotPressingService.pageQuery(hotPressingQueryEntity, pageQueryEntity);
        PageResult<HotPressingOutput> hotPressingOutInfoPageResult = hotPressingConverter.pageEntityToPageOut(pageResult);
        return Response.ok(hotPressingOutInfoPageResult);
    }

    @Override
    @ApiOperation(value = "热压列表导出")
    public Response<List<HotPressingOutput>> queryList(HotPressingPageQueryReq hotPressingPageQueryReq) {
        HotPressingQueryEntity hotPressingQueryEntity = hotPressingConverter.hotPressingQueryToEntity(hotPressingPageQueryReq);
        List<HotPressingEntity> pageResult = hotPressingService.listQuery(hotPressingQueryEntity);
        List<HotPressingOutput> result = hotPressingConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

}
