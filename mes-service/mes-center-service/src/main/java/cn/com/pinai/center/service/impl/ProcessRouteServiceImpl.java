package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.PrWorkProcedureEditReq;
import cn.com.pinai.center.bean.api.req.ProcessRouteHandleReq;
import cn.com.pinai.center.bean.api.resp.PrWorkProcedureOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.CheckStatusType;
import cn.com.pinai.center.constant.OperationType;
import cn.com.pinai.center.converter.PrWorkProcedureConverter;
import cn.com.pinai.center.converter.ProcessRouteConverter;
import cn.com.pinai.center.converter.ProductionOrderDetailConverter;
import cn.com.pinai.center.enums.NonScanRepostEnum;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.PrWorkProcedureService;
import cn.com.pinai.center.service.ProcessRouteService;
import cn.com.pinai.center.service.ReportMsgCacheService;
import cn.com.pinai.core.bean.entity.HandleResultDto;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.BatchHandleResultConstant;
import cn.com.pinai.core.constant.HandleResultType;
import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author
 * @since 2022-01-04 10:46:23
 */
@Service
@Slf4j
public class ProcessRouteServiceImpl implements ProcessRouteService {

    @Resource
    private ProcessRouteRepository processRouteRepository;

    @Resource
    private MaterialRepository materialRepository;

    @Resource
    private WorkProcedureRepository workProcedureRepository;

    @Resource
    private EquipmentRepository equipmentRepository;

    @Resource
    private PrWpEquipmentRepository prWpEquipmentRepository;

    @Resource
    private PrWorkProcedureRepository prWorkProcedureRepository;

    @Resource
    private PrWorkProcedureService prWorkProcedureService;

    @Resource
    private ProcessRouteConverter processRouteConverter;

    @Resource
    private PrWorkProcedureConverter prWorkProcedureConverter;

    @Resource
    private IdGenerator idGenerator;

    @Resource
    private ProductionOrderRepository productionOrderRepository;

    @Resource
    private ReportMsgCacheService reportMsgCacheService;

    @Resource
    private ProductionOrderDetailRepository productionOrderDetailRepository;

    @Resource
    private ProductionOrderDetailConverter productionOrderDetailConverter;

    @Resource
    private UserFeign userFeign;

    @Override
    public void add(ProcessRouteEntity processRouteEntity) {
        // TODO:校验重复、生成序列号
        processRouteRepository.add(processRouteEntity);
    }

    @Override
    @Transactional
    public Response edit(ProcessRouteEditEntity processRouteEditEntity) {

        //工艺路线校验
        if (processRouteEditEntity.getStepNum() != processRouteEditEntity.getWorkProcedures().size()) {
            return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_STEP_NUM_FAIL, processRouteEditEntity.getCode());
        }

        String materialCode = processRouteEditEntity.getMaterialCode();
        MaterialEntity materialEntity = materialRepository.getMaterialByMaterialCode(materialCode);

        if (materialEntity == null) {
            return Response.fail(BasicDataResponseCode.MATERIAL_STATUS_FAIL, materialCode);
        }

        if (CheckStatusType.NO_CHECK.equals(materialEntity.getBillState())) {
            return Response.fail(BasicDataResponseCode.MATERIAL_NOT_CHECKED, materialCode);
        }

        //工序校验
        List<PrWorkProcedureEditReq> workProcedureEditReqs = processRouteEditEntity.getWorkProcedures();
        List<PrWorkProcedureEntity> procedureEntities = new ArrayList<>();
        List<PrWpEquipmentEntity> equipmentEntities = new ArrayList<>();
        for (int i = 0; i < workProcedureEditReqs.size(); i++) {
            PrWorkProcedureEditReq editReq = workProcedureEditReqs.get(i);
            WorkProcedureEntity workProcedureEntity = workProcedureRepository.getByCode(editReq.getWorkProcedureCode());
            if (workProcedureEntity == null) {
                return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_STATUS_FAIL, editReq.getWorkProcedureCode());
            }

