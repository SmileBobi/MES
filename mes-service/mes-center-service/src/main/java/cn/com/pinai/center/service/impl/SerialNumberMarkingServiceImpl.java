package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.ProductionOrderCode;
import cn.com.pinai.center.constant.SerialNumberResponseCode;
import cn.com.pinai.center.enums.EncodingTypeEnum;
import cn.com.pinai.center.enums.IsEffectiveStatusEnum;
import cn.com.pinai.center.repository.*;
import cn.com.pinai.center.service.SerialNumberMarkingService;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.HandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.constant.HandleResultType;
import cn.com.pinai.core.constant.OrderTypeEnum;
import cn.com.pinai.core.exception.BusinessException;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.helper.IdGenerator;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import com.mysql.cj.util.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.time.DateUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 序列号喷码表 服务实现类
 * </p>
 *
 * @author ljzhong
 * @since 2024-01-31 17:26:41
 */
@Service
@Slf4j
public class SerialNumberMarkingServiceImpl implements SerialNumberMarkingService {

    @Resource
    private SerialNumberMarkingRepository serialNumberMarkingRepository;
    @Resource
    private SerialNumberRuleRepository serialNumberRuleRepository;

    @Resource
    private UserFeign userFeign;

    @Resource
    private IdGenerator idGenerator;

    @Resource
    private ProductionOrderRepository orderRepository;
    @Resource
    private SerialNumberMarkingConfigRepository markingConfigRepository;
    @Resource
    private ShiftsRepository shiftsRepository;


    @Override
    public List<String> marking(String orderId, Integer count) {

        // MES核对工单信息，通过后验证该工单是否存在已生成未生效的喷码
        ProductionOrderEntity orderEntity = orderRepository.getEntityByOrderId(orderId);
        Assert.notNull(orderEntity, ProductionOrderCode.ORDER_IS_NULL, orderId);

        // 查询序列号编码规则
        SerialNumberRuleEntity ruleEntity = serialNumberRuleRepository.getByMaterialCode(orderEntity.getMaterialCode());
        Assert.notNull(ruleEntity, SerialNumberResponseCode.SERIAL_NUMBER_RULE_IS_NULL, orderEntity.getMaterialCode());
        Assert.notBlank(ruleEntity.getLineClass(), SerialNumberResponseCode.SERIAL_NUMBER_RULE_LINE_CLASS_IS_NULL);
        Assert.notBlank(ruleEntity.getProductTime(), SerialNumberResponseCode.SERIAL_NUMBER_RULE_PRODUCT_TIME_IS_NULL);
        Assert.notNull(ruleEntity.getSerialNumberDigit(), SerialNumberResponseCode.SERIAL_NUMBER_RULE_SERIAL_NUMBER_DIGIT_IS_NULL, orderEntity.getMaterialCode());
        Assert.notNull(ruleEntity.getEncodingType(), SerialNumberResponseCode.SERIAL_NUMBER_RULE_ENCODING_TYPE_IS_NULL, orderEntity.getMaterialCode());

        // 查询喷码配置信息
        SerialNumberMarkingConfigEntity configEntity = markingConfigRepository.getOneByMaterialCode(orderEntity.getMaterialCode());
        Assert.notNull(configEntity, SerialNumberResponseCode.MATERIAL_CONFIG_IS_NULL, orderEntity.getMaterialCode());

        String lineClass = getLineClass(ruleEntity.getLineClass());
        List<SerialNumberMarkingEntity> serialNumberList = new ArrayList<>();

        // 每当要生成喷码记录时，验证当前订单已有的喷码记录是否小于订单计划量+放宽量，如小于，允许生成喷码。如等于，不允许生成喷码
        List<SerialNumberMarkingEntity> list = serialNumberMarkingRepository.listByOrderId(orderEntity, lineClass, ruleEntity);
        Assert.notNull(ruleEntity.getSerialNumberDigit(), SerialNumberResponseCode.RELAXATION_QUANTITY_IS_NULL, orderEntity.getOrderId());
        // 总数量
        int quantity = orderEntity.getPlannedQuantity() + orderEntity.getRelaxationQuantity();
        // 未生效数量
        int ineffectiveQuantity = list.stream().filter(item -> IsEffectiveStatusEnum.INEFFECTIVE.getStatus().equals(item.getStatus())).collect(Collectors.toList()).size();
        // 已生效数量
        int effectiveQuantity = list.stream().filter(item -> IsEffectiveStatusEnum.EFFECTIVE.getStatus().equals(item.getStatus())).collect(Collectors.toList()).size();
        // 订单计划量+放宽量大于订单实际生产量，不允许生成喷码
        Assert.isFalse(effectiveQuantity == list.size() && list.size() >= quantity, SerialNumberResponseCode.NOT_ALLOW_CODE);

        if ((effectiveQuantity + count) > quantity) {
            count = quantity - effectiveQuantity;
        }

        // 查询未生效的喷码
        List<SerialNumberMarkingEntity> inEffectiveList = serialNumberMarkingRepository.listByStatus(IsEffectiveStatusEnum.INEFFECTIVE.getStatus(), orderEntity.getMaterialCode(), orderId, lineClass, ruleEntity);
        // 如没有未生效喷码，依据喷码规则生成新码；
        // 如有判断数量是否足够,数量足够的情况下依据需求数量返回未生效喷码信息；如数量不够补生成新码与未生效喷码一并返回给喷码机软件
        if (CollectionUtil.isNotEmpty(inEffectiveList)) {
            if (inEffectiveList.size() >= count) {
                // 直接返回未生效的喷码信息
                serialNumberList = inEffectiveList.subList(0, count);
            } else {
                serialNumberList.addAll(inEffectiveList);
                // 补充的喷码信息
                List<SerialNumberMarkingEntity> addSerialNumberList = getSerialNumberList(lineClass, orderId, orderEntity, ruleEntity, count - inEffectiveList.size(), configEntity);
                serialNumberList.addAll(addSerialNumberList);
                serialNumberMarkingRepository.addList(addSerialNumberList);
            }
        } else {
            serialNumberList = getSerialNumberList(lineClass, orderId, orderEntity, ruleEntity, count, configEntity);
            serialNumberMarkingRepository.addList(serialNumberList);
        }
        return serialNumberList.stream().map(SerialNumberMarkingEntity::getFullSerialNumber).collect(Collectors.toList());
    }

