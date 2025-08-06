package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.BoxNumberManagementPageQueryReq;
import cn.com.pinai.center.bean.api.resp.BoxNumberManagementOutInfo;
import cn.com.pinai.center.bean.api.resp.WorkProcedureOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BoxNumberManageResponseCode;
import cn.com.pinai.center.constant.BoxNumberManageType;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportTypeConstant;
import cn.com.pinai.center.converter.BoxNumberManagementConverter;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.BoxNumberManagementService;
import cn.com.pinai.center.service.MaterialProductService;
import cn.com.pinai.center.service.ProductProductionRecordsService;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.service.relation.InjectRelation;
import cn.hutool.core.util.ObjectUtil;
import io.netty.util.internal.StringUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BoxNumberManagementServiceImpl implements BoxNumberManagementService {

    @Resource
    private BoxNumberManagementRepository boxNumberManagementRepository;

    @Resource
    private BoxNumberManagementConverter boxNumberManagementConverter;

    @Resource
    private MaterialProduceReportRepository materialProduceReportRepository;

    @Resource
    private ProductionOrderRepository productionOrderRepository;

    @Resource
    private ProductProductionRecordsService productProductionRecordsService;

    @Resource
    private ProductionOrderDetailRepository detailRepository;

    @Resource
    private MaterialProductRepository materialProductRepository;

    @Resource
    private MaterialProductService materialProductService;

    @Override
    public void add(BoxNumberManagementEntity entity) {
        boxNumberManagementRepository.add(entity);
    }

    @Override
    public void edit(BoxNumberManagementEntity entity) {
        BoxNumberManagementEntity box = boxNumberManagementRepository.getOneByPackageCode(entity.getBoxNumber());
        if (ObjectUtil.isNotNull(box) && !StringUtil.isNullOrEmpty(box.getDateAllowed())) {
            entity.setDateAllowed(box.getDateAllowed());
        }
        if (!StringUtil.isNullOrEmpty(entity.getDateAllowed())){
            // 查询有多少不同日期的产品
            List<String> list = Arrays.asList(entity.getDateAllowed().split(","));
            // 检验是否存在多个日期物料，若存在则不可修改至标准！
            Assert.isFalse(BoxNumberManageType.STANDARD.equals(entity.getStatus()) && list.size() > 1, BoxNumberManageResponseCode.NOT_MODIFY_TO_STANDARD, list.size());
            // 如箱内存在3个日期的物料，保存时校验不可修改至小于3个日期
            Assert.isFalse(entity.getDaysAllowed() < list.size(), BoxNumberManageResponseCode.NOT_MODIFY_DATE, list.size(), list.size());
        }
        if (BoxNumberManageType.STANDARD.equals(entity.getStatus())) {
            entity.setDaysAllowed(1);
        }
        boxNumberManagementRepository.edit(entity);
    }

    @Override
    public void updateBoxAllowedDate(BoxNumberManagementEntity entity) {
        boxNumberManagementRepository.edit(entity);
    }

    @Override
    public PageResult<BoxNumberManagementEntity> pageQuery(BoxNumberManagementQueryEntity entity, PageQueryEntity pageQuery) {
        return boxNumberManagementRepository.pageQuery(entity, pageQuery);
    }

    @Override
    public PageResult<BoxNumberManagementOutInfo> boxNumberManagementQuery(BoxNumberManagementPageQueryReq pageQueryReq) {
        BoxNumberManagementQueryEntity materialQueryEntity = boxNumberManagementConverter.queryToEntity(pageQueryReq);
        PageResult<BoxNumberManagementEntity> pageResult = boxNumberManagementRepository.boxNumberManagementPageQuery(materialQueryEntity);
        InjectRelation.inject(pageResult);
        return boxNumberManagementConverter.pageEntityToPageOut(pageResult);
    }

    @Override
    public List<WorkProcedureOutput> getWorkProcedure(String boxNumber) {
        BoxNumberManagementEntity entity = boxNumberManagementRepository.getOneByPackageCode(boxNumber);
        Assert.notNull(entity, BoxNumberManageResponseCode.BOX_NUMBER_NOT_EXISTED, boxNumber);
        Assert.isFalse(BoxNumberManageType.STANDARD.equals(entity.getUnbindStatus()),BoxNumberManageResponseCode.BOX_NUMBER_IS_UNBIND,boxNumber);

        return getWorkProcedureList(boxNumber);
    }

    @Override
    @Transactional
    public Response unbind(BoxNumberManagementUnbindEntity unbindEntity) {
        BoxNumberManagementEntity entity = boxNumberManagementRepository.getOneById(unbindEntity.getId());
        String boxNumber = entity.getBoxNumber();
        Assert.isFalse(BoxNumberManageType.STANDARD.equals(entity.getUnbindStatus()),BoxNumberManageResponseCode.BOX_NUMBER_IS_UNBIND,boxNumber);
        List<WorkProcedureOutput> workProcedureList = getWorkProcedureList(boxNumber);

        //获取需解绑工序
        List<WorkProcedureOutput> unbindList = new ArrayList<>();
        List<String> procedureCodeList =new ArrayList<>();
        for (int i = 0; i < workProcedureList.size(); i++) {
            if(unbindEntity.getWorkProcedureCode().equals(workProcedureList.get(i).getWorkProcessCode())){
                unbindEntity.setWorkProcedureName(workProcedureList.get(i).getWorkProcessName());
                for (int j = 0; j < (workProcedureList.size() - i); j++) {
                    unbindList.add(workProcedureList.get(i + j));
                    procedureCodeList.add(workProcedureList.get(i + j).getWorkProcessCode());
                }
                break;
            }
        }
        Assert.isFalse(unbindList.size() <= 0,BoxNumberManageResponseCode.WORK_PROCEDURE_ERROR,unbindEntity.getWorkProcedureCode());
        //只筛选出reportType字段
        List<String> reportTypeList = unbindList.stream().map(WorkProcedureOutput::getReportType).collect(Collectors.toList());
        //需要解绑的所有序列号

        List<MaterialProductEntity> materialProductList =materialProductService.queryListByPackageCode(boxNumber);
        Assert.isFalse(materialProductList.size() <= 0,BoxNumberManageResponseCode.REPORT_ENTITY_NOT_EXISTED,boxNumber);

        for(MaterialProductEntity materialProductEntity:materialProductList){
            //解绑报工表
            materialProduceReportRepository.updateUnbindSignBatch(materialProductEntity.getMaterialProductCode(),reportTypeList);
        }
        //解绑产品生产记录表
        productProductionRecordsService.updateUnbindSignBatch(materialProductList.stream().map(MaterialProductEntity::getMaterialProductCode).collect(Collectors.toList()));
        //解绑产品生产明细表
        detailRepository.decreOkQtyBatch(materialProductList.get(0).getOrderId(), procedureCodeList, materialProductList.size());
        //解绑订单完成数量
        productionOrderRepository.decreFinishNum(materialProductList.get(0).getOrderId(), materialProductList.size());
        //解绑箱号
        boxNumberManagementRepository.unbind(unbindEntity);
        return Response.OK_VOID;
    }

    /**
     * 修改订单数量
     * @param bind
     * @param materialProduceReportEntity
     */
    public void updateOrderNum(MaterialProduceReportEntity bind,MaterialProduceReportEntity materialProduceReportEntity){
        synchronized (this){
            // 工序完成数量-1
            if(materialProduceReportEntity.getResult().equals(OkNgEnum.OK.getCode())){
                detailRepository.decreOkQty(bind.getOrderId(), materialProduceReportEntity.getProcedureCode(), 1);
            }else{
                detailRepository.decreNgQty(bind.getOrderId(), materialProduceReportEntity.getProcedureCode(), 1);
            }

            // 工单完成数量-1
            if(bind.getReportType().equals(ReportTypeConstant.PACK)){
                productionOrderRepository.decreFinishNum(bind.getOrderId(), 1);
            }
        }
    }

    /**
     * 获取工序
     * @param boxNumber
     * @return
     */
    private List<WorkProcedureOutput> getWorkProcedureList(String boxNumber){
//        MaterialProduceReportEntity materialProduceReportEntity = materialProduceReportRepository.getFirstProductionByPackageCode(boxNumber);
//        Assert.notNull(materialProduceReportEntity, BoxNumberManageResponseCode.PRODUCT_NOT_EXISTS, boxNumber);

        MaterialProductEntity materialProductEntity = materialProductRepository.getFirstProductionByPackageCode(boxNumber);
        Assert.notNull(materialProductEntity, BoxNumberManageResponseCode.PRODUCT_NOT_EXISTS, boxNumber);
        ProductionOrderEntity productionOrderEntity = productionOrderRepository.getEntityByOrderId(materialProductEntity.getOrderId());



        Assert.notNull(productionOrderEntity, BoxNumberManageResponseCode.ORDER_NOT_EXISTS, boxNumber);
        List<ProcessEntity> processList = productionOrderEntity.getProcessDetails().getProcessList();
        Assert.isFalse(processList.size() <= 0,BoxNumberManageResponseCode.WORK_PROCEDURE_NOT_EXISTS,boxNumber);
        List<MaterialProduceReportEntity> materialProduceReportEntities = materialProduceReportRepository.listByMaterialProductionCode(materialProductEntity.getMaterialProductCode());
        //剔除焊接报工工序，激光焊接工序
        String solderingWorkProcedure = null;
        String laserWorkProcedure = null;
        for (MaterialProduceReportEntity reportEntity: materialProduceReportEntities) {
            if(ReportTypeConstant.SOLDERING.equals(reportEntity.getReportType())){
                solderingWorkProcedure = reportEntity.getProcedureCode();
            }

            if(ReportTypeConstant.LASER.equals(reportEntity.getReportType())){
                laserWorkProcedure = reportEntity.getProcedureCode();
            }
        }
        List<WorkProcedureOutput> outputs = new ArrayList<>();
        //List<MaterialProduceReportEntity>  materialProduceReportEntityList = materialProduceReportRepository.listByMaterialProductionCode(materialProduceReportEntity.getMaterialProductionCode());
        for (ProcessEntity processEntity: processList) {
            if(!processEntity.getWorkProcessCode().equals(solderingWorkProcedure)
                    &&  !processEntity.getWorkProcessCode().equals(laserWorkProcedure)
                    && !processEntity.getWorkProcessName().contains("焊接")){
                WorkProcedureOutput output = boxNumberManagementConverter.processEntityToOuts(processEntity);
//                MaterialProduceReportEntity materialProduceReport = materialProduceReportRepository.getFirstProductionByWorkProcedure(output.getWorkProcessCode());
//                if(materialProduceReport != null){
//                    output.setReportType(materialProduceReport.getReportType());
//                }
                for (MaterialProduceReportEntity entity : materialProduceReportEntities){
                    if(entity.getProcedureCode().equals(output.getWorkProcessCode())){
                        output.setReportType(entity.getReportType());
                    }
                }
                outputs.add(output);
            }
        }
        return outputs;
    }

    @Override
    public boolean unLock(String boxNumber) {
        return boxNumberManagementRepository.unLock(boxNumber);
    }

    @Override
    public BoxNumberManagementEntity getOneByPackageCode(String packageCode) {
        return boxNumberManagementRepository.getOneByPackageCode(packageCode);
    }
}
