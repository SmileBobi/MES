package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.PiRecordsFeign;
import cn.com.pinai.center.bean.api.req.PiRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.req.StatusBatchReq;
import cn.com.pinai.center.bean.api.req.TCuRecordsReq;
import cn.com.pinai.center.bean.api.resp.PiRecordsOutInfo;
import cn.com.pinai.center.bean.dataobject.TPiRecords;
import cn.com.pinai.center.bean.entity.PiRecordsEntity;
import cn.com.pinai.center.bean.entity.PiRecordsQueryEntity;
import cn.com.pinai.center.bean.entity.StatusBatchHandleEntity;
import cn.com.pinai.center.converter.PiRecordsConverter;
import cn.com.pinai.center.service.ITPiRecordsService;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.time.LocalTime;
import java.util.List;

/**
 * 冲Cu 控制器
 */
@RestController
@RequestMapping("/center/pi")
@Api(tags = "冲Pi")
public class PiController implements PiRecordsFeign {
    @Resource
    private ITPiRecordsService piRecordsService;
    @Resource
    private PiRecordsConverter piRecordsConverter;

    /**
     * pda标签打印
     */
    @PostMapping("/labelPrint")
    @ApiOperation(value = "新增冲Pi标签打印记录")
    public Response<Boolean> add(@RequestBody TPiRecords records) {
        records.setShift(determineShift());
        records.setUsedNumber(0.0);
        if("反膜".equals(records.getPiType())){
            records.setPiType("B");
        }else{
            records.setPiType("A");
        }
        return Response.ok(piRecordsService.save(records));
    }

    /**
     * 根据订单Id，批次信息查询最新的流水号信息
     */
    @PostMapping("/getTurnoverLabel")
    @ApiOperation(value = "获取最新周转标签信息")
    public Response<String> getTurnoverLabel(@RequestBody TCuRecordsReq cuRecords){
          TPiRecords records = piRecordsService.getOne(new LambdaQueryWrapper<TPiRecords>().eq(TPiRecords::getOrderId, cuRecords.getOrderId()).eq(TPiRecords::getRawMaterialBatch, cuRecords.getRawMaterialBatch()).orderByDesc(TPiRecords::getId).last("limit 1"));
          //设置周转标签值
          if(records != null){
              return Response.ok(records.getTurnoverLabel());
          }
          return Response.ok("");
     }

    /**
     * 根据订单Id，批次信息查询最新的流水号信息
     */
    @PostMapping("/getTurnoverLabelLimit")
    @ApiOperation(value = "获取最新周转标签信息")
    public Response<List<TPiRecords>> getTurnoverLabelLimit(@RequestBody TCuRecordsReq cuRecords){
        List<TPiRecords> records = piRecordsService.list(new LambdaQueryWrapper<TPiRecords>()
                .eq(TPiRecords::getOrderId, cuRecords.getOrderId())
                .eq(TPiRecords::getRawMaterialBatch, cuRecords.getRawMaterialBatch())
                .orderByDesc(TPiRecords::getId).last("limit "+cuRecords.getNum()));

        return Response.ok(records);
    }
    @PostMapping("/getPiInfoByOrderId")
    @ApiOperation(value = "获取订单冲Pi最新记录")
    public Response<TPiRecords> geTPiInfoByOrderId(@RequestBody TCuRecordsReq cuRecords){
        TPiRecords records = piRecordsService.getOne(new LambdaQueryWrapper<TPiRecords>().eq(TPiRecords::getOrderId, cuRecords.getOrderId()).orderByDesc(TPiRecords::getCreateTime).last("limit 1"));
        if(records!=null){
            if("B".equals(records.getPiType())){
                records.setPiType("反膜");
            }else{
                records.setPiType("正膜");
            }
        }
        return Response.ok(records);
    }
    @PostMapping("/getTurnoverLabelCount")
    @ApiOperation(value = "获取标签打印数量")
    public Response<Integer> getTurnoverLabelCount(@RequestBody TCuRecordsReq cuRecords){
        List<TPiRecords> records = piRecordsService.list(new LambdaQueryWrapper<TPiRecords>().eq(TPiRecords::getOrderId, cuRecords.getOrderId()));
        if(CollectionUtils.isEmpty(records)){
            return Response.ok(0);
        }
        return  Response.ok((int)Math.round((records.stream().mapToDouble(TPiRecords::getTurnoverQuantity).sum())));
    }

    /**
     * 根据当前时间判断是白班还是夜班。
     * 规则：8:00-20:00为白班，20:00-第二天8:00为夜班。
     *
     * @return 当前时间段属于“白班”还是“夜班”
     */
    public static String determineShift() {
        LocalTime currentTime = LocalTime.now();
        if (currentTime.isAfter(LocalTime.of(8, 0)) && currentTime.isBefore(LocalTime.of(20, 0))) {
            return "白";
        } else {
            return "夜";
        }
    }


    @LogAnnotation
    @PostMapping(value = "updateCrossOrder")
    @ApiOperation(value = "更新跨订单使用状态")
    public Response updateCrossOrder(@RequestBody @Validated StatusBatchReq req) {
        StatusBatchHandleEntity handleEntity = piRecordsService.batchHandleStatus(req);
        return Response.ok(handleEntity);
    }

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<PiRecordsOutInfo>> pageQuery(@RequestBody PiRecordsPageQueryReq piRecordsPageQueryReq) {
        PiRecordsQueryEntity piRecordsQueryEntity = piRecordsConverter.piRecordsQueryToEntity(piRecordsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(piRecordsPageQueryReq.getPageIndex(), piRecordsPageQueryReq.getPageSize());
        PageResult<PiRecordsEntity> pageResult = piRecordsService.pageQuery(piRecordsQueryEntity, pageQueryEntity);
        PageResult<PiRecordsOutInfo> cuRecordsPageResult = piRecordsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(cuRecordsPageResult);
    }

    @Override
    public Response<List<PiRecordsOutInfo>> queryList(PiRecordsPageQueryReq piRecordsPageQueryReq) {
        PiRecordsQueryEntity piRecordsQueryEntity = piRecordsConverter.piRecordsQueryToEntity(piRecordsPageQueryReq);
        List<PiRecordsEntity> pageResult = piRecordsService.listQuery(piRecordsQueryEntity);
        List<PiRecordsOutInfo> result = piRecordsConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }
}