    private List<SerialNumberMarkingEntity> getSerialNumberList(String lineClass, String orderId, ProductionOrderEntity orderEntity, SerialNumberRuleEntity ruleEntity, int size, SerialNumberMarkingConfigEntity configEntity) {
        List<SerialNumberMarkingEntity> serialNumberList = new ArrayList<>();
        for (int i = 1; i <= size; i++) {
            // 条码生成逻辑依据编码规则：
            String serialNumber;
            String serialNumberPrefix;
            String dateStr = getDateStrByProductTime(ruleEntity.getProductTime());
            if (EncodingTypeEnum.ONE.getType().equals(ruleEntity.getEncodingType())) {
                // 机种代码 + BusBar厂商代码 + Flex厂商代码 + TCO厂商代码 + Rev信息 + 当前日期(参照日期转换规则) + 生产线体班别(参照班别规则) + 流水号
                serialNumberPrefix = ruleEntity.getMachineTypeCode() + ruleEntity.getBusBarCode() + ruleEntity.getFlexCode() + ruleEntity.getTcoCode() + ruleEntity.getRevInformation() + dateStr + lineClass;
                // 序列号
                serialNumber = serialNumberPrefix + idGenerator.getSerialNumberMarking(orderId, orderEntity.getMaterialCode(), lineClass, serialNumberPrefix, ruleEntity.getSerialNumberDigit());
            } else if (EncodingTypeEnum.TWO.getType().equals(ruleEntity.getEncodingType())) {
                // 机种代码+Bus厂商+TCO厂商+生产日期+线体班别+流水号
                serialNumberPrefix = ruleEntity.getMachineTypeCode() + ruleEntity.getBusBarCode() + ruleEntity.getTcoCode() + dateStr + lineClass;
                serialNumber = serialNumberPrefix + idGenerator.getSerialNumberMarking(orderId, orderEntity.getMaterialCode(), lineClass, serialNumberPrefix, ruleEntity.getSerialNumberDigit());
            } else {
                // 机种代码+Bus厂商+TCO厂商+生产日期+线体班别+流水号+Rev
                serialNumberPrefix = ruleEntity.getMachineTypeCode() + ruleEntity.getBusBarCode() + ruleEntity.getTcoCode() + dateStr + lineClass + ruleEntity.getRevInformation();
                String serialNumberPrefixNew = ruleEntity.getMachineTypeCode() + ruleEntity.getBusBarCode() + ruleEntity.getTcoCode() + dateStr + lineClass;
                serialNumber = serialNumberPrefixNew + idGenerator.getSerialNumberMarking(orderId, orderEntity.getMaterialCode(), lineClass, serialNumberPrefix, ruleEntity.getSerialNumberDigit()) + ruleEntity.getRevInformation();
            }
            // 明码
            String plainCode = getPlainCode(configEntity);
            SerialNumberMarkingEntity serialNumberMarkingEntity = new SerialNumberMarkingEntity();
            serialNumberMarkingEntity.setOrderId(orderId);
            serialNumberMarkingEntity.setMaterialCode(orderEntity.getMaterialCode());
            serialNumberMarkingEntity.setProductTime(ruleEntity.getProductTime());
            serialNumberMarkingEntity.setMachineTypeCode(ruleEntity.getMachineTypeCode());
            serialNumberMarkingEntity.setBusBarCode(ruleEntity.getBusBarCode());
            serialNumberMarkingEntity.setFlexCode(ruleEntity.getFlexCode());
            serialNumberMarkingEntity.setTcoCode(ruleEntity.getTcoCode());
            serialNumberMarkingEntity.setRevInformation(ruleEntity.getRevInformation());
            serialNumberMarkingEntity.setSerialNumberDigit(ruleEntity.getSerialNumberDigit());
            serialNumberMarkingEntity.setLineClass(lineClass);
            serialNumberMarkingEntity.setSerialNumber(serialNumber);
            serialNumberMarkingEntity.setPlainCode(plainCode);
            serialNumberMarkingEntity.setTimeStamp(System.currentTimeMillis());
            serialNumberList.add(serialNumberMarkingEntity);
        }
        return serialNumberList;
    }

