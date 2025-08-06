package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.CCDReportFeign;
import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.CCDReportOutInfo;
import cn.com.pinai.center.bean.api.resp.ReportCensusOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.*;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @author junhe
 * @date 2024/04/18 16:23
 */
@RestController
@RequestMapping("/center/GaugeLift")
@Slf4j
@Api(tags = "治具回流升降机")
public class GaugeLiftController {

    @Resource
    private GaugeLiftService gaugeLiftService;
    @Resource
    private ReportMsgCacheService reportMsgCacheService;

    @ApiOperation(value = "治具回流升降机解绑")
    @PostMapping("gaugeLiftUnbind")
    @LogAnnotation
    public Response<List<GaugeLiftUnbindReturnDataEntity>> gaugeLiftUnbind(@RequestParam(value = "gaugeCode") String gaugeCode) {

        GaugeCacheEntity gaugeCache = reportMsgCacheService.getGaugeCache(gaugeCode);
        if(gaugeCache==null){
            return Response.ok(null);
        }

        List<GaugeLiftUnbindReturnDataEntity> list = new ArrayList<>();
        list = gaugeLiftService.gaugeLiftUnbind(gaugeCode);
        return Response.ok(list);
    }

}
