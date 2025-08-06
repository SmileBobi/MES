package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.SolderPadMaterialPointPageQueryReq;
import cn.com.pinai.center.bean.api.resp.SolderPadMaterialPointOutInfo;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointEntity;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointQueryEntity;
import cn.com.pinai.center.converter.SolderPadMaterialPointConverter;
import cn.com.pinai.center.service.SolderPadMaterialPointService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * 焊盘校验序列号点位报工表
 *
 * @author ljzhong
 * @date 2023/10/07
 */
@RestController
@RequestMapping(value = "solderPadMaterialPoint")
@Slf4j
@Api(tags = "焊盘校验序列号点位报工管理")
public class SolderPadMaterialPointController {

    @Resource
    private SolderPadMaterialPointService solderPadMaterialPointService;

    @Resource
    private SolderPadMaterialPointConverter solderPadMaterialPointConverter;

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<SolderPadMaterialPointOutInfo>> pageQuery(@Validated @RequestBody SolderPadMaterialPointPageQueryReq req) {
        SolderPadMaterialPointQueryEntity entity = solderPadMaterialPointConverter.solderPadMaterialPointQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<SolderPadMaterialPointEntity> pageResult = solderPadMaterialPointService.pageQuery(entity, pageQueryEntity);
        PageResult<SolderPadMaterialPointOutInfo> page = solderPadMaterialPointConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @PostMapping(value = "listPointByMaterialProductionCode")
    @ApiOperation(value = "根据序列号查询点位信息")
    public Response<List<SolderPadMaterialPointOutInfo>> listPointByMaterialProductionCode(@RequestParam(value = "materialProductionCode") @NotBlank(message = "序列号不能为空") String materialProductionCode, @RequestParam(value = "operationType") @NotBlank(message = "操作类型不能为空") String operationType) {
        return Response.ok(solderPadMaterialPointConverter.entitiesToOutList(solderPadMaterialPointService.listPointByMaterialProductionCode(materialProductionCode, operationType)));
    }
}
