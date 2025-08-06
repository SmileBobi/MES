package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.AddLabelPrintReq;
import cn.com.pinai.center.bean.api.req.LabelPrintQueryReq;
import cn.com.pinai.center.bean.api.req.UpdateLabelPrintReq;
import cn.com.pinai.center.bean.api.resp.LabelPrintOutInfo;
import cn.com.pinai.center.bean.api.resp.ProductionLineOutInfo;
import cn.com.pinai.center.bean.entity.LabelPrintEntity;
import cn.com.pinai.center.bean.entity.LabelPrintQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.center.converter.LabelPrintConverter;
import cn.com.pinai.center.converter.MaterialConverter;
import cn.com.pinai.center.repository.LabelPrintRepository;
import cn.com.pinai.center.repository.TcoFeedingRepository;
import cn.com.pinai.center.service.LabelPrintServiceI;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.MaterialOutInfo;
import cn.hutool.core.date.DateUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.constraints.NotBlank;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * TCO标签打印
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@RestController
@RequestMapping(value = "labelPrint")
@Slf4j
@Api(tags = "TCO标签打印管理")
public class LabelPrintController {

    @Resource
    private LabelPrintServiceI labelPrintService;

    @Resource
    private LabelPrintConverter labelPrintConverter;

    @Resource
    private MaterialConverter materialConverter;

    @Resource
    private LabelPrintRepository labelPrintRepository;

    @Resource
    private TcoFeedingRepository feedingRepository;

    @PostMapping(value = "add")
    @LogAnnotation
    @ApiOperation(value = "添加")
    public Response addLabelPrint(@Validated @RequestBody AddLabelPrintReq req) {
        List<LabelPrintEntity> labelPrintList = new ArrayList<LabelPrintEntity>();
        String startBatchCode = req.getBatchCode();
        for (int i = 0; i < req.getPrintNum(); i++) {
            // 投料时间
            String timeCode = DateUtil.format(req.getFeedingTime(), "yyMMdd");
            Integer newBatchCode = Integer.valueOf(startBatchCode.substring(startBatchCode.length() - 4, startBatchCode.length())) + i;
            String newSerialNumber = DateUtil.format(new Date(), "yyMMdd") + timeCode + String.format("%04d", newBatchCode);
            req.setBatchCode(newSerialNumber);
            LabelPrintEntity entity = labelPrintConverter.addReqToLabelPrint(req);
            entity.setAddTime(new Date());
            labelPrintList.add(entity);
        }
        labelPrintService.add(labelPrintList);
        return Response.OK_VOID;
    }

    @PostMapping(value = "edit")
    @LogAnnotation
    @ApiOperation(value = "修改")
    public Response updateLabelPrint(@Validated @RequestBody UpdateLabelPrintReq req) {
        LabelPrintEntity entity = labelPrintConverter.updateReqToLabelPrint(req);
        labelPrintService.edit(entity);
        return Response.OK_VOID;
    }

    @ApiOperation(value = "详情")
    @PostMapping(value = "detail")
    public Response<LabelPrintOutInfo> detail() {
        LabelPrintEntity entity = labelPrintService.getLatestInfo();
        return Response.ok(labelPrintConverter.entityToOut(entity));
    }

    @ApiOperation(value = "返回投料总数量")
    @PostMapping(value = "feedingAllCount")
    public Response<Integer> feedingAllCount() {
        return Response.ok(feedingRepository.getFeedingCount());
    }

    @PostMapping(value = "delete")
    @LogAnnotation
    @ApiOperation(value = "删除")
    public Response deleteLabelPrint(@RequestParam("batchCode") String batchCode) {
        labelPrintService.delete(batchCode);
        return Response.OK_VOID;
    }

    @GetMapping(value = "allLabelPrint")
    @ApiOperation(value = "所有标签")
    public Response<List<LabelPrintOutInfo>> allLabelPrint() {
        List<LabelPrintEntity> entityList = labelPrintService.allLabelPrint();
        return Response.ok(labelPrintConverter.entitiesToOutList(entityList));
    }

    @PostMapping(value = "pageQuery")
    public Response<PageResult<LabelPrintOutInfo>> pageQuery(@Validated @RequestBody LabelPrintQueryReq req) {
        LabelPrintQueryEntity entity = labelPrintConverter.LabelPrintQueryToEntity(req);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(req.getPageIndex(), req.getPageSize());
        PageResult<LabelPrintEntity> pageResult = labelPrintService.pageQuery(entity, pageQueryEntity);
        PageResult<LabelPrintOutInfo> page = labelPrintConverter.pageEntityToPageOut(pageResult);
        return Response.ok(page);
    }

    @PostMapping(value = "listMaterialByMaterialCode")
    @ApiOperation(value = "返回所有物料")
    public Response<List<MaterialOutInfo>> listMaterialByMaterialCode(@RequestParam(value = "materialCode", required = false) String materialCode) {
        List<MaterialEntity> materialEntities = labelPrintService.listMaterialByMaterialCode(materialCode);
        return Response.ok(materialConverter.entitiesToOutList(materialEntities));
    }

    @ApiOperation(value = "获取下一个厂内批次编号")
    @PostMapping(value = "batchNextBatchCode")
    public Response<List<String>> batchNextSeq(@RequestParam("feedingTime") @NotBlank(message = "投料时间不能为空") String feedingTime, @RequestParam("printNum") @NotBlank(message = "打印数量不能为空") Integer printNum) {
        return Response.ok(labelPrintRepository.getBatchCodeByFeedingTime(StrToDate(feedingTime), printNum));
    }


    @ApiOperation(value = "查询所有产线")
    @GetMapping(value = "queryAllLine")
    public Response<List<ProductionLineOutInfo>> queryAllLine() {
        return Response.ok(labelPrintService.queryAllLine());
    }

    /**
     * 字符串转换成日期
     *
     * @param str
     * @return date
     */
    public static Date StrToDate(String str) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
        Date date = null;
        try {
            date = format.parse(str);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return date;
    }
}