    /**
     * 获取明码
     * 类别：1--一行明码(固定英文+年月日) YKZN230715;
     * 2--两行明码(固定英文;年月日) YKZN;230715
     * 3--两行明码(YB+年;月日)     YB2;0217
     *
     * @param configEntity
     * @return
     */
    private String getPlainCode(SerialNumberMarkingConfigEntity configEntity) {
        String dateStr = getDateStrByProductTime(configEntity.getProductTime()); // 进行格式化
        String plainCode = "";
        if ("1".equals(configEntity.getCategory())) {
            // 一行明码(固定英文+年月日) YKZN230715;
            plainCode = configEntity.getPlainCodePre() + dateStr + ";";
        } else if ("2".equals(configEntity.getCategory())) {
            // 两行明码(固定英文;年月日) YKZN;230715
            plainCode = configEntity.getPlainCodePre() + ";" + dateStr;
        } else {
            // 两行明码(YB+年;月日)     YB2;0217
            plainCode = configEntity.getPlainCodePre() + dateStr.substring(0, 1) + ";" + dateStr.substring(1, dateStr.length());
        }
        return plainCode;
    }

    /**
     * 日期转换
     * 生产日期(类型有yyMMdd、yMMdd、ywwd)
     *
     * @param format
     * @return
     */
    private String getDateStrByProductTime(String format) {
        Date date = new Date(); // 获取当前时间

        // 判断是否是排班
        ShiftsEntity entity = shiftsRepository.findByDate(DateHelper.asLocalDate(date), "marking");
        boolean flag = true;
        while (flag) {
            if (ObjectUtil.isNotNull(entity) && !StringUtils.isNullOrEmpty(entity.getShiftType())) {
                // 将date往前减一天，每有一个白班或者夜班就往前推一天
                date = DateUtils.addDays(date, -1);
                entity = shiftsRepository.findByDate(DateHelper.asLocalDate(date), "marking");
                if(StringUtils.isNullOrEmpty(entity.getShiftType())){
                    flag = false;
                }
            }else {
                flag = false;
            }
        }

        SimpleDateFormat sdf = new SimpleDateFormat(format); // 设置日期格式
        String formattedDate = sdf.format(date); // 进行格式化
        if ("yyMMdd".equals(format)) {
            return formattedDate;
        } else if ("yMMdd".equals(format)) {
            return formattedDate.substring(3, formattedDate.length());
        } else {
            String year = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
            //一周第一天是否为星期天
            boolean isFirstSunday = (Calendar.getInstance().getFirstDayOfWeek() == Calendar.SUNDAY);
            //获取周几
            int weekDay = Calendar.getInstance().get(Calendar.DAY_OF_WEEK);
            //若一周第一天为星期天
            if (isFirstSunday) {
                weekDay = weekDay - 1;
                if (weekDay == 0) {
                    weekDay = 7;
                }
            }
            return year.substring(3, 4) + String.format("%02d", Calendar.getInstance().get(Calendar.WEEK_OF_YEAR)) + weekDay;
        }
    }

