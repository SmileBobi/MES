package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.GaugeSheetQueryReq;
import cn.com.pinai.center.bean.api.resp.GaugeSheetOutInfo;
import cn.com.pinai.center.bean.entity.GaugeSheetEntity;
import cn.com.pinai.center.bean.entity.GaugeSheetQueryEntity;
import cn.com.pinai.center.converter.GaugeSheetConverter;
import cn.com.pinai.center.service.GaugeSheetService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * 治具图纸
 *
 * @author junhe
 */
@RestController
@RequestMapping(value = "/center/gaugeSheet")
@Slf4j
@Api(tags = "治具图纸")
public class GaugeSheetController {

    @Resource
    private GaugeSheetService gaugeSheetService;
    @Resource
    private GaugeSheetConverter gaugeSheetConverter;


    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<GaugeSheetOutInfo>> pageQuery(@Validated @RequestBody GaugeSheetQueryReq req) {
        GaugeSheetQueryEntity entity = gaugeSheetConverter.queryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<GaugeSheetEntity> pageResult = gaugeSheetService.pageQuery(entity, pageQueryEntity);
        PageResult<GaugeSheetOutInfo> page = gaugeSheetConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @ApiOperation(value = "查询所有图纸记录")
    @PostMapping(value = "queryAll")
    public Response<List<GaugeSheetOutInfo>> queryAll() {
        List<GaugeSheetEntity> pageResult = gaugeSheetService.queryAll();
        List<GaugeSheetOutInfo> result = gaugeSheetConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }

    @ApiOperation(value = "删除")
    @PostMapping(value = "delete")
    public Response<Boolean> edit(@RequestParam("sheetCode") String sheetCode) {
        return Response.ok(gaugeSheetService.delete(sheetCode));
    }

}
