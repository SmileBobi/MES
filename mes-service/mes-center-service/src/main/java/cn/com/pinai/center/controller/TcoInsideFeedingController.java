package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.TcoInsideFeedingFeign;
import cn.com.pinai.center.bean.api.req.TcoInsideFeedingAddReq;
import cn.com.pinai.center.bean.api.req.TcoInsideFeedingQueryReq;
import cn.com.pinai.center.bean.api.req.TcoInsideFeedingUpdateReq;
import cn.com.pinai.center.bean.api.resp.TcoInsideFeedingOutInfo;
import cn.com.pinai.center.bean.entity.TcoInsideFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoInsideFeedingQueryEntity;
import cn.com.pinai.center.converter.TcoInsideFeedingConverter;
import cn.com.pinai.center.service.TcoInsideFeedingService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ConfirmStatusEnum;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/**
 * TCO投料
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@RestController
@RequestMapping(value = "tcoFedding")
@Slf4j
@Api(tags = "TCO内部投料管理")
public class TcoInsideFeedingController implements TcoInsideFeedingFeign {

    @Resource
    private TcoInsideFeedingService tcoInsideFeedingService;

    @Resource
    private TcoInsideFeedingConverter tcoInsideFeedingConverter;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response addFeeding(@Validated @RequestBody TcoInsideFeedingAddReq req) throws ParseException {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
        Date myDate = dateFormat.parse(req.getFeedingTime().replace("Z", "+0000"));
        TcoInsideFeedingEntity entity = tcoInsideFeedingConverter.addReqToFeeding(req);
        entity.setCreateTime(myDate);
        // 判断班次（白班：08：00-20：00，夜班是其他时间段）
//        if (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) {
//            entity.setClasses("白班");
//        } else {
//            entity.setClasses("夜班");
//        }
        entity.setConfirmStatus(ConfirmStatusEnum.FAIL.getStatus());
        tcoInsideFeedingService.add(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    @ApiOperation(value = "修改")
    public Response updateFeeding(@Validated @RequestBody TcoInsideFeedingUpdateReq req) {
        TcoInsideFeedingEntity entity = tcoInsideFeedingConverter.updateReqToFeeding(req);
        tcoInsideFeedingService.edit(entity);
        return Response.OK_VOID;
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response deleteFeeding(@RequestParam("id") String id) {
        tcoInsideFeedingService.delete(id);
        return Response.OK_VOID;
    }

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<TcoInsideFeedingOutInfo>> pageQuery(@Validated @RequestBody TcoInsideFeedingQueryReq req) {
        TcoInsideFeedingQueryEntity entity = tcoInsideFeedingConverter.feedingQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<TcoInsideFeedingEntity> pageResult = tcoInsideFeedingService.pageQuery(entity, pageQueryEntity);
        PageResult<TcoInsideFeedingOutInfo> page = tcoInsideFeedingConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @Override
    public Response<List<TcoInsideFeedingOutInfo>> queryList(TcoInsideFeedingQueryReq req) {
        TcoInsideFeedingQueryEntity entity = tcoInsideFeedingConverter.feedingQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        List<TcoInsideFeedingEntity> pageResult = tcoInsideFeedingService.pageQuery(entity, pageQueryEntity).getData();
        List<TcoInsideFeedingOutInfo> page = tcoInsideFeedingConverter.entitiesToOutList(pageResult);
        return Response.ok(page);
    }

    @ApiOperation(value = "确认")
    @PostMapping(value = "confirm")
    public Response audit(@RequestParam(value = "id") String id) {
        tcoInsideFeedingService.confirm(id);
        return Response.OK_VOID;
    }

    /**
     * 获取班次
     *
     * @return
     */
    @GetMapping(value = "getClasses")
    public Response<String> getClasses() {
        // 判断班次（白班：08：00-20：00，夜班是其他时间段）
        if (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) {
            return Response.ok("白班");
        } else {
            return Response.ok("夜班");
        }
    }
}
