package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.FilmApplicationFeign;
import cn.com.pinai.center.bean.api.req.FilmApplicationAddReq;
import cn.com.pinai.center.bean.api.req.FilmApplicationCheckReq;
import cn.com.pinai.center.bean.api.req.FilmApplicationPageQueryReq;
import cn.com.pinai.center.bean.api.resp.FilmApplicationOutInfo;
import cn.com.pinai.center.bean.entity.FilmApplicationEntity;
import cn.com.pinai.center.bean.entity.FilmApplicationLabelReturnEntity;
import cn.com.pinai.center.bean.entity.FilmApplicationQueryEntity;
import cn.com.pinai.center.converter.FilmApplicationConverter;
import cn.com.pinai.center.service.FilmApplicationService;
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
@RequestMapping(value = "/center/filmApplication")
@Api(tags = "贴膜列表功能")
public class FilmApplicationController implements FilmApplicationFeign {

    @Resource
    private FilmApplicationConverter filmApplicationConverter;
    @Resource
    private FilmApplicationService filmApplicationService;

    @ApiOperation(value = "标签打印")
    @PostMapping(value = "labelPrint")
    @LogAnnotation
    public Response<FilmApplicationLabelReturnEntity> labelPrint(@RequestBody @Validated FilmApplicationAddReq req) {
        return Response.ok(filmApplicationService.labelPrint(req));
    }

    @ApiOperation(value = "Cu周转标签验证")
    @PostMapping(value = "checkCu")
    @LogAnnotation
    public Response<Long> checkCu(@RequestBody @Validated FilmApplicationCheckReq checkReq) {
        return Response.ok(filmApplicationService.checkCu(checkReq));
    }

    @ApiOperation(value = "Pi正反膜周转标签验证")
    @PostMapping(value = "checkPiPositive")
    @LogAnnotation
    public Response<Long> checkPi(@RequestBody @Validated FilmApplicationCheckReq checkReq) {
        return Response.ok(filmApplicationService.checkPi(checkReq));
    }

    @ApiOperation(value = "删除记录")
    @PostMapping(value = "delete")
    @LogAnnotation
    public Response delete(@RequestParam(value = "id") String id) {
        return Response.ok(filmApplicationService.delete(id));
    }

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<FilmApplicationOutInfo>> pageQuery(@RequestBody FilmApplicationPageQueryReq filmApplicationPageQueryReq) {
        FilmApplicationQueryEntity filmApplicationQueryEntity = filmApplicationConverter.filmApplicationQueryToEntity(filmApplicationPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(filmApplicationPageQueryReq.getPageIndex(), filmApplicationPageQueryReq.getPageSize());
        PageResult<FilmApplicationEntity> pageResult = filmApplicationService.pageQuery(filmApplicationQueryEntity, pageQueryEntity);
        PageResult<FilmApplicationOutInfo> filmApplicationOutInfoPageResult = filmApplicationConverter.pageEntityToPageOut(pageResult);
        return Response.ok(filmApplicationOutInfoPageResult);
    }

    @Override
    public Response<List<FilmApplicationOutInfo>> queryList(FilmApplicationPageQueryReq filmApplicationPageQueryReq) {
        FilmApplicationQueryEntity filmApplicationQueryEntity = filmApplicationConverter.filmApplicationQueryToEntity(filmApplicationPageQueryReq);
        List<FilmApplicationEntity> pageResult = filmApplicationService.listQuery(filmApplicationQueryEntity);
        List<FilmApplicationOutInfo> result = filmApplicationConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }
}
