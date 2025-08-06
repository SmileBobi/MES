package cn.com.pinai.center.ext;

import cn.com.pinai.center.bean.dataobject.SolderPadMaterialPointDO;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.enums.NonScanRepostEnum;
import cn.com.pinai.center.enums.OrderCloseStatusEnum;
import cn.com.pinai.center.enums.ReportLockStateEnum;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.MesCustomMaterialComparisonService;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.CustomSwitchEnum;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.core.exception.BaseException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import cn.com.pinai.user.enums.CrackOperationTypeEnum;
import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSONArray;
import com.mysql.cj.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.text.ParseException;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Slf4j
public abstract class AbstractReportExtPnt<T extends BaseMaterialProduceReportEntity> implements ReportExtPnt<T> {

    @Resource
    private MaterialProductRepository materialProductRepository;
    @Resource
    private ProductionOrderRepository productionOrderRepository;
    @Resource
    private ProductionOrderDetailRepository detailRepository;
    @Resource
    protected MaterialProduceReportRepository materialProduceReportRepository;
    @Resource
    private IdGenerator idGenerator;
    @Resource
    private MesCustomMaterialComparisonService customMaterialComparisonService;
    @Resource
    private CustomSwitchRepository customSwitchRepository;
    @Resource
    private ShiftsRepository shiftsRepository;
    @Resource
    private SolderPadMaterialPointRepository solderPadMaterialPointRepository;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ReportEntity report(T baseMaterialProduceReportEntity) {
        // 设置报工操作人和报工时间
        baseMaterialProduceReportEntity.setOperationUser(TokenHelper.getUserId());
        if (baseMaterialProduceReportEntity.getOperationTime() == null) {
            baseMaterialProduceReportEntity.setOperationTime(new Date());
        }
        // 获取数据
        ReportEntity reportEntity = this.initData(baseMaterialProduceReportEntity);
        // 报工前自动成功
        this.beforeReportGenerate(baseMaterialProduceReportEntity, reportEntity);
        // 报工校验
        this.check(baseMaterialProduceReportEntity, reportEntity);
        this.beforeReport(baseMaterialProduceReportEntity, reportEntity);
        boolean reportSuccess = OkNgEnum.OK.getCode().equals(baseMaterialProduceReportEntity.getResult());
        // 执行报工
        try {
            this.report(baseMaterialProduceReportEntity, reportEntity);
        } catch (BaseException e) {
            log.error("报工失败，报工数据：{}", JSONUtil.toJsonStr(reportEntity));
            this.reportError(baseMaterialProduceReportEntity, reportEntity);
            throw e;
        }
        if (reportSuccess) {
            this.reportOk(baseMaterialProduceReportEntity, reportEntity);
        } else {
            this.reportNg(baseMaterialProduceReportEntity, reportEntity);
        }
        return reportEntity;
    }

    @Override
    public Response checkReport(T baseMaterialProduceReportEntity) {
        // 设置报工操作人和报工时间
        baseMaterialProduceReportEntity.setOperationUser(TokenHelper.getUserId());
        if (baseMaterialProduceReportEntity.getOperationTime() == null) {
            baseMaterialProduceReportEntity.setOperationTime(new Date());
        }
        // 获取数据
        ReportEntity reportEntity = this.initData(baseMaterialProduceReportEntity);
        // 报工校验
        this.check(baseMaterialProduceReportEntity, reportEntity);
        return Response.OK_VOID;
    }

    public ReportEntity initData(T baseMaterialProduceReportEntity) {
        //log.info(StpUtil.getPermissionList().toString());
        // 查询订单信息
        ProductionOrderEntity productionOrder = this.getProductionOrder(baseMaterialProduceReportEntity);
        Assert.notNull(productionOrder, ReportResponseCode.ORDER_NOT_EXISTS);
        Assert.isTrue(productionOrder.getCloseStatus().equals(OrderCloseStatusEnum.NO.getStatus()), ReportResponseCode.ORDER_CLOSED, productionOrder.getOrderId());
        // 获取工序列表
        List<ProcessEntity> workProcedureList = this.getWorkProcedureList(baseMaterialProduceReportEntity, productionOrder);
        // 定位工序
        ProcessEntity currentProcedure = this.getCurrentProcedure(baseMaterialProduceReportEntity, workProcedureList);
        Assert.notNull(currentProcedure, ReportResponseCode.LOCATION_PRODUCE_FAILURE);
        // 定位设备信息
        ProcessEquipmentEntity processEquipmentEntity = this.getCurrentEquipment(baseMaterialProduceReportEntity,
                currentProcedure);
        Assert.notNull(processEquipmentEntity, ReportResponseCode.EQUIPMENT_NOT_EXISTS);
        // 获取报工的工序列表
        List<MaterialProduceReportEntity> oldReportList = materialProduceReportRepository.listByMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        // 构建参数
        return ReportEntity.builder()
                .productionOrder(productionOrder)
                .workProcedureList(workProcedureList)
                .currentProcedure(currentProcedure)
                .equipmentInfo(processEquipmentEntity)
                .oldReportList(oldReportList).build();
    }

