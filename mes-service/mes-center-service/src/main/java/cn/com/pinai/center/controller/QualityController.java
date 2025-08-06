package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.service.ITPullTestDataService;
import cn.com.pinai.center.service.ITSizeTestDataService;
import cn.com.pinai.center.service.ITTorsionTestDataService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/center/quality")
@Api(tags = "质量控制")
public class QualityController {
    @Resource
    private ITSizeTestDataService iTSizeTestDataService;
    @Resource
    private ITPullTestDataService iTPullTestDataService;
    @Resource
    private ITTorsionTestDataService iTTorsionTestDataService;
    /**
     * 尺寸管控数据导出
     */
    @PostMapping("/size")
    @LogAnnotation
    public Response<String> size(@RequestBody @Validated QualitySizeReq qualitySize) {
        String fmTaskId = iTSizeTestDataService.exportSizeInfo(qualitySize);
        return Response.ok(fmTaskId);
    }
    /**
     * 拉力管控数据导出
     */
    @PostMapping("/pull")
    @LogAnnotation
    public Response<String> pull(@RequestBody @Validated QualitySizeReq qualitySize) {
        String fmTaskId = iTPullTestDataService.exportPullInfo(qualitySize);
        return Response.ok(fmTaskId);
    }

    /**
     * 扭力控管数据导出
     */
    @PostMapping("/tension")
    @LogAnnotation
    public Response<String> tension(@RequestBody @Validated QualitySizeReq qualitySize) {
        String fmTaskId =iTTorsionTestDataService.exportTorsionInfo(qualitySize);
        return Response.ok(fmTaskId);
    }
}
