package cn.com.pinai.fm.api.feign;

import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.FeignNameConstants;
import io.swagger.annotations.ApiOperation;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;

/**
 * 创建导出任务
 */
@FeignClient(value = FeignNameConstants.FM, contextId = "FmExportFeign")
public interface FmExportFeign {

    @LogAnnotation
    @ApiOperation(value = "创建导出任务")
    @PostMapping(value = "fm/createExportFeign")
    Response createExportFeign(@RequestParam("fileAddress") String fileAddress, @RequestParam("total") int total, Date Start, Date End);

    @LogAnnotation
    @ApiOperation(value = "创建复制任务")
    Response createCopyFeign(@RequestParam("fileAddress") String fileAddress, @RequestParam("total") int total, Date Start, String fmTaskId);

    @LogAnnotation
    @ApiOperation(value = "更新任务状态")
    Response updateFmFeign(@RequestParam("fmTaskId") String fmTaskId,String status,int total,int error);
}
