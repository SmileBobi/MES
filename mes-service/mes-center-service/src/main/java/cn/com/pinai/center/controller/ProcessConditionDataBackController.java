package cn.com.pinai.center.controller;


import cn.com.pinai.center.bean.api.req.*;
import cn.com.pinai.center.bean.api.resp.*;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.converter.ProcessConditionDataBackConverter;
import cn.com.pinai.center.converter.ProductionErrorConverter;
import cn.com.pinai.center.converter.ProductionLineOrderConverter;
import cn.com.pinai.center.enums.ReportLockStateEnum;
import cn.com.pinai.center.repository.ReportLockRepository;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.center.service.ProcessConditionDataBackService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CustomSwitchEnum;
import cn.com.pinai.core.helper.Assert;
import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.mysql.cj.util.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * <p>
 * 前制程报工表 前端控制器
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 20:05:39
 */
@RestController
@RequestMapping("/center/processConditionDataBack")
@Api(tags = "前制程追溯")
public class ProcessConditionDataBackController {

    @Resource
    private ProcessConditionDataBackService processConditionDataBackService;
    @Resource
    private ProcessConditionDataBackConverter processConditionDataBackConverter;

    @ApiOperation(value = "前制程追溯")
    @PostMapping(value = "processConditionDataBack")
    public Response<List<ProcessConditionDataBackOutput>> processConditionDataBack(@RequestParam("turnoverLabel") @NotBlank(message = "周转标签不能为空") String turnoverLabel) {
        //序列号追溯从数据库查询
        List<ProcessConditionDataBackEntity> list = processConditionDataBackService.listDB(turnoverLabel);
        return Response.ok(processConditionDataBackConverter.entitiesToOutList(list));
    }

}
