package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.FeedingConfirmFeign;
import cn.com.pinai.center.bean.api.req.TcoFeedingConfirmQueryReq;
import cn.com.pinai.center.bean.api.resp.TcoFeedingConfirmOutInfo;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingConfirmQueryEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.converter.TcoFeedingConfirmConverter;
import cn.com.pinai.center.service.TcoFeedingConfirmService;
import cn.com.pinai.center.service.TcoFeedingService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.hutool.core.util.ObjectUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * TCO投料确认
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@RestController
@RequestMapping(value = "feedingConfirm")
@Slf4j
@Api(tags = "TCO投料确认管理")
public class TcoFeedingConfirmController implements FeedingConfirmFeign {

    @Resource
    private TcoFeedingService tcoFeedingService;
    @Resource
    private TcoFeedingConfirmService feedingConfirmService;
    @Resource
    private TcoFeedingConfirmConverter feedingConverter;

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<TcoFeedingConfirmOutInfo>> pageQuery(@Validated @RequestBody TcoFeedingConfirmQueryReq req) {
        TcoFeedingConfirmQueryEntity entity = feedingConverter.feedingQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<TcoFeedingConfirmEntity> pageResult = feedingConfirmService.pageQuery(entity, pageQueryEntity);
        PageResult<TcoFeedingConfirmOutInfo> page = feedingConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @Override
    public Response<List<TcoFeedingConfirmOutInfo>> queryList(TcoFeedingConfirmQueryReq req) {
        TcoFeedingConfirmQueryEntity entity = feedingConverter.feedingQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        List<TcoFeedingConfirmEntity> pageResult = feedingConfirmService.pageQuery(entity, pageQueryEntity).getData();
        List<TcoFeedingConfirmOutInfo> page = feedingConverter.entitiesToOutList(pageResult);
        return Response.ok(page);
    }

    @ApiOperation(value = "确认")
    @PostMapping(value = "confirm")
    public Response audit(@RequestParam(value = "id") String id) {
        feedingConfirmService.confirm(id);
        // 更新主投料的状态及更新人、时间
        TcoFeedingConfirmEntity confirmEntity = feedingConfirmService.getOneById(Integer.valueOf(id));
        tcoFeedingService.confirm(String.valueOf(confirmEntity.getFeedingId()));
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response deleteFeeding(@RequestParam("id") String id, @RequestParam("count") Integer count) {
        TcoFeedingConfirmEntity confirmEntity = feedingConfirmService.getOneById(Integer.valueOf(id));
        feedingConfirmService.delete(id);
        // 查询同feedingId的最新一条数据
        TcoFeedingConfirmEntity lastEntity = feedingConfirmService.getLastByFeedingId(confirmEntity.getFeedingId());
        if (ObjectUtil.isNotNull(lastEntity)){
            // 更新主投料的领料数
            TcoFeedingEntity feedingEntity = tcoFeedingService.getOneById(confirmEntity.getFeedingId());
            tcoFeedingService.deleteCount(feedingEntity, count, lastEntity);
        }
        else {
            // 删除投料信息
            tcoFeedingService.delete(String.valueOf(confirmEntity.getFeedingId()));
        }
        return Response.OK_VOID;
    }
}
