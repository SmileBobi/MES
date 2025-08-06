package cn.com.pinai.center.controller;

import cn.com.pinai.center.api.feign.CuRecordsFeign;
import cn.com.pinai.center.bean.api.req.CuRecordsPageQueryReq;
import cn.com.pinai.center.bean.api.req.StatusBatchReq;
import cn.com.pinai.center.bean.api.req.TCuRecordsReq;
import cn.com.pinai.center.bean.api.resp.CuRecordsOutInfo;
import cn.com.pinai.center.bean.dataobject.TCuRecords;
import cn.com.pinai.center.bean.entity.CuRecordsEntity;
import cn.com.pinai.center.bean.entity.CuRecordsQueryEntity;
import cn.com.pinai.center.bean.entity.StatusBatchHandleEntity;
import cn.com.pinai.center.converter.CuRecordsConverter;
import cn.com.pinai.center.service.ITCuRecordsService;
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
@RequestMapping("/center/cu")
@Api(tags = "冲Cu")
public class CuController implements CuRecordsFeign {
    @Resource
    private ITCuRecordsService cuRecordsService;
    @Resource
    private CuRecordsConverter cuRecordsConverter;

    /**
     * pda标签打印
     */
    @PostMapping("/labelPrint")
    @ApiOperation(value = "新增冲Cu标签打印记录")
    public Response<Boolean> add(@RequestBody TCuRecords cuRecords) {
        cuRecords.setShift(determineShift());
        cuRecords.setUsedNumber(0.0);
        return Response.ok(cuRecordsService.save(cuRecords));
    }

    /**
     * 根据订单Id，批次信息查询最新的流水号信息
     */
    @PostMapping("/getTurnoverLabel")
    @ApiOperation(value = "获取最新周转标签信息")
    public Response<String> getTurnoverLabel(@RequestBody TCuRecordsReq cuRecords){
          TCuRecords records = cuRecordsService.getOne(new LambdaQueryWrapper<TCuRecords>().eq(TCuRecords::getOrderId, cuRecords.getOrderId()).eq(TCuRecords::getRawMaterialBatch, cuRecords.getRawMaterialBatch()).orderByDesc(TCuRecords::getId).last("limit 1"));
          //设置周转标签值
          if(records != null){
              return Response.ok(records.getTurnoverLabel());
          }
          return Response.ok("");
     }

    /**
     * 获取最新N条记录 用于pda补打
     * @param cuRecords
     * @return
     */
    @PostMapping("/getTurnoverLabelLimit")
    @ApiOperation(value = "获取最新周转标签信息")
    public Response<List<TCuRecords>> getTurnoverLabelLimit(@RequestBody TCuRecordsReq cuRecords){
        List<TCuRecords> records = cuRecordsService.list(new LambdaQueryWrapper<TCuRecords>()
                .eq(TCuRecords::getOrderId, cuRecords.getOrderId())
                .eq(TCuRecords::getRawMaterialBatch, cuRecords.getRawMaterialBatch())
                .orderByDesc(TCuRecords::getId).last("limit "+cuRecords.getNum()));
        return Response.ok(records);
    }

    @PostMapping("/getCuInfoByOrderId")
    @ApiOperation(value = "获取订单冲Cu最新记录")
    public Response<TCuRecords> getCuInfoByOrderId(@RequestBody TCuRecordsReq cuRecords){
        TCuRecords records = cuRecordsService.getOne(new LambdaQueryWrapper<TCuRecords>().eq(TCuRecords::getOrderId, cuRecords.getOrderId()).orderByDesc(TCuRecords::getCreateTime).last("limit 1"));
        return Response.ok(records);
    }
    @PostMapping("/getTurnoverLabelCount")
    @ApiOperation(value = "获取标签打印数量")
    public Response<Integer> getTurnoverLabelCount(@RequestBody TCuRecordsReq cuRecords){
        List<TCuRecords> records = cuRecordsService.list(new LambdaQueryWrapper<TCuRecords>().eq(TCuRecords::getOrderId, cuRecords.getOrderId()));
        if(CollectionUtils.isEmpty(records)){
            return Response.ok(0);
        }
        return  Response.ok((int)Math.round((records.stream().mapToDouble(TCuRecords::getTurnoverQuantity).sum())));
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
        StatusBatchHandleEntity handleEntity = cuRecordsService.batchHandleStatus(req);
        return Response.ok(handleEntity);
    }

    @Override
    @PostMapping(value = "pageQuery")
    @ApiOperation(value = "分页查询")
    public Response<PageResult<CuRecordsOutInfo>> pageQuery(@RequestBody CuRecordsPageQueryReq cuRecordsPageQueryReq) {
        CuRecordsQueryEntity cuRecordsQueryEntity = cuRecordsConverter.cuRecordsQueryToEntity(cuRecordsPageQueryReq);
        PageQueryEntity pageQueryEntity = new PageQueryEntity(cuRecordsPageQueryReq.getPageIndex(), cuRecordsPageQueryReq.getPageSize());
        PageResult<CuRecordsEntity> pageResult = cuRecordsService.pageQuery(cuRecordsQueryEntity, pageQueryEntity);
        PageResult<CuRecordsOutInfo> cuRecordsPageResult = cuRecordsConverter.pageEntityToPageOut(pageResult);
        return Response.ok(cuRecordsPageResult);
    }

    @Override
    public Response<List<CuRecordsOutInfo>> queryList(CuRecordsPageQueryReq cuRecordsPageQueryReq) {
        CuRecordsQueryEntity cuRecordsQueryEntity = cuRecordsConverter.cuRecordsQueryToEntity(cuRecordsPageQueryReq);
        List<CuRecordsEntity> pageResult = cuRecordsService.listQuery(cuRecordsQueryEntity);
        List<CuRecordsOutInfo> result = cuRecordsConverter.entitiesToOutList(pageResult);
        return Response.ok(result);
    }
}