    protected void check(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 字符串空格符校验
        this.checkSpace(baseMaterialProduceReportEntity, reportEntity);
        // 校验锁定状态
        this.checkLock(baseMaterialProduceReportEntity, reportEntity);
        // 校验重复报工
        this.checkRepeatReport(baseMaterialProduceReportEntity, reportEntity);
        // 校验之前的工序
        this.checkPreviousProduce(baseMaterialProduceReportEntity, reportEntity);
        // 其他校验
        this.otherCheck(baseMaterialProduceReportEntity, reportEntity);
        // 校验当前时间到焊接报工是否超过72小时
        this.checkTime(baseMaterialProduceReportEntity, reportEntity);
    }

    /**
     * 字符串空格符校验
     *
     * @param baseMaterialProduceReportEntity
     * @param reportEntity
     */
    public void checkSpace(T baseMaterialProduceReportEntity, ReportEntity reportEntity){
        String regex = "\\s";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(baseMaterialProduceReportEntity.getMaterialProductionCode());
        Assert.isFalse(matcher.find(), ReportResponseCode.MATERIAL_PRODUCTION_CODE_HAS_SPACE);
    }

    /**
     * 校验当前时间到首站焊接报工是否超过72小时
     *
     * @param baseMaterialProduceReportEntity
     * @param reportEntity
     */
    public void checkTime(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList().stream()
                .filter(x -> ReportTypeEnum.SOLDERING.getType().equals(x.getReportType()))
                .collect(Collectors.toList());
        CustomSwitchEntity customSwitchEntity = customSwitchRepository.getOneByCategory(CustomSwitchEnum.报工72H校验开关.getCategory());
        if (!ReportTypeEnum.SOLDERING.getType().equals(baseMaterialProduceReportEntity.getReportType()) &&
                CollectionUtil.isNotEmpty(oldReportList) &&
                ObjectUtil.isNotNull(customSwitchEntity) &&
                YesOrNotEnum.YES.getStatus().equals(customSwitchEntity.getStatus())) {

            // 获取当前时间
            Date currentTime = DateUtil.date();
            // 获取当前时间的早八点到晚八点的时间区间
            List<Date> currentShiftInterval = DateHelper.getMorningShiftInterval(currentTime);
            // 获取报工时间
            Date reportTime = oldReportList.get(0).getOperationTime();
            // 获取报工时间的早八点到晚八点的时间区间
            List<Date> reportShiftInterval = DateHelper.getMorningShiftInterval(reportTime);

            Integer hour = calculateShiftHours(reportTime, currentTime, oldReportList.get(0).getMaterialCode());

            currentTime = DateUtils.addHours(currentTime, -hour);
            long between = Math.abs(currentTime.getTime() - reportTime.getTime());
            long hours72InMs = 72 * 60 * 60 * 1000L;
            Assert.isFalse(between > hours72InMs, ReportResponseCode.REPORT_TIME_OUT);
        }
    }

    /**
     * 计算排班小时数
     *
     * @param reportTime
     * @param currentTime
     * @return
     */
    private Integer calculateShiftHours(Date reportTime, Date currentTime, String materialCode) {
        Integer hour = 0;
        List<ShiftsEntity> dateList = shiftsRepository.listByDates(DateHelper.asLocalDate(reportTime), DateHelper.asLocalDate(currentTime), "product");
        if (CollectionUtil.isNotEmpty(dateList)) {
            String[] shiftTypesArray = new String[0];
            for (ShiftsEntity shift : dateList) {
                if (StrUtil.isNotBlank(shift.getShiftType().trim()) && this.isContainsMaterialCode(materialCode, shift.getMaterialCode(), shift.getShiftType().trim())) {
                    shiftTypesArray = shift.getShiftType().split(",");
                    if (DateUtil.isSameDay(reportTime, shift.getShiftDate())) {
                        hour += calculateShiftTypeHours(shiftTypesArray);
                    }
                    if (DateUtil.isSameDay(currentTime, shift.getShiftDate())) {
                        hour += calculateShiftTypeHours(shiftTypesArray);
                    } else {
                        hour += shiftTypesArray.length * 12;
                    }
                }
            }
        }
        return hour;
    }

    private Integer calculateShiftTypeHours(String[] shiftTypesArray) {
        int hours = 0;
        for (String type : shiftTypesArray) {
            type = type.replace("\"", "");
            if ("day".equals(type)) {
                hours += 12;
            } else if ("night".equals(type)) {
                hours += 12;
            }
        }
        return hours;
    }

    // 如果包含此料号，就延长小时数
    private boolean isContainsMaterialCode(String materialCode, String materialCodes, String shiftType) {
        boolean isContains = Boolean.FALSE;
        if (StrUtil.isNotBlank(materialCodes)) {
            List<ShiftsProductMaterialEntity> oldProductMaterials = JSONArray.parseArray(materialCodes, ShiftsProductMaterialEntity.class);
            List<ShiftsProductMaterialEntity> productMaterials = oldProductMaterials.stream()
                    .filter(p -> p.getShiftType().equals(shiftType.replace("\"", "")))
                    .collect(Collectors.toList());
            if (productMaterials.size() > 0) {
                for (ShiftsProductMaterialEntity productMaterial : productMaterials) {
                    if (productMaterial.getMaterialCode().contains(materialCode)) {
                        isContains = Boolean.TRUE;
                    }
                }
            }
        }
        return isContains;
    }