    /**
     * 序列号编码规则中，
     * 班别为1#时，当前时间为白班的（早8到晚8之间），对应字符为A;夜班(晚8到第二天早8)为B；
     * 班别为2#时，当前时间为白班的（早8到晚8之间），对应字符为C;夜班(晚8到第二天早8)为D；
     *
     * @param lineClass
     * @return
     */
    private String getLineClass(String lineClass) {
        if ("1#".equals(lineClass)) {
            return (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) ? "A" : "B";
        } else {
            return (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) ? "C" : "D";
        }
    }

    @Override
    public PageResult<SerialNumberMarkingEntity> pageQuery(SerialNumberMarkingQueryEntity
                                                                   serialNumberMarkingQueryEntity, PageQueryEntity
                                                                   pageQueryEntity) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(serialNumberMarkingQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), serialNumberMarkingQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                serialNumberMarkingQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            } else {
                List<String> isNotExist = new ArrayList();
                isNotExist.add("0000000");
                serialNumberMarkingQueryEntity.setUserIds(isNotExist);
            }
        }
        PageResult<SerialNumberMarkingEntity> pageResult = serialNumberMarkingRepository.pageQuery(serialNumberMarkingQueryEntity, pageQueryEntity);
        for (SerialNumberMarkingEntity markingEntity : pageResult.getData()) {
            markingEntity.setStatusDesc(IsEffectiveStatusEnum.getEnumByType(markingEntity.getStatus()).getDesc());
        }
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public void delete(Integer id) {
        serialNumberMarkingRepository.delete(id);
    }

    @Override
    public List<SerialNumberMarkingEntity> listQuery(SerialNumberMarkingQueryEntity
                                                             serialNumberMarkingQueryEntity, PageQueryEntity pageQueryEntity) {
        if (StrUtil.isNotBlank(serialNumberMarkingQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), serialNumberMarkingQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                serialNumberMarkingQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        List<SerialNumberMarkingEntity> data = serialNumberMarkingRepository.list(serialNumberMarkingQueryEntity);
        for (SerialNumberMarkingEntity markingEntity : data) {
            markingEntity.setStatusDesc(IsEffectiveStatusEnum.getEnumByType(markingEntity.getStatus()).getDesc());
        }
        InjectRelation.inject(data);
        return data;
    }

    @Override
    public boolean updateStatus(List<String> serialNumberList) {
        return serialNumberMarkingRepository.updateStatus(serialNumberList);
    }

    @Override
    public BatchHandleEntity handler(List<String> codes) {
        BatchHandleEntity batchHandleEntity = new BatchHandleEntity(null, codes.size());
        for (String code : codes) {
            HandleEntity entity = new HandleEntity(code);
            try {
                SerialNumberMarkingEntity markingEntity = serialNumberMarkingRepository.getOneBySerialNumber(code);
                Assert.notNull(markingEntity, SerialNumberResponseCode.MARKING_RECORD_IS_NULL, code);
                Assert.isFalse(markingEntity.getStatus().equals(IsEffectiveStatusEnum.INEFFECTIVE.getStatus()), SerialNumberResponseCode.MARKING_RECORD_INEFFECTIVE, code);
                ProductionOrderEntity orderEntity = orderRepository.getEntityByOrderId(markingEntity.getOrderId());
                Assert.notNull(orderEntity, ProductionOrderCode.ORDER_IS_NULL, markingEntity.getOrderId());
                Assert.isFalse(orderEntity.getOrderType().equals(OrderTypeEnum.NPI.getStatus()), SerialNumberResponseCode.EXPIRE_RESPRAY_NPI_FAIL, code);
                serialNumberMarkingRepository.updateStatusBySerialNumber(code);
                Integer successCount = batchHandleEntity.getSuccessCount();
                batchHandleEntity.setSuccessCount(++successCount);
                entity.setResult(HandleResultType.SUCCESS);
                entity.setMessage(String.format(SerialNumberResponseCode.EXPIRE_RESPRAY_SUCCESS.getMessage(), code));
                entity.setOperation("失效重喷：" + code);
            } catch (BusinessException exception) {
                Integer failCount = batchHandleEntity.getFailCount();
                batchHandleEntity.setFailCount(++failCount);
                entity.setMessage(HandleResultType.FAIL);
                entity.setMessage(exception.getMessage());
                entity.setOperation("失效重喷：" + code);
            } finally {
                batchHandleEntity.getResultInfo().add(entity);
            }
        }
        return batchHandleEntity;
    }
}
