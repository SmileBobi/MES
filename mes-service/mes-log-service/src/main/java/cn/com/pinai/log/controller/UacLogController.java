package cn.com.pinai.log.controller;


import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.log.bean.api.req.UacLogPageQueryReq;
import cn.com.pinai.log.bean.api.resp.UacLogOutput;
import cn.com.pinai.log.bean.entity.UacLogEntity;
import cn.com.pinai.log.bean.entity.UacLogQueryEntity;
import cn.com.pinai.log.converter.UacLogConverter;
import cn.com.pinai.log.service.UacLogService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
* <p>
* 日志表 前端控制器
* </p>
*
* @author linpl
* @since 2022-01-19 21:02:32
*/
@RestController
@RequestMapping("/center/log")
@Api(tags = "日志")
public class UacLogController {

    @Resource
    private UacLogService uacLogService;
    @Resource
    private UacLogConverter uacLogConverter;

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<UacLogOutput>> pageQuery(@RequestBody @Validated UacLogPageQueryReq
uacLogPageQueryReq) {
        UacLogQueryEntity uacLogQueryEntity = uacLogConverter.uacLogDOQueryToEntity(uacLogPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(uacLogPageQueryReq.getPageIndex(), uacLogPageQueryReq.getPageSize());
        PageResult<UacLogEntity> pageResult = uacLogService.pageQuery(uacLogQueryEntity,
pageQueryEntity);
        PageResult<UacLogOutput> result = uacLogConverter.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

}