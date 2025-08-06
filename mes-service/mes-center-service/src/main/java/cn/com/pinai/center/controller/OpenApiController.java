package cn.com.pinai.center.controller;

import cn.com.pinai.center.bean.api.req.DcSwingNgCountReq;
import cn.com.pinai.center.bean.api.req.OrderU9Request;
import cn.com.pinai.center.bean.api.req.TcoFeedingReq;
import cn.com.pinai.center.bean.dataobject.MaterialDo;
import cn.com.pinai.center.bean.dataobject.ProductionOrderDO;
import cn.com.pinai.center.bean.entity.ProductionOrderEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingEntity;
import cn.com.pinai.center.bean.entity.TcoFeedingPrintRecordEntity;
import cn.com.pinai.center.constant.TcoFeedingRelationResponseCode;
import cn.com.pinai.center.erp.ErpResult;
import cn.com.pinai.center.erp.ItemDto;
import cn.com.pinai.center.erp.ItemMaster;
import cn.com.pinai.center.erp.ItemMasterReq;
import cn.com.pinai.center.mapper.MaterialMapper;
import cn.com.pinai.center.mapper.ProductionOrderMapper;
import cn.com.pinai.center.service.*;
import cn.com.pinai.core.annotation.LogAnnotation;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ReviewStatusEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.user.api.resp.MaterialOutInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/open")
@Slf4j
@Api(tags = "投料验证")
public class OpenApiController {
    @Resource
    private TcoFeedingService tcoFeedingService;
    @Resource
    private TcoFeedingPrintRecordService feedingPrintRecordService;
    @Resource
    private ProductionLineOrderServiceI productionOrderServiceI;
    @Resource
    private MaterialServicel materialService;
    @Resource
    private ErpService erpService;
    @Resource
    private MaterialMapper materialMapper;
    @Resource
    private ProductionOrderMapper productionOrderMapper;

    @PostMapping(value = "validateFeeding")
    @ApiOperation(value = "投料数据校验")
    public Response<String> pageQuery(@Validated @RequestBody TcoFeedingReq req) {
        if (StringUtils.isBlank(req.getType())) {
            req.setType("ok");
        }
        //查询投料信息
        TcoFeedingEntity entity = tcoFeedingService.getOneByConditions(req.getFinishedProductMaterialCode(), req.getMaterialCode(), req.getProductionLineId(), req.getShipmentItemNo());
        Assert.notNull(entity, TcoFeedingRelationResponseCode.DATA_IS_NOT_EXIST);
        //摆TCO数+1大于领料数报错
        Assert.isFalse(entity.getSwingTco() + 1 > entity.getCount(), TcoFeedingRelationResponseCode.FEEDING_NUM_IS_BIG);
        if ("ok".equalsIgnoreCase(req.getType())) {
            //校验成功摆tco数+1
            tcoFeedingService.updateSwingTcoNum(entity);
        } else {
            tcoFeedingService.updateTcoNgCount(entity);
        }
        return Response.ok("校验成功");
    }


    @PostMapping(value = "updateDcCount")
    @LogAnnotation
    @ApiOperation(value = "更新摆放/NG数量")
    public Response updateDcCount(@Validated @RequestBody DcSwingNgCountReq req) {
        //查询投料标签记录信息
        TcoFeedingPrintRecordEntity entity = feedingPrintRecordService.getByQrCode(req.getQrCode());
        Assert.notNull(entity, TcoFeedingRelationResponseCode.PRINT_DATA_IS_NOT_EXIST);
        if ("ok".equalsIgnoreCase(req.getType())) {
            // 摆放数量+2
            feedingPrintRecordService.updateSwingCount(entity);
        } else {
            // Ng数量+2
            feedingPrintRecordService.updateNgCount(entity);
        }
        return Response.OK_VOID;
    }

    @PostMapping(value = "/order/addOrUpdate")
    public void orderAddOrUpdate(@RequestBody OrderU9Request order){
        //判断订单是否存在
        List<ProductionOrderEntity> list = productionOrderServiceI.getAllOrderId(order.getDocno());
        if(CollectionUtils.isEmpty(list)){
            //判断料号是否存在
            List<MaterialOutInfo> materialList =  materialService.queryAllByCode(order.getCode());
            if(CollectionUtils.isEmpty(materialList)){
                //调用U9料号接口获取料号信息
                ItemMaster itemMaster = new ItemMaster();
                itemMaster.setCode(order.getCode());
                ItemMasterReq itemMasterReq = new ItemMasterReq();
                itemMasterReq.setItemMaster(itemMaster);
                List<ItemMasterReq> itemMasterReqs = new java.util.ArrayList<>();
                itemMasterReqs.add(itemMasterReq);
                List<ItemDto> itemDtos = erpService.getItemMaster(getToken(),itemMasterReqs).getData();
                if(CollectionUtils.isEmpty(itemDtos)){
                    for(ItemDto dto:itemDtos){
                        //新增物料信息
                        MaterialDo materialDo = new MaterialDo();
                        materialDo.setCode(dto.getM_code());
                        materialDo.setName(dto.getM_name());
                        materialDo.setNorms(dto.getM_sPECS());
                        materialDo.setCreateUser(dto.getM_createdBy());
                        materialDo.setCompany(dto.getM_costUOM().getM_name());
                        materialDo.setCreateTime(new Date());
                        //已审核
                        materialDo.setBillState(1);
                        materialDo.setIsProject("否");
                        materialMapper.insert(materialDo);
                    }
                }
            }
            //新增订单信息
            ProductionOrderDO orderDo = new ProductionOrderDO();
            orderDo.setOrderId(order.getDocno());
            orderDo.setParentOrderId(order.getDocno());
            orderDo.setMaterialCode(order.getCode());
            orderDo.setUnit(order.getUnit());
            orderDo.setPlannedQuantity(Integer.parseInt(order.getProductqty()));
            orderDo.setStatus(ReviewStatusEnum.FAIL.getStatus());
            orderDo.setCertificateTime(new Date());
            productionOrderMapper.insert(orderDo);
        }
    }

    private String getToken(){
        ErpResult result = erpService.getAuthCode();
        if(result!=null){
            ErpResult token = erpService.getToken((String) result.getData());
            if(token!=null){
                return (String) token.getData();
            }else{
                return null;
            }
        }else {
            return null;
        }
    }
}