            if (CheckStatusType.NO_CHECK.equals(workProcedureEntity.getStatus())) {
                return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_NOT_CHECKED, editReq.getWorkProcedureCode());
            }

            //设备校验
            List<String> equipments = editReq.getEquipmentList();
            if (equipments != null) {
                for (int j = 0; j < equipments.size(); j++) {
                    String equipmentId = equipments.get(j);
                    EquipmentEntity equipmentEntity = equipmentRepository.getEntityByEquipmentId(equipmentId);
                    if (equipmentEntity == null) {
                        return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_STATUS_FAIL, equipmentId);
                    }

                    if (CheckStatusType.NO_CHECK.equals(equipmentEntity.getStatus())) {
                        return Response.fail(BasicDataResponseCode.EQUIPMENT_NOT_CHECKED, equipmentId);
                    }

                    //设备
                    PrWpEquipmentEntity prWpEquipmentEntity = new PrWpEquipmentEntity();
                    prWpEquipmentEntity.setProcessCode(processRouteEditEntity.getCode());
                    prWpEquipmentEntity.setWorkProcedureCode(workProcedureEntity.getCode());
                    prWpEquipmentEntity.setEquipmentId(equipmentEntity.getEquipmentId());
                    prWpEquipmentEntity.setEquipmentName(equipmentEntity.getName());
                    equipmentEntities.add(prWpEquipmentEntity);
                }
            }

            //工序
            PrWorkProcedureEntity prWorkProcedureEntity = prWorkProcedureConverter.editReqToEntity(editReq);
            prWorkProcedureEntity.setWorkProcedureName(workProcedureEntity.getName());
            prWorkProcedureEntity.setSerialNum(i + 1);
            prWorkProcedureEntity.setProcessCode(processRouteEditEntity.getCode());
            procedureEntities.add(prWorkProcedureEntity);
        }
        PrWorkProcedureQueryEntity prWorkProcedureQueryEntity = new PrWorkProcedureQueryEntity();
        prWorkProcedureQueryEntity.setProcessCode(processRouteEditEntity.getCode());
        List<PrWorkProcedureOutput> prWorkProcedureOutputs = prWorkProcedureService.queryAllByProcessCode(prWorkProcedureQueryEntity);
        log.info("before"+prWorkProcedureOutputs.toString());

        //更新工艺路线
        processRouteRepository.edit(processRouteConverter.editEntieyToDoEntity(processRouteEditEntity));

        //删除旧工序旧设备
        prWorkProcedureRepository.deleteByProcessCode(processRouteEditEntity.getCode());
        prWpEquipmentRepository.deleteByProcessCode(processRouteEditEntity.getCode());

        //绑定新工序绑定新设备
        prWorkProcedureRepository.addList(procedureEntities);
        prWpEquipmentRepository.addList(equipmentEntities);

        //设置工艺路线修改标识
        reportMsgCacheService.setProcessRouteUpdateIdentityCache(materialCode);

        return Response.OK_VOID;
    }

    @Override
    public PageResult<ProcessRouteEntity> pageQuery(ProcessRouteQueryEntity processRouteQueryEntity, PageQueryEntity
            pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(processRouteQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), processRouteQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                processRouteQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }else{
                List<String> isNotExist = new ArrayList();
                isNotExist.add("0000000");
                processRouteQueryEntity.setUserIds(isNotExist);
            }
        }
        PageResult<ProcessRouteEntity> pageResult = processRouteRepository.pageQuery(processRouteQueryEntity, pageQueryEntity);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    @Transactional
    public HandleResultOutInfo handleProcessRoute(ProcessRouteHandleReq processRouteHandleReq) {
        HandleResultOutInfo handleResultOutInfo = new HandleResultOutInfo();
        int successTotal = 0;
        int failTotal = 0;
        Integer type = processRouteHandleReq.getType();
        List<Long> ids = processRouteHandleReq.getIds();
        List<HandleResultDto> handleResultDtos = new ArrayList<>();
        for (Long id : ids) {
            HandleResultDto handleResultDto = new HandleResultDto();
            ProcessRouteEntity processRouteEntity = processRouteRepository.getById(id);
            String code = processRouteEntity.getCode();
            Integer status = processRouteEntity.getStatus();
            //审核
            if (OperationType.CHECK.equals(type)) {
                handleResultDto.setOperation(String.format(BatchHandleResultConstant.CHECK_OPERATION, code));
                //已审核
                if (CheckStatusType.CHECKED.equals(status)) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.NO_NEED_CHECK, code));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                processRouteEntity.setStatus(OperationType.CHECK);
                processRouteEntity.setCheckTime(new Date());
                processRouteEntity.setCheckUser(TokenHelper.getUsername());
                boolean result = processRouteRepository.updateProcessRoute(processRouteEntity);

                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.CHECK_FAIL, code, BatchHandleResultConstant.PROCESS_ROUTE));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                //更新订单工艺路线
                String materialCode = processRouteEntity.getMaterialCode();
                if(reportMsgCacheService.getProcessRouteUpdateIdentityCache(materialCode)){
                    List<ProductionOrderEntity> productionOrderEntities = productionOrderRepository.listByMaterialCode(materialCode);
                    for (ProductionOrderEntity entity: productionOrderEntities) {
                        ProcessRouteDetailsEntity routeDetailsEntity = processRouteRepository.getDetailsByMaterialCode(materialCode);
                        //clone：生产订单报工只保存报工的工序、单独处理
                        ProcessRouteDetailsEntity report = ObjectUtil.clone(routeDetailsEntity);
                        report.getProcessList().removeIf(item -> item.getWorkReport().equals(Boolean.FALSE)&&item.getWorkReportNonScan().equals(NonScanRepostEnum.NOT_NEED_NON_SCAN_REPORT.getCode()));
                        List<ProcessEntity>  processEntities = report.getProcessList();

                        //订单详情修改
                        List<ProductionOrderDetailEntity> productionOrderDetailEntities = productionOrderDetailRepository.orderDetailPlan(entity.getOrderId());
                        //删除工序
                        Iterator<ProductionOrderDetailEntity> iterator = productionOrderDetailEntities.iterator();
                        while (iterator.hasNext()) {
                            ProductionOrderDetailEntity detailsEntity = iterator.next();
                            //删除工序
                            boolean isDel = processEntities.stream().anyMatch(item -> item.getWorkProcessCode().equals(detailsEntity.getProcedureCode()));
                            if(!isDel){
                                productionOrderDetailRepository.delById(detailsEntity.getId());
                                iterator.remove();
                            }
                        }

                        //添加工序
                        for (ProcessEntity processEntity: processEntities) {
                            boolean isAdd = productionOrderDetailEntities.stream().anyMatch(item -> item.getProcedureCode().equals(processEntity.getWorkProcessCode()));
                            if(!isAdd){
                                ProductionOrderDetailEntity productionOrderDetail = productionOrderDetailConverter.processEntityToDetailEntity(processEntity,entity);
                                productionOrderDetailRepository.add(productionOrderDetail);
                            }
                        }

                        //更新订单内工艺路线
                        productionOrderRepository.editProcessDetails(report,entity.getOrderId());
                    }

                    //删除更新标识
                    reportMsgCacheService.delProcessRouteUpdateIdentityCache(materialCode);
                }

                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.CHECK_SUCCESS, code, BatchHandleResultConstant.PROCESS_ROUTE));
                handleResultDtos.add(handleResultDto);
                successTotal++;
                continue;
            }

            //反审核
            if (OperationType.DE_APPROVAL.equals(type)) {
                handleResultDto.setOperation(String.format(BatchHandleResultConstant.DE_APPROVAL_OPERATION, code));
                //未审核
                if (CheckStatusType.NO_CHECK.equals(status)) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.NO_NEED_DE_APPROVAL, code));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                processRouteEntity.setStatus(OperationType.DE_APPROVAL);
                boolean result = processRouteRepository.updateProcessRoute(processRouteEntity);
                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DE_APPROVAL_FAIL, code, BatchHandleResultConstant.PROCESS_ROUTE));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }
                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.DE_APPROVAL_SUCCESS, code, BatchHandleResultConstant.PROCESS_ROUTE));
                handleResultDtos.add(handleResultDto);
                successTotal++;
                continue;
            }

            //删除
            if (OperationType.DELETE.equals(type)) {
                handleResultDto.setOperation(String.format(BatchHandleResultConstant.DELETE_OPERATION, code));
                //已审核
                if (CheckStatusType.CHECKED.equals(status)) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DELETE_CHECKED, code, BatchHandleResultConstant.PROCESS_ROUTE));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }

                boolean result = processRouteRepository.delProcessRoute(processRouteEntity.getId());
                if (!result) {
                    handleResultDto.setResult(HandleResultType.FAIL);
                    handleResultDto.setInfo(String.format(BatchHandleResultConstant.DELETE_FAIL, code, BatchHandleResultConstant.PROCESS_ROUTE));
                    handleResultDtos.add(handleResultDto);
                    failTotal++;
                    continue;
                }
                handleResultDto.setResult(HandleResultType.SUCCESS);
                handleResultDto.setInfo(String.format(BatchHandleResultConstant.DELETE_SUCCESS, code, BatchHandleResultConstant.PROCESS_ROUTE));
                handleResultDtos.add(handleResultDto);
                successTotal++;
                continue;
            }

        }

        handleResultOutInfo.setSuccessTotal(successTotal);
        handleResultOutInfo.setFailTotal(failTotal);
        handleResultOutInfo.setResult(handleResultDtos);
        return handleResultOutInfo;
    }

    @Override
    @Transactional
    public Response<String> importSave(List<ProcessRouteImportEntity> entities, Integer importType) {
        List<PrWorkProcedureEntity> prwpEntitys = new ArrayList<>();
        ProcessRouteEntity entity = processRouteConverter.importEntityToEntity(entities.get(0));
        ProcessRouteEntity processRouteEntity = processRouteRepository.getByMaterialCode(entity.getMaterialCode());

        //检测工艺路线名称一致
        for (int i = 1; i < entities.size(); i++) {
            //检测工艺路线名称一致
            if (!entity.getName().equals(entities.get(i).getName())) {
                return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_NAME_ATYPISM);
            }
            //检测物料编码一致
            if (!entity.getMaterialCode().equals(entities.get(i).getMaterialCode())) {
                return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_MATERIAL_CODE_ATYPISM);
            }
            //检测工序数一致
            if (!entity.getStepNum().equals(entities.get(i).getStepNum())) {
                return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_STEP_NUM_ATYPISM);
            }
        }

        //检测工序数正确性
        if (!entity.getStepNum().equals(entities.size())) {
            return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_STEP_NUM_INCORRECT);
        }

        String processRouteCode = idGenerator.generateProcessRouteCode();

        //检测工序
        for (int i = 0; i < entities.size(); i++) {
            ProcessRouteImportEntity importEntity = entities.get(i);
            String workProcedure = trim(importEntity.getWorkProcedure());
            WorkProcedureEntity workProcedureEntity = null;
            try {
                int index = workProcedure.indexOf(" ");
                String workProcedureCode = workProcedure.substring(0, index);
                workProcedureEntity = workProcedureRepository.getByCode(workProcedureCode);
            } catch (Exception e) {
                log.error("工序"+workProcedure+"不合规："+e.getMessage());
                return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_NOT_COMPLIANCE, workProcedure);
            }

            //工序为空，不可覆盖
            if (ObjectUtil.isNotNull(workProcedureEntity)) {
                //工序未审核，不可覆盖
                if (CheckStatusType.NO_CHECK.equals(workProcedureEntity.getStatus())) {
                    return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_NOT_CHECKED, workProcedure);
                }
            } else {
                return Response.fail(BasicDataResponseCode.WORK_PROCEDURE_STATUS_FAIL, workProcedure);
            }

            Integer previousProcess = importEntity.getPreviousProcess();
            if (previousProcess != 0) {
                //不存在前道工序
                if (!contain(entities, previousProcess)) {
                    return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_NO_PREVIOUS_PROCESS, workProcedure);
                }
            }
            PrWorkProcedureEntity prwpEntity = new PrWorkProcedureEntity();
            prwpEntity.setWorkProcedureCode(workProcedureEntity.getCode());
            prwpEntity.setWorkProcedureName(workProcedureEntity.getName());
            //工艺路线为空
            if (ObjectUtil.isNotNull(processRouteEntity)) {
                prwpEntity.setProcessCode(processRouteEntity.getCode());
            } else {
                prwpEntity.setProcessCode(processRouteCode);
            }
            prwpEntity.setSerialNum(importEntity.getSerialNum());
            prwpEntity.setWorkReport(false);

            prwpEntitys.add(prwpEntity);
        }

        MaterialEntity materialEntity = materialRepository.getByCode(entity.getMaterialCode());

        //物料不存在
        if (!ObjectUtil.isNotNull(materialEntity)) {
            return Response.fail(BasicDataResponseCode.MATERIAL_STATUS_FAIL, entity.getMaterialCode());
        }

        log.error("工序总条数"+prwpEntitys.size());
        //工序为空，未知异
        if (prwpEntitys.size() <= 0) {
            return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_COVER_FAIL, entity.getName());
        }

        entity.setMaterialName(materialEntity.getName());

        //覆盖:存在原数据且未审核则直接修改、不可追加新数据
        if (importType.equals(ImportTypeEnum.OVERRIDE.getType())) {
            //物料未审核
            if (CheckStatusType.CHECKED.equals(materialEntity.getBillState())) {
                return Response.fail(BasicDataResponseCode.MATERIAL_NOT_CHECKED, entity.getMaterialCode());
            }
            //工艺路线为空，不可覆盖
            if (ObjectUtil.isNotNull(processRouteEntity)) {
                //工艺路线已审核，不可覆盖
                if (CheckStatusType.CHECKED.equals(processRouteEntity.getStatus())) {
                    return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_STATUS_SUCCESS, entity.getName());
                }

                //删除旧工序,旧设备
                prWorkProcedureRepository.deleteByProcessCode(processRouteEntity.getCode());
                prWpEquipmentRepository.deleteByProcessCode(processRouteEntity.getCode());

                //覆盖工艺流程
                processRouteRepository.edit(entity);
            } else {
                return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_STATUS_FAIL, entity.getName());
            }
        }

        //追加：存在原数据直接略过、不存在直接添加
        if (importType.equals(ImportTypeEnum.APPEND.getType())) {
            //物料未审核
            if (CheckStatusType.NO_CHECK.equals(materialEntity.getBillState())) {
                return Response.fail(BasicDataResponseCode.MATERIAL_NOT_CHECKED, entity.getMaterialCode());
            }

            //存在工艺路线不可追加
            if (ObjectUtil.isNotNull(processRouteEntity)) {
                return Response.fail(BasicDataResponseCode.PROCESS_ROUTE_IS_EXISTED, entity.getMaterialCode());
            }

            entity.setCode(processRouteCode);
            //追加工艺流程
            processRouteRepository.add(entity);
        }

        //绑定工序
        prWorkProcedureRepository.addList(prwpEntitys);
        return Response.ok(processRouteCode);
    }

    @Override
    public ProcessRouteEntity detail(String materialCode) {
        return processRouteRepository.getByMaterialCode(materialCode);
    }

    /**
     * 去除字符串中头部和尾部所包含的空格（包括:空格(全角，半角)、制表符、换页符等）
     *
     * @param s
     * @return
     */
    public static String trim(String s) {
        String result = "";
        if (null != s && !"".equals(s)) {
            result = s.replaceAll("^[　*| *| *|//s*]*", "").replaceAll("[　*| *| *|//s*]*$", "");
        }
        return result;
    }

    /**
     * 判断是否存在前道工序
     *
     * @param entities
     * @param previousProcess
     * @return
     */
    public static Boolean contain(List<ProcessRouteImportEntity> entities, Integer previousProcess) {
        Boolean contain = false;
        for (ProcessRouteImportEntity entity :
                entities) {
            if (previousProcess.equals(entity.getSerialNum())) {
                contain = true;
            }
        }
        return contain;
    }
}