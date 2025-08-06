package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.ScrapOrderFeign;
import cn.com.pinai.center.bean.api.req.ScrapOrderPageQueryReq;
import cn.com.pinai.center.bean.api.resp.ScrapOrderOutInfo;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.service.ESReportService;
import cn.com.pinai.center.service.MaterialProduceReportService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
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
@RequestMapping("/center/scrapOrder")
@Api(tags = "不良记录报废单管理")
public class ScrapOrderController implements ScrapOrderFeign {

    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private MaterialProduceReportService materialProduceReportService;
    @Resource
    private ESReportService esReportService;

    @Override
    @ApiOperation(value = "不良记录分页查询")
    @PostMapping(value = "scrapOrderPageQuery")
    public Response<PageResult<ScrapOrderOutInfo>> pageQuery(ScrapOrderPageQueryReq scrapOrderPageQueryReq) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.scrapOrderQueryToEntity(scrapOrderPageQueryReq);
        materialProduceReportQueryEntity.setResult(0);
        materialProduceReportQueryEntity.setNewRecord(1);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(scrapOrderPageQueryReq.getPageIndex(), scrapOrderPageQueryReq.getPageSize());
        PageResult<MaterialProduceReportEntity> pageResult = esReportService.pageQuery(materialProduceReportQueryEntity, pageQueryEntity);
        PageResult<ScrapOrderOutInfo> result = materialProduceReportService.pageEntityToScrapOrderOut(pageResult);
        return Response.ok(result);
    }

    @Override
    @ApiOperation(value = "不良记录列表导出")
    public Response<List<ScrapOrderOutInfo>> queryList(ScrapOrderPageQueryReq queryReq) {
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
        List<ScrapOrderOutInfo> result = materialProduceReportService.entitiesToScrapOrderOutInfos(pageResult);
        return Response.ok(result);
    }
}
