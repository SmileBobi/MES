package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.YieldDetailFeign;
import cn.com.pinai.center.bean.api.req.YieldDetailReq;
import cn.com.pinai.center.bean.api.resp.YieldDetailOutput;
import cn.com.pinai.center.bean.entity.AlarmComparisonEntity;
import cn.com.pinai.center.service.YieldWarnDetailService;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @Author: xiagf
 * @Description:
 * @Date: create in 2023/2/8 16:18
 */
@RestController
@RequestMapping("/yieldWarnDetail")
@Slf4j
@Api(tags = "良率预警明细")
public class YieldWarnDetailController implements YieldDetailFeign {

    @Autowired
    private YieldWarnDetailService yieldWarnDetailService;

    @PostMapping("queryByWarnCode")
    @ResponseBody
    public Response queryByWarnCode(String warnCode){
        return Response.ok(yieldWarnDetailService.queryByWarnCode(warnCode));
    }

    @Override
    public Response<PageResult<YieldDetailOutput>> pageQuery(YieldDetailReq param) {
        return null;
    }

    @Override
    public Response<List<YieldDetailOutput>> queryList(YieldDetailReq param) {
        return Response.ok(yieldWarnDetailService.queryForExport(param));
    }
}