    /**
     * 校验锁定状态
     */
    public void checkLock(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
       /* boolean currentProduceReported = reportEntity.getOldReportList().stream().anyMatch(item -> item.getReportLock().equals(ReportLockStateEnum.LOCKED.getState()));
        Assert.isFalse(currentProduceReported, ReportResponseCode.REPORT_IS_LOCKED);*/

        MaterialProduceReportEntity entity = reportEntity.getOldReportList().stream().filter(item -> item.getReportLock().equals(ReportLockStateEnum.LOCKED.getState())).findFirst().orElse(null);
        Assert.isNull(entity, ReportResponseCode.REPORT_IS_LOCKED_REPORT,ReportTypeEnum.getEnumByType(entity.getReportType()).getDesc());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public CancelReportEntity cancelReport(MaterialProduceReportEntity materialProduceReport) {
        // 查询产品信息
        MaterialProductEntity materialProduct = materialProductRepository.getOne(materialProduceReport.getMaterialProductionCode());
        // 查询订单信息
        ProductionOrderEntity productionOrder = productionOrderRepository.getEntityByOrderId(materialProduct.getOrderId());
        // 之前的工序列表
        List<MaterialProduceReportEntity> oldReportList =
                materialProduceReportRepository.listByMaterialProductionCode(materialProduct.getMaterialProductCode());
        // 组装参数
        CancelReportEntity cancelReportEntity = CancelReportEntity.builder()
                .reportInfo(materialProduceReport)
                .materialProduct(materialProduct)
                .productionOrderEntity(productionOrder)
                .oldReportList(oldReportList)
                .build();

        // 取消报工校验
        this.cancelReportCheck(cancelReportEntity);

        // 取消报工
        this.beforeCancelReport(cancelReportEntity);
        this.cancelReport(cancelReportEntity);
        this.afterCancelReport(cancelReportEntity);

        return cancelReportEntity;
    }

    /**
     * 校验其他内容
     */
    protected void otherCheck(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //增加复判断权限校验
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getOperationType())) {
            if (baseMaterialProduceReportEntity.getOperationType().equals(CCDOperationTypeEnum.REPEAT_JUDGMENT.getType())) {
                log.info("具有以下权限信息：" + JSONUtil.toJsonStr(StpUtil.getPermissionList()));
                StpUtil.checkPermission("DoubleCheck");
            }
        }

    }

    /**
     * 校验重复报工
     */
    protected void checkRepeatReport(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        boolean currentProduceReported = reportEntity.getOldReportList().stream()
                .anyMatch(item -> item.getProcedureCode().equals(reportEntity.getCurrentProcedure().getWorkProcessCode()));
        if (baseMaterialProduceReportEntity.getReportType().equals(ReportTypeEnum.PACK.getType())) {
            //包装工站重复报工
            MaterialProduceReportEntity oldReport = reportEntity.getOldReportList().stream().filter(item -> item.getReportType().equals(ReportTypeEnum.PACK.getType())).findFirst().orElse(null);
            // 解绑的情况不考虑
            if (oldReport != null) {
                Assert.isFalse(oldReport.getUnbindSign() != null && oldReport.getUnbindSign() && currentProduceReported, ReportResponseCode.PACK_REPORT_REPEAT, oldReport.getPackageCode());
            } else {
                Assert.isFalse(currentProduceReported, ReportResponseCode.DEFAULT_REPORT_REPEAT);
            }

        } else {
            Assert.isFalse(currentProduceReported, ReportResponseCode.DEFAULT_REPORT_REPEAT);
        }
    }

    /**
     * 校验之前的工序
     */
    protected void checkPreviousProduce(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 执行过的工序列表
        List<MaterialProduceReportEntity> oldReportList = reportEntity.getOldReportList();
        //当执行过的最后一道工序为FQC检验时，检验的时间
       /* if(oldReportList.size() > 2){
            MaterialProduceReportEntity lastData = oldReportList.get(oldReportList.size() - 1);
            if(lastData.getReportType().equals(ReportTypeEnum.APPEARANCE.getType())){
                //获取当前时间
                LocalDateTime now = LocalDateTime.now();
                LocalDateTime lastDateTime = DateHelper.asLocalDateTime(lastData.getOperationTime());
                Duration duration = Duration.between( lastDateTime,now);
                Assert.isTrue(duration.toMillis() >= 300000,ReportResponseCode.FQC_REPORT_ERROR);
            }
        }*/
        //当前执行的工序
        ProcessEntity currentProcedure = reportEntity.getCurrentProcedure();
        //循环工序列表
        for (ProcessEntity processEntity : reportEntity.getWorkProcedureList()) {
            // 非扫码报工 跳出
            if (NonScanRepostEnum.NEED_NON_SCAN_REPORT.getCode().equals(processEntity.getWorkReportNonScan())) {
                return;
            }
            // 如果是当前工序，则跳出
            if (processEntity.getWorkProcessCode().equals(currentProcedure.getWorkProcessCode())) {
                return;
            }
            // 获取当前工序的报工列表
            List<MaterialProduceReportEntity> materialProduceReportEntities = oldReportList.stream()
                    .filter(oldProduce -> processEntity.getWorkProcessCode().equals(oldProduce.getProcedureCode()))
                    .collect(Collectors.toList());
            // 判断当前工序有没有执行
            Assert.notEmpty(materialProduceReportEntities, ReportResponseCode.PREVIOUS_STEP_NOT_EXECUTED,
                    processEntity.getWorkProcessName());
            // 判断当前工序有没有OK
            boolean previousProducePassed = OkNgEnum.OK.getCode().equals(materialProduceReportEntities
                    .get(materialProduceReportEntities.size() - 1).getResult());
            Assert.isTrue(previousProducePassed, ReportResponseCode.PREVIOUS_STEP_NG,
                    processEntity.getWorkProcessName());
        }
    }

    /**
     * 查询生产订单
     */
    protected ProductionOrderEntity getProductionOrder(T materialProductEntity) {
        if (materialProductEntity == null) {
            return null;
        }
        MaterialProductEntity materialProduct = materialProductRepository.getOne(materialProductEntity.getMaterialProductionCode());
        Assert.notNull(materialProduct, ReportResponseCode.PRODUCT_NOT_EXISTS, materialProductEntity.getMaterialProductionCode());
        return productionOrderRepository.getEntityByOrderId(materialProduct.getOrderId());
    }

    /**
     * 查询工序列表
     */
    protected List<ProcessEntity> getWorkProcedureList(T baseMaterialProduceReportEntity, ProductionOrderEntity
            productionOrder) {
        return productionOrder.getProcessDetails().getProcessList();
    }

    /**
     * 获取设备信息
     */
    protected ProcessEquipmentEntity getCurrentEquipment(T baseMaterialProduceReportEntity, ProcessEntity procedure) {
        return procedure.getEquipmentList().stream()
                .filter(processEquipmentEntity -> processEquipmentEntity.getEquipmentCode().equals(baseMaterialProduceReportEntity.getEquipmentId()))
                .findFirst().orElse(null);
    }

    /**
     * 定位当前工序
     */
    protected ProcessEntity getCurrentProcedure(T
                                                        baseMaterialProduceReportEntity, List<ProcessEntity> procedures) {
        String equipmentId = baseMaterialProduceReportEntity.getEquipmentId();
        ProcessEntity processEntity = null;
        for (ProcessEntity procedure : procedures) {
            List<ProcessEquipmentEntity> equipmentList = procedure.getEquipmentList();
            if (CollectionUtil.isEmpty(equipmentList)) {
                continue;
            }
            boolean isCurrent = equipmentList.stream()
                    .anyMatch(equipment -> equipment.getEquipmentCode().equals(equipmentId));
            if (isCurrent) {
                processEntity = procedure;
                break;
            }
        }
        return processEntity;
    }

    /**
     * 报工之前操作
     */
    protected void beforeReport(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {

    }

    /**
     * 报工之前自动生成
     */
    protected void beforeReportGenerate(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {

    }

    /**
     * 报工操作
     */
    protected void report(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        MaterialProduceReportEntity materialProduceReportEntity = new MaterialProduceReportEntity();
        materialProduceReportEntity.setReportId(idGenerator.generateReportId());
        materialProduceReportEntity.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getMaterialProductionCodeAuxiliary())) {
            materialProduceReportEntity.setMaterialProductionCodeAuxiliary(baseMaterialProduceReportEntity.getMaterialProductionCodeAuxiliary());
        }
        ProductionOrderEntity productionOrder = reportEntity.getProductionOrder();
        materialProduceReportEntity.setMaterialCode(productionOrder.getMaterialCode());
        materialProduceReportEntity.setOrderId(productionOrder.getOrderId());
        materialProduceReportEntity.setEquipmentId(baseMaterialProduceReportEntity.getEquipmentId());
        materialProduceReportEntity.setEquipmentName(reportEntity.getEquipmentInfo().getEquipmentName());
        materialProduceReportEntity.setProductionLineId(reportEntity.getEquipmentInfo().getProductionLineId());
        materialProduceReportEntity.setProductionLineName(reportEntity.getEquipmentInfo().getProductionLineName());
        materialProduceReportEntity.setProcedureCode(reportEntity.getCurrentProcedure().getWorkProcessCode());
        materialProduceReportEntity.setReportType(baseMaterialProduceReportEntity.getReportType());
        materialProduceReportEntity.setReportLock(ReportLockStateEnum.NOT_LOCK.getState());
        materialProduceReportEntity.setResult(baseMaterialProduceReportEntity.getResult());
        materialProduceReportEntity.setOperationUser(baseMaterialProduceReportEntity.getOperationUser());
        materialProduceReportEntity.setOperationTime(new Date());
        materialProduceReportEntity.setExtraInfo(baseMaterialProduceReportEntity.getExtraInfo());
        materialProduceReportEntity.setNewRecord(Boolean.TRUE);
        materialProduceReportEntity.setUnbindSign(Boolean.FALSE);
        materialProduceReportEntity.setMachineTypeId(productionOrder.getMachineTypeId());
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getTcoLot())) {
            materialProduceReportEntity.setTcoLot(baseMaterialProduceReportEntity.getTcoLot());
        }
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getOperationType())) {
            materialProduceReportEntity.setOperationType(baseMaterialProduceReportEntity.getOperationType());
        }
        //添加包装箱号
        if (ObjectUtil.isNotNull(reportEntity.getPackageRecordsEntity())) {
            materialProduceReportEntity.setPackageCode(reportEntity.getPackageRecordsEntity().getPackageCode());
        }
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getErrorCode())) {
            materialProduceReportEntity.setErrorCode(baseMaterialProduceReportEntity.getErrorCode());
        }
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCreateUser())) {
            if (StringUtils.isNullOrEmpty(materialProduceReportEntity.getCreateUser())) {
                materialProduceReportEntity.setCreateUser(baseMaterialProduceReportEntity.getCreateUser());
            }
            if (StringUtils.isNullOrEmpty(materialProduceReportEntity.getOperationUser())) {
                materialProduceReportEntity.setOperationUser(baseMaterialProduceReportEntity.getCreateUser());
            }
            if (StringUtils.isNullOrEmpty(materialProduceReportEntity.getUpdateUser())) {
                materialProduceReportEntity.setUpdateUser(baseMaterialProduceReportEntity.getCreateUser());
            }
        }
        // 添加产品日期
        if (ReportTypeEnum.PACK.getType().equals(materialProduceReportEntity.getReportType())) {
            try {
                Date date = null;
                date = customMaterialComparisonService.getDateByProductionCode(materialProduceReportEntity.getMaterialProductionCode(), materialProduceReportEntity.getMaterialCode());
                if (ObjectUtil.isNotNull(date)) {
                    materialProduceReportEntity.setProductionDate(date);
                }
            } catch (ParseException e) {
                throw new RuntimeException(e);
            }
        }
        materialProduceReportRepository.add(materialProduceReportEntity);
        reportEntity.setCurrentReport(materialProduceReportEntity);
    }

    /**
     * 设备复判
     *
     * @param baseMaterialProduceReportEntity
     * @param reportEntity
     */
    protected void rejudication(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        MaterialProduceReportEntity materialProduceReportEntity = new MaterialProduceReportEntity();
        materialProduceReportEntity.setReportId(idGenerator.generateReportId());
        materialProduceReportEntity.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getMaterialProductionCodeAuxiliary())) {
            materialProduceReportEntity.setMaterialProductionCodeAuxiliary(baseMaterialProduceReportEntity.getMaterialProductionCodeAuxiliary());
        }
        ProductionOrderEntity productionOrder = reportEntity.getProductionOrder();
        materialProduceReportEntity.setMaterialCode(productionOrder.getMaterialCode());
        materialProduceReportEntity.setOrderId(productionOrder.getOrderId());
        materialProduceReportEntity.setEquipmentId(baseMaterialProduceReportEntity.getEquipmentId());
        materialProduceReportEntity.setEquipmentName(reportEntity.getEquipmentInfo().getEquipmentName());
        materialProduceReportEntity.setProductionLineId(reportEntity.getEquipmentInfo().getProductionLineId());
        materialProduceReportEntity.setProductionLineName(reportEntity.getEquipmentInfo().getProductionLineName());
        materialProduceReportEntity.setProcedureCode(reportEntity.getCurrentProcedure().getWorkProcessCode());
        materialProduceReportEntity.setReportType(ReportTypeEnum.CRACK.getType());
        materialProduceReportEntity.setReportLock(ReportLockStateEnum.NOT_LOCK.getState());
        materialProduceReportEntity.setResult(OkNgEnum.NG.getCode());
        materialProduceReportEntity.setOperationUser(baseMaterialProduceReportEntity.getOperationUser());
        materialProduceReportEntity.setOperationTime(cn.com.pinai.center.utils.DateUtil.getCurrentTimePlusRandomMinutes());
        materialProduceReportEntity.setExtraInfo(baseMaterialProduceReportEntity.getExtraInfo());
        materialProduceReportEntity.setNewRecord(Boolean.TRUE);
        materialProduceReportEntity.setUnbindSign(Boolean.FALSE);
        materialProduceReportEntity.setMachineTypeId(productionOrder.getMachineTypeId());
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getTcoLot())) {
            materialProduceReportEntity.setTcoLot(baseMaterialProduceReportEntity.getTcoLot());
        }
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getOperationType())) {
            materialProduceReportEntity.setOperationType(baseMaterialProduceReportEntity.getOperationType());
        }
        //添加包装箱号
        if (ObjectUtil.isNotNull(reportEntity.getPackageRecordsEntity())) {
            materialProduceReportEntity.setPackageCode(reportEntity.getPackageRecordsEntity().getPackageCode());
        }
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getErrorCode())) {
            materialProduceReportEntity.setErrorCode(baseMaterialProduceReportEntity.getErrorCode());
        }
        if (!StringUtils.isNullOrEmpty(baseMaterialProduceReportEntity.getCreateUser())) {
            if (StringUtils.isNullOrEmpty(materialProduceReportEntity.getCreateUser())) {
                materialProduceReportEntity.setCreateUser(baseMaterialProduceReportEntity.getCreateUser());
            }
            if (StringUtils.isNullOrEmpty(materialProduceReportEntity.getOperationUser())) {
                materialProduceReportEntity.setOperationUser(baseMaterialProduceReportEntity.getCreateUser());
            }
            if (StringUtils.isNullOrEmpty(materialProduceReportEntity.getUpdateUser())) {
                materialProduceReportEntity.setUpdateUser(baseMaterialProduceReportEntity.getCreateUser());
            }
        }
        // 添加产品日期
        materialProduceReportEntity.setOperationType(CrackOperationTypeEnum.EQUIPMENT_REPEAT_JUDGMENT.getType());
        materialProduceReportRepository.add(materialProduceReportEntity);
        reportEntity.setCurrentReport(materialProduceReportEntity);
    }

    /**
     * 增加焊盘检测报工记录
     *
     * @param baseMaterialProduceReportEntity
     * @param reportEntity
     */
    protected void addPadCheck(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //电测工序之后如果有焊盘检测工序则自动增加焊盘检测报工记录
        if (ReportTypeEnum.RESISTOR.getType().equals(baseMaterialProduceReportEntity.getReportType())) {
            //判断是否有焊盘工序
            List<ProcessEntity> list = reportEntity.getWorkProcedureList();
            if (CollectionUtil.isNotEmpty(list)) {
                ProcessEntity processEntity = list.stream().filter(processEntity1 -> "805".equals(processEntity1.getWorkProcessCode())).findFirst().orElse(null);
                if (processEntity != null) {
                    //增加焊盘检测工序报工记录
                    MaterialProduceReportEntity padEntity = new MaterialProduceReportEntity();
                    padEntity.setReportId(idGenerator.generateReportId());
                    padEntity.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
                    padEntity.setMaterialProductionCodeAuxiliary(baseMaterialProduceReportEntity.getMaterialProductionCodeAuxiliary());
                    padEntity.setMaterialCode(reportEntity.getProductionOrder().getMaterialCode());
                    padEntity.setOrderId(reportEntity.getProductionOrder().getOrderId());
                    padEntity.setEquipmentId("EC2419HP001");
                    padEntity.setEquipmentName("EC2419焊盘检验001");
                    padEntity.setProductionLineId("00018001");
                    padEntity.setProductionLineName("EC2112LINE6");
                    if (CollectionUtil.isNotEmpty(processEntity.getEquipmentList())) {
                        ProcessEquipmentEntity equipmentEntity = getRandomEquipment(processEntity.getEquipmentList());
                        if (equipmentEntity != null) {
                            padEntity.setEquipmentId(equipmentEntity.getEquipmentCode());
                            padEntity.setEquipmentName(equipmentEntity.getEquipmentName());
                            padEntity.setProductionLineId(equipmentEntity.getProductionLineId());
                            padEntity.setProductionLineName(equipmentEntity.getProductionLineName());
                        }
                    }
                    padEntity.setProcedureCode("805");
                    padEntity.setReportType(ReportTypeEnum.SOLDER_PAD.getType());
                    padEntity.setReportLock(ReportLockStateEnum.NOT_LOCK.getState());
                    padEntity.setResult(OkNgEnum.OK.getCode());
                    padEntity.setOperationUser("013272");
                    padEntity.setCreateUser("013272");
                    padEntity.setOperationTime(cn.com.pinai.center.utils.DateUtil.getCurrentTimePlusRandomMinutes());
                    padEntity.setExtraInfo("[{\"fileAddress\":\"file/EC2419HP001/2112BusBar1/汪宏斌/20241012/初判/OK/16/HBYB41012A037430A-1-20241012163837.jpg\",\"result\":1,\"serialNum\":1}]");
                    padEntity.setNewRecord(Boolean.TRUE);
                    padEntity.setUnbindSign(Boolean.FALSE);
                    padEntity.setMachineTypeId(reportEntity.getProductionOrder().getMachineTypeId());
                    materialProduceReportRepository.add(padEntity);
                    reportEntity.setCurrentReport(padEntity);

                    List<SolderPadMaterialPointDO> pointDo = solderPadMaterialPointRepository.getRandomCode();
                    for (SolderPadMaterialPointDO solderPadMaterialPointDO : pointDo) {
                        solderPadMaterialPointDO.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
                        solderPadMaterialPointDO.setResult(1);
                        solderPadMaterialPointDO.setId(null);
                    }
                    solderPadMaterialPointRepository.addBatch(pointDo);
                }
            }

        }

    }

    /**
     * 增加FQC报工记录
     *
     * @param baseMaterialProduceReportEntity
     * @param reportEntity
     */
    protected void addFQCReport(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //总检工序之后如果有FQC工序则自动增加FQC报工记录
        if (ReportTypeEnum.INSPECTION.getType().equals(baseMaterialProduceReportEntity.getReportType())) {
            //判断是否有FQC工序
            List<ProcessEntity> list = reportEntity.getWorkProcedureList();
            if (CollectionUtil.isNotEmpty(list)) {
                ProcessEntity processEntity = list.stream().filter(processEntity1 -> "1026".equals(processEntity1.getWorkProcessCode())).findFirst().orElse(null);
                if (processEntity != null) {
                    //增加FQC工序报工记录
                    MaterialProduceReportEntity fqcEntity = new MaterialProduceReportEntity();
                    fqcEntity.setReportId(idGenerator.generateReportId());
                    fqcEntity.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
                    fqcEntity.setMaterialProductionCodeAuxiliary(baseMaterialProduceReportEntity.getMaterialProductionCodeAuxiliary());
                    fqcEntity.setMaterialCode(reportEntity.getProductionOrder().getMaterialCode());
                    fqcEntity.setOrderId(reportEntity.getProductionOrder().getOrderId());
                    fqcEntity.setEquipmentId("EC2101FQC001");
                    fqcEntity.setEquipmentName("EC2101FQC001");
                    fqcEntity.setProductionLineId("00008002");
                    fqcEntity.setProductionLineName("EC2101LINE2");
                    if (CollectionUtil.isNotEmpty(processEntity.getEquipmentList())) {
                        ProcessEquipmentEntity equipmentEntity = getRandomEquipment(processEntity.getEquipmentList());
                        if (equipmentEntity != null) {
                            fqcEntity.setEquipmentId(equipmentEntity.getEquipmentCode());
                            fqcEntity.setEquipmentName(equipmentEntity.getEquipmentName());
                            fqcEntity.setProductionLineId(equipmentEntity.getProductionLineId());
                            fqcEntity.setProductionLineName(equipmentEntity.getProductionLineName());
                        }
                    }
                    fqcEntity.setProcedureCode("1026");
                    fqcEntity.setReportType(ReportTypeEnum.APPEARANCE.getType());
                    fqcEntity.setReportLock(ReportLockStateEnum.NOT_LOCK.getState());
                    fqcEntity.setResult(OkNgEnum.OK.getCode());
                    fqcEntity.setOperationUser("013272");
                    fqcEntity.setCreateUser("013272");
                    fqcEntity.setOperationTime(cn.com.pinai.center.utils.DateUtil.getCurrentTimeRandomMinutes());
                    fqcEntity.setNewRecord(Boolean.TRUE);
                    fqcEntity.setUnbindSign(Boolean.FALSE);
                    fqcEntity.setMachineTypeId(reportEntity.getProductionOrder().getMachineTypeId());
                    materialProduceReportRepository.add(fqcEntity);
                    reportEntity.setCurrentReport(fqcEntity);
                }
            }

        }

    }

    /**
     * 增加压合报工记录
     *
     * @param baseMaterialProduceReportEntity
     * @param reportEntity
     */
    protected boolean addPressFitReport(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        //电阻工序之前如果有压合报工工序则自动增加压合报工记录
        if (ReportTypeEnum.RESISTOR.getType().equals(baseMaterialProduceReportEntity.getReportType())) {
            //判断是否有高度压合工序
            List<ProcessEntity> list = reportEntity.getWorkProcedureList();
            if (CollectionUtil.isNotEmpty(list)) {
                ProcessEntity processEntity = list.stream().filter(processEntity1 -> "589".equals(processEntity1.getWorkProcessCode())).findFirst().orElse(null);
                if (processEntity != null) {
                    //增加FQC工序报工记录
                    MaterialProduceReportEntity pressEntity = new MaterialProduceReportEntity();
                    pressEntity.setReportId(idGenerator.generateReportId());
                    pressEntity.setMaterialProductionCode(baseMaterialProduceReportEntity.getMaterialProductionCode());
                    pressEntity.setMaterialProductionCodeAuxiliary(baseMaterialProduceReportEntity.getMaterialProductionCodeAuxiliary());
                    pressEntity.setMaterialCode(reportEntity.getProductionOrder().getMaterialCode());
                    pressEntity.setOrderId(reportEntity.getProductionOrder().getOrderId());
                    pressEntity.setEquipmentId("EC1907YH001");
                    pressEntity.setEquipmentName("EC1907压合001");
                    pressEntity.setProductionLineId("00001003");
                    pressEntity.setProductionLineName("EC1907LINE3");
                    if (CollectionUtil.isNotEmpty(processEntity.getEquipmentList())) {
                        ProcessEquipmentEntity equipmentEntity = getRandomEquipment(processEntity.getEquipmentList());
                        if (equipmentEntity != null) {
                            pressEntity.setEquipmentId(equipmentEntity.getEquipmentCode());
                            pressEntity.setEquipmentName(equipmentEntity.getEquipmentName());
                            pressEntity.setProductionLineId(equipmentEntity.getProductionLineId());
                            pressEntity.setProductionLineName(equipmentEntity.getProductionLineName());
                        }
                    }
                    pressEntity.setProcedureCode("589");
                    pressEntity.setReportType(ReportTypeEnum.PRESS.getType());
                    pressEntity.setReportLock(ReportLockStateEnum.NOT_LOCK.getState());
                    pressEntity.setResult(OkNgEnum.OK.getCode());
                    pressEntity.setOperationUser("015228");
                    pressEntity.setCreateUser("015228");
                    pressEntity.setOperationTime(cn.com.pinai.center.utils.DateUtil.getCurrentTimeRandomMinutesBefore());
                    pressEntity.setNewRecord(Boolean.TRUE);
                    pressEntity.setUnbindSign(Boolean.FALSE);
                    pressEntity.setMachineTypeId(reportEntity.getProductionOrder().getMachineTypeId());
                    reportEntity.setCurrentReport(pressEntity);
                    return materialProduceReportRepository.add(pressEntity);

                }
            }

        }
        return false;
    }

    /**
     * 随机获取 List<ProcessEquipmentEntity> 中的一条数据
     *
     * @param equipmentList 设备列表
     * @return 随机选取的设备实体，如果列表为空则返回 null
     */
    public static ProcessEquipmentEntity getRandomEquipment(List<ProcessEquipmentEntity> equipmentList) {
        if (equipmentList == null || equipmentList.isEmpty()) {
            return null;
        }
        // 创建随机数生成器
        Random random = ThreadLocalRandom.current();
        // 生成一个随机索引
        int randomIndex = random.nextInt(equipmentList.size());
        // 返回随机索引对应的数据
        return equipmentList.get(randomIndex);
    }

    /**
     * 报工成功
     */
    protected void reportOk(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        // 当前工单当前工序ok数量加1
        this.increOrderOkQty(baseMaterialProduceReportEntity, reportEntity);
        // 修改当前工序
        materialProductRepository.updateCurrentProduce(baseMaterialProduceReportEntity.getMaterialProductionCode(),
                reportEntity.getCurrentProcedure().getWorkProcessCode());
    }


    /**
     * 修改指定工单指定工序ok数量
     */
    protected void increOrderOkQty(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
         boolean increOrderQtyResult = detailRepository.increOkQty(reportEntity.getProductionOrder().getOrderId(),
          reportEntity.getCurrentProcedure().getWorkProcessCode(), 1);
        //Assert.isTrue(increOrderQtyResult, ReportResponseCode.ORDER_QUANTITY_COMPLETED, reportEntity.getProductionOrder().getOrderId(), reportEntity.getProductionOrder().getPlannedQuantity());
    }

    protected void decreOrderOkQty(String currentWorkProcessCode, ProductionOrderEntity order) {
        detailRepository.decreOkQty(order.getOrderId(), currentWorkProcessCode, 1);
    }

    /**
     * 报工失败
     */
    protected void reportNg(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        this.increOrderNgQty(baseMaterialProduceReportEntity, reportEntity);
        // 修改当前工序
        materialProductRepository.updateCurrentProduce(baseMaterialProduceReportEntity.getMaterialProductionCode(),
                reportEntity.getCurrentProcedure().getWorkProcessCode());
    }

    protected void increOrderNgQty(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
        detailRepository.increNgQty(reportEntity.getProductionOrder().getOrderId(), reportEntity.getCurrentProcedure().getWorkProcessCode(), 1);
    }

    protected void decreOrderNgQty(String currentWorkProcessCode, ProductionOrderEntity order) {
        detailRepository.decreNgQty(order.getOrderId(), currentWorkProcessCode, 1);
    }

    protected MaterialProduceReportEntity getLastReport
            (List<MaterialProduceReportEntity> materialProduceReportEntities, String procedureCode) {
        return materialProduceReportEntities.stream()
                .filter(oldReportEntity -> procedureCode.equals(oldReportEntity.getProcedureCode()))
                .max(Comparator.comparingLong(MaterialProduceReportEntity::getId)).orElse(null);
    }

    protected void handleRepeatReport(ReportEntity reportEntity) {
        MaterialProduceReportEntity lastReportDetail = getLastReport(reportEntity.getOldReportList(),
                reportEntity.getCurrentProcedure().getWorkProcessCode());
        if (lastReportDetail != null) {
            if (OkNgEnum.OK.getCode().equals(lastReportDetail.getResult())) {
                this.decreOrderOkQty(reportEntity.getCurrentProcedure().getWorkProcessCode(),
                        reportEntity.getProductionOrder());
            } else {
                this.decreOrderNgQty(reportEntity.getCurrentProcedure().getWorkProcessCode(),
                        reportEntity.getProductionOrder());
            }
        }
    }

    protected void reportError(T baseMaterialProduceReportEntity, ReportEntity reportEntity) {
    }

    protected void cancelReportCheck(CancelReportEntity cancelReportEntity) {

    }

    protected void beforeCancelReport(CancelReportEntity cancelReportEntity) {

    }

    protected void cancelReport(CancelReportEntity cancelReportEntity) {
        // 删除报工数据
//        materialProduceReportRepository.delete(cancelReportEntity.getReportInfo().getReportId());
        materialProduceReportRepository.deleteByMaterialProductionCode(cancelReportEntity.getReportInfo().getReportId(), cancelReportEntity.getReportInfo().getMaterialProductionCode());
    }

    protected void afterCancelReport(CancelReportEntity cancelReportEntity) {
        // 工单当前工序ok/ng数量-1
        if (OkNgEnum.OK.getCode().equals(cancelReportEntity.getReportInfo().getResult())) {
            this.decreOrderOkQty(cancelReportEntity.getReportInfo().getProcedureCode(), cancelReportEntity.getProductionOrderEntity());
        } else {
            this.decreOrderNgQty(cancelReportEntity.getReportInfo().getProcedureCode(),
                    cancelReportEntity.getProductionOrderEntity());
        }
        // 修改当前工序
        List<MaterialProduceReportEntity> oldReportList = cancelReportEntity.getOldReportList();
        if (oldReportList.size() > 1) {
            materialProductRepository.updateCurrentProduce(cancelReportEntity.getReportInfo().getMaterialProductionCode(),
                    oldReportList.get(oldReportList.size() - 1).getProcedureCode());
        } else {
            materialProductRepository.updateCurrentProduce(cancelReportEntity.getReportInfo().getMaterialProductionCode(),
                    StrUtil.EMPTY);
        }
    }

}
