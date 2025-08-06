package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.FactoryCustomLabelCompareAddReq;
import cn.com.pinai.center.bean.api.req.FactoryCustomLabelCompareQueryReq;
import cn.com.pinai.center.bean.api.req.FactoryCustomLabelCompareUpdateReq;
import cn.com.pinai.center.bean.api.resp.FactoryCustomLabelCompareOutInfo;
import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareEntity;
import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareQueryEntity;
import cn.com.pinai.center.bean.entity.UserEntity;
import cn.com.pinai.center.converter.FactoryCustomLabelCompareConverter;
import cn.com.pinai.center.repository.FactoryCustomLabelCompareRepository;
import cn.com.pinai.center.service.FactoryCustomLabelCompareService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.feign.UserFeign;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * TCO投料
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@RestController
@RequestMapping(value = "factoryCustomLabelCompare")
@Slf4j
@Api(tags = "TCO厂内客户标签对照")
public class FactoryCustomLabelCompareController{

    @Resource
    private FactoryCustomLabelCompareConverter compareConverter;

    @Resource
    private FactoryCustomLabelCompareService compareService;

    @Resource
    private FactoryCustomLabelCompareRepository repository;

    @Resource
    private UserFeign userFeign;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response addFeeding(@Validated @RequestBody FactoryCustomLabelCompareAddReq req) {
        // 查询是否有重复数据
        FactoryCustomLabelCompareEntity entity = repository.getEntityByConditons(req.getBatchCode(),req.getCustomCode());
        if (entity==null){
            entity = compareConverter.addReqToFactoryCustomLabelCompare(req);
            compareService.add(entity);
            return Response.OK_VOID;
        }
        else {
            return Response.fail("FactoryCustomLabelCompare","厂内对应客户批次编码已存在！");
        }
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    @ApiOperation(value = "修改")
    public Response updateFeeding(@Validated @RequestBody FactoryCustomLabelCompareUpdateReq req) {
        FactoryCustomLabelCompareEntity entity = compareConverter.updateReqToFactoryCustomLabelCompare(req);
        compareService.edit(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response deleteFeeding(@RequestParam("materialCode") String materialCode) {
        compareService.delete(materialCode);
        return Response.OK_VOID;
    }

    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<FactoryCustomLabelCompareOutInfo>> pageQuery(@Validated @RequestBody FactoryCustomLabelCompareQueryReq req) {
        FactoryCustomLabelCompareQueryEntity entity = compareConverter.factoryCustomLabelCompareToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<FactoryCustomLabelCompareEntity> pageResult = compareService.pageQuery(entity, pageQueryEntity);
        PageResult<FactoryCustomLabelCompareOutInfo> page = compareConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @PostMapping(value = "getEntityByBatchCode")
    @LogAnnotation
    @ApiOperation(value = "根据材料号查询信息")
    public Response getEntityByBatchCode(@Validated @RequestBody FactoryCustomLabelCompareAddReq req) {
        FactoryCustomLabelCompareEntity entity = null;
        if (req.getBatchCode()!=null&&req.getCustomCode()!=null){
            entity =  repository.getEntityByConditons(req.getBatchCode(),req.getCustomCode());
        }
        if (entity!=null){
            return Response.OK_VOID;
        }
        else {
            return Response.fail("FactoryCustomLabelCompare","已存在");
        }
    }

    @PostMapping(value = "materialRetrospect")
    @ApiOperation(value = "tco原材料追溯分页查询")
    public Response<List<FactoryCustomLabelCompareOutInfo>> materialRetrospect(@RequestParam(value = "batchCode",required = false) String batchCode) {
        List<FactoryCustomLabelCompareEntity> list = repository.listTcoRetrospectResults(batchCode);
        for (FactoryCustomLabelCompareEntity entity:list) {
            if (entity.getLabelPrintInfo().getCreateUser().length()>0){
                UserEntity userEntity=repository.getUserInfoByUserId(entity.getLabelPrintInfo().getCreateUser());
                entity.getLabelPrintInfo().setCreateUser(userEntity.getNickname());
            }
            if (entity.getLabelPrintInfo().getFeedingList().size()>0&&entity.getLabelPrintInfo().getFeedingList().get(0).getCreateUser().length()>0){
                UserEntity userEntity=repository.getUserInfoByUserId(entity.getLabelPrintInfo().getFeedingList().get(0).getCreateUser());
                entity.getLabelPrintInfo().getFeedingList().get(0).setCreateUser(userEntity.getNickname());
            }
        }
        return Response.ok(compareConverter.entitiesToOutList(list));
    }

}
