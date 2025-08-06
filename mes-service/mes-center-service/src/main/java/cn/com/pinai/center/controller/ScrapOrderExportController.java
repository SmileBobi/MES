package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.ScrapOrderExportFeign;
import cn.com.pinai.center.bean.api.req.ScrapOrderPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ScrapOrderExportOutInfo;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/center/scrapOrderExport")
@Api(tags = "不良记录报废单导出管理")
public class ScrapOrderExportController implements ScrapOrderExportFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private ESReportService esReportService;

    @Override
    @ApiOperation(value = "不良记录分页查询")
    @PostMapping(value = "scrapOrderPageQuery")
    public Response<PageResult<ScrapOrderExportOutInfo>> pageQuery(ScrapOrderPageQueryReq scrapOrderPageQueryReq) {
        return null;
    }

    @Override
    @ApiOperation(value = "不良记录报废单导出")
    public Response<List<ScrapOrderExportOutInfo>> queryList(ScrapOrderPageQueryReq queryReq) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.scrapOrderQueryToEntity(queryReq);
        materialProduceReportQueryEntity.setResult(0);
        List<MaterialProduceReportEntity> pageResult = new ArrayList<>();
        // 导出数量为50w,超出50w不让导
        int pageSize = 10000;
        int searchCount = 0;
        for (int pageIndex = 0; pageIndex < 50; pageIndex++) {
            searchCount = pageSize * pageIndex + pageSize;
            List<MaterialProduceReportEntity> materialProduceReportEntities = esReportService.queryExportList(materialProduceReportQueryEntity, pageIndex, pageSize);
            pageResult.addAll(materialProduceReportEntities);
            if (pageResult.size() < searchCount) {
                break;
            }
        }
        List<ScrapOrderExportOutInfo> result = materialProduceReportService.entitiesToScrapOrderExportOutInfos(pageResult);
        return Response.ok(result);
    }
}
