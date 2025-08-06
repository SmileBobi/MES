package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.ShippingLabelFeign;
import cn.com.pinai.center.bean.api.req.ShippingLabelAddReq;
import cn.com.pinai.center.bean.api.req.ShippingLabelQueryReq;
import cn.com.pinai.center.bean.api.resp.ShippingLabelOutInfo;
import cn.com.pinai.center.bean.entity.PdaShippingLabelQueryEntity;
import cn.com.pinai.center.bean.entity.ShippingLabelEntity;
import cn.com.pinai.center.bean.entity.ShippingLabelQueryEntity;
import cn.com.pinai.center.converter.ShippingLabelConverter;
import cn.com.pinai.center.service.ShippingLabelService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.DateHelper;
import io.netty.util.internal.StringUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 出货标签追溯
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@RestController
@RequestMapping(value = "shippingLabel")
@Slf4j
@Api(tags = "pda出货标签追溯管理")
public class ShippingLabelController implements ShippingLabelFeign {

    @Resource
    private ShippingLabelService shippingLabelService;

    @Resource
    private ShippingLabelConverter shippingLabelConverter;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response<Integer> addFeeding(@Validated @RequestBody ShippingLabelAddReq req) {
        ShippingLabelEntity entity = shippingLabelConverter.addReqToShippingLabel(req);
        Integer accomplishQuantity = shippingLabelService.add(entity, req.getAccomplishQuantity(), req.getTotal());
        return Response.ok(accomplishQuantity);
    }


    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    @Override
    public Response<PageResult<ShippingLabelOutInfo>> pageQuery(@Validated @RequestBody ShippingLabelQueryReq req) {
        Integer shippingQuantity = 0;
        if (!StringUtil.isNullOrEmpty(req.getType()) && !StringUtil.isNullOrEmpty(req.getCustomId())) {
            // pda列表展示----默认早上八点到明天早上八点
            req.setCreateTimeInterval(DateHelper.getTodayDateInterval());
            // 查询当天总发货量
            PdaShippingLabelQueryEntity pdaShippingLabelQueryEntity = new PdaShippingLabelQueryEntity();
            pdaShippingLabelQueryEntity.setType(req.getType());
            pdaShippingLabelQueryEntity.setCustomId(req.getCustomId());
            pdaShippingLabelQueryEntity.setStartTime(DateHelper.getTodayTimeInterval().get(0));
            pdaShippingLabelQueryEntity.setEndTime(DateHelper.getTodayTimeInterval().get(1));
            shippingQuantity = shippingLabelService.countByDate(pdaShippingLabelQueryEntity);
        }
        ShippingLabelQueryEntity entity = shippingLabelConverter.shippingLabelQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<ShippingLabelEntity> pageResult = shippingLabelService.pageQuery(entity, pageQueryEntity);
        PageResult<ShippingLabelOutInfo> page = shippingLabelConverter.pageEntityToPageOut(pageResult);
        page.setShippingQuantity(shippingQuantity);
        return Response.ok(page);
    }

    @Override
    public Response<List<ShippingLabelOutInfo>> queryList(ShippingLabelQueryReq req) {
        ShippingLabelQueryEntity entity = shippingLabelConverter.shippingLabelQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        List<ShippingLabelEntity> entityList = shippingLabelService.listQuery(entity, pageQueryEntity);
        List<ShippingLabelOutInfo> result = shippingLabelConverter.entitiesToOutList(entityList);
        return Response.ok(result);
    }
}
