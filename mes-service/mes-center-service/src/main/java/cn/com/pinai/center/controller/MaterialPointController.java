package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.MaterialPointPageQueryReq;
import cn.com.pinai.center.bean.api.resp.MaterialPointOutInfo;
import cn.com.pinai.center.bean.entity.MaterialPointEntity;
import cn.com.pinai.center.bean.entity.MaterialPointQueryEntity;
import cn.com.pinai.center.converter.MaterialPointConverter;
import cn.com.pinai.center.service.MaterialPointService;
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
 * 序列号点位报工表
 *
 * @author ljzhong
 * @date 2023/10/07
 */
@RestController
@RequestMapping(value = "materialPoint")
@Slf4j
@Api(tags = "序列号点位报工管理")
public class MaterialPointController {

    @Resource
    private MaterialPointService materialPointService;

    @Resource
    private MaterialPointConverter materialPointConverter;

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<MaterialPointOutInfo>> pageQuery(@Validated @RequestBody MaterialPointPageQueryReq req) {
        MaterialPointQueryEntity entity = materialPointConverter.materialPointQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<MaterialPointEntity> pageResult = materialPointService.pageQuery(entity, pageQueryEntity);
        PageResult<MaterialPointOutInfo> page = materialPointConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @PostMapping(value = "listPointByMaterialProductionCode")
    @ApiOperation(value = "根据序列号查询点位信息")
    public Response<List<MaterialPointOutInfo>> listPointByMaterialProductionCode(@RequestParam(value = "materialProductionCode") @NotBlank(message = "序列号不能为空") String materialProductionCode, @RequestParam(value = "operationType") @NotBlank(message = "操作类型不能为空") String operationType) {
        return Response.ok(materialPointConverter.entitiesToOutList(materialPointService.listPointByMaterialProductionCode(materialProductionCode, operationType)));
    }
}
