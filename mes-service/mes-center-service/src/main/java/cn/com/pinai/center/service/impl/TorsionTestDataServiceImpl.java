package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.api.req.TorsionTestDataAddReq;
import cn.com.pinai.center.bean.dataobject.TTorsionTestData;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.converter.TorsionTestDataConverter;
import cn.com.pinai.center.mapper.TTorsionTestDataMapper;
import cn.com.pinai.center.repository.MaterialRepository;
import cn.com.pinai.center.repository.SizeControlRuleRepository;
import cn.com.pinai.center.repository.TorsionControlRuleRepository;
import cn.com.pinai.center.repository.TorsionTestDataRepository;
import cn.com.pinai.center.service.TorsionTestDataService;
import cn.com.pinai.center.utils.BigDecimalUtils;
import cn.com.pinai.center.utils.CalculateUtils;
import cn.com.pinai.center.utils.DateUtil;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.core.helper.TokenHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TorsionTestDataServiceImpl implements TorsionTestDataService {

    @Resource
    private TorsionTestDataRepository torsionTestDataRepository;
    @Resource
    private TorsionTestDataConverter torsionTestDataConverter;
    @Resource
    private UserFeign userFeign;
    @Resource
    private TTorsionTestDataMapper tTorsionTestDataMapper;

    @Resource
    private MaterialRepository materialRepository;

    @Resource
    private TorsionControlRuleRepository torsionControlRuleRepository;

    @Override
    public Response importSave(List<TorsionTestDataImportEntity> entities, Integer importType) {
        for (TorsionTestDataImportEntity checkEntity:entities) {
            if(ObjectUtil.isNull(checkEntity.getMaterialCode())){
                return Response.fail(BasicDataResponseCode.EXCEL_MATERIAL_CODE_NOT_EXIST);
            }
            if(ObjectUtil.isNull(checkEntity.getProduce())){
                return Response.fail(BasicDataResponseCode.EXCEL_PRODUCE_NOT_EXIST);
            }
            if(ObjectUtil.isNull(checkEntity.getStandard())){
                return Response.fail(BasicDataResponseCode.EXCEL_TORSION_STANDARD_NOT_EXIST);
            }
            if(ObjectUtil.isNull(checkEntity.getTestValue())){
                return Response.fail(BasicDataResponseCode.EXCEL_TEST_VALUE_NOT_EXIST);
            }
            if(ObjectUtil.isNull(checkEntity.getCreateTime())){
                return Response.fail(BasicDataResponseCode.EXCEL_TEST_TIME_NOT_EXIST);
            }
            if(ObjectUtil.isNull(checkEntity.getTcoDc())){
                return Response.fail(BasicDataResponseCode.EXCEL_TCO_DC_NOT_EXIST);
            }

        }
        Map<Date, Map<String, List<TorsionTestDataImportEntity>>> groupedList = entities.stream()
                .collect(Collectors.groupingBy(
                        TorsionTestDataImportEntity::getCreateTime, // 按照 测试时间 分组
                        Collectors.groupingBy(TorsionTestDataImportEntity::getStandard) // 然后按照 尺寸标准 分组
                ));
        Map<Date, Map<String, Double>> maxValues = new HashMap<>();
        Map<Date, Map<String, Double>> minValues = new HashMap<>();
        Map<Date, Map<String, Double>> sumValues = new HashMap<>();
        Map<Date, Map<String, Double>> averageValues = new HashMap<>();
        groupedList.forEach((createTime, standardMap) -> {
            // 遍历每个 createTime 下的标准分组
            standardMap.forEach((standard, entitiesList) -> {
                List<Double> testValues = new ArrayList<>();
                Map<String, Double> maxMap = new HashMap<>();
                Map<String, Double> minMap = new HashMap<>();
                Map<String, Double> sumMap = new HashMap<>();
                Map<String, Double> averageMap = new HashMap<>();
                entitiesList.forEach(entity -> {
                    testValues.add(entity.getTestValue());
                });
                Double max = Collections.max(testValues);
                maxMap.put(standard,max);
                Double min = Collections.min(testValues);
                minMap.put(standard,min);
                Double sum = testValues.stream().mapToDouble(Double::doubleValue).sum();
                sumMap.put(standard,sum);
                Double average =testValues.stream().collect(Collectors.summarizingDouble(Double::doubleValue)).getAverage();
                averageMap.put(standard,average);
                maxValues.put(createTime,maxMap);
                minValues.put(createTime,minMap);
                sumValues.put(createTime,sumMap);
                averageValues.put(createTime,averageMap);
            });
        });
        List<TorsionTestDataEntity> sizeTestDataEntities = new ArrayList<>();
        for (TorsionTestDataImportEntity entity:entities) {
            //1、验证物料编码在基础资料管理--物料管理中是否存在
            MaterialEntity materialEntity = materialRepository.getByCode(entity.getMaterialCode());
            if(ObjectUtil.isNull(materialEntity)){
                return Response.fail(BasicDataResponseCode.MATERIAL_CODE_NOT_EXIST, entity.getMaterialCode());
            }
            TorsionTestDataEntity torsionTestDataEntity = new TorsionTestDataEntity();
            //2、验证制造物料编码+制造站别+尺寸标准在品保管理--尺寸管控规则中是否存在唯一一条
            TorsionControlRuleEntity torsionControlRuleEntity = torsionControlRuleRepository.getOneByProduce(entity.getMaterialCode(), entity.getProduce(), entity.getStandard());
            if(ObjectUtil.isNotNull(torsionControlRuleEntity)){
                torsionTestDataEntity.setProduceCode(torsionControlRuleEntity.getProduceCode());
                torsionTestDataEntity.setNorms(torsionControlRuleEntity.getNorms());
                torsionTestDataEntity.setNormsUpperLimit(torsionControlRuleEntity.getNormsUpperLimit());
                torsionTestDataEntity.setNormsCore(torsionControlRuleEntity.getNormsCore());
                torsionTestDataEntity.setNormsLowerLimit(torsionControlRuleEntity.getNormsLowerLimit());
                torsionTestDataEntity.setMachineNumber(torsionControlRuleEntity.getMachineNumber());
                torsionTestDataEntity.setInspector(torsionControlRuleEntity.getInspector());
                torsionTestDataEntity.setSamplingQuantity(torsionControlRuleEntity.getSamplingQuantity());
                torsionTestDataEntity.setProductionUnit(torsionControlRuleEntity.getProductionUnit());
            }else{
                return Response.fail(BasicDataResponseCode.TORSION_CONTROL_NOT_EXIST);
            }
            torsionTestDataEntity.setMaterialCode(entity.getMaterialCode());
            torsionTestDataEntity.setProduce(entity.getProduce());
            torsionTestDataEntity.setStandard(entity.getStandard());
            torsionTestDataEntity.setTcoDc(entity.getTcoDc());
            torsionTestDataEntity.setTestValue(entity.getTestValue());
            torsionTestDataEntity.setCreateTime(entity.getCreateTime());
            torsionTestDataEntity.setMaxValue(maxValues.get(entity.getCreateTime()).get(entity.getStandard()));
            torsionTestDataEntity.setMinValue(minValues.get(entity.getCreateTime()).get(entity.getStandard()));
            torsionTestDataEntity.setSumValue(sumValues.get(entity.getCreateTime()).get(entity.getStandard()));
            torsionTestDataEntity.setAverageValue(averageValues.get(entity.getCreateTime()).get(entity.getStandard()));
            torsionTestDataEntity.setRValue(maxValues.get(entity.getCreateTime()).get(entity.getStandard())-minValues.get(entity.getCreateTime()).get(entity.getStandard()));
            torsionTestDataEntity.setCategory("尺寸");
            torsionTestDataEntity.setDateStr(entity.getCreateTime());
            torsionTestDataEntity.setTimeStr(DateUtil.convertFormat(entity.getCreateTime(), "HH:mm"));
            torsionTestDataEntity.setCreateUser(entity.getCreateUser());
            //追加：直接添加
            if (importType.equals(ImportTypeEnum.APPEND.getType())) {
                sizeTestDataEntities.add(torsionTestDataEntity);
            }
        }
        torsionTestDataRepository.addBatch(sizeTestDataEntities);
        return Response.OK_VOID;
    }

    @Override
    public boolean add(TorsionTestDataEntity torsionTestDataEntity) {
        return torsionTestDataRepository.add(torsionTestDataEntity);
    }

    @Override
    public boolean addBatch(List<TorsionTestDataEntity> entityList) {
        return torsionTestDataRepository.addBatch(entityList);
    }

    @Override
    public boolean edit(TorsionTestDataEntity torsionTestDataEntity) {
        // 校验重复
        TorsionTestDataEntity entity = torsionTestDataRepository.getOneById(torsionTestDataEntity.getId());
        torsionTestDataRepository.edit(torsionTestDataEntity);
        List<TorsionTestDataEntity> list = torsionTestDataRepository.getListByCreateTime(entity.getCreateTime());
        if (CollectionUtil.isNotEmpty(list)) {
            List<Double> testValues = list.stream().map(TorsionTestDataEntity::getTestValue).collect(Collectors.toList());
            Double max = Collections.max(testValues);
            Double min = Collections.min(testValues);
            Double sum = testValues.stream().mapToDouble(Double::doubleValue).sum();
            Double avg = testValues.stream().collect(Collectors.summarizingDouble(Double::doubleValue)).getAverage();
            Double r = max - min;
            return torsionTestDataRepository.editByCreateTime(entity.getCreateTime(), max, min, sum, avg, r);
        }
        return false;
    }

    @Override
    public boolean delete(String id) {
        return torsionTestDataRepository.delete(id);
    }

    @Override
    public PageResult<TorsionTestDataEntity> pageQuery(TorsionTestDataQueryEntity torsionTestDataQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(torsionTestDataQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), torsionTestDataQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                torsionTestDataQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<TorsionTestDataEntity> pageResult = torsionTestDataRepository.pageQuery(torsionTestDataQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public Boolean checkRepeatData(TorsionTestDataAddReq torsionTestDataAddReq) {
        // 判断班次（白班：08：00-20：00，夜班是其他时间段）
        String classes = "";
        List<Date> dateInterval = null;
        if (LocalDateTime.now().getHour() >= 8 && LocalDateTime.now().getHour() < 20) {
            classes = "白班";
            dateInterval = DateHelper.getDayShiftDateInterval();
        } else {
            classes = "夜班";
            dateInterval = DateHelper.getNightShiftDateInterval();
        }
        return torsionTestDataRepository.checkRepeatData(classes, dateInterval, torsionTestDataAddReq);
    }

    /**
     * 拉力测试数据预览
     */
    @Override
    public TestDataPreviewReturnEntity torsionPreview(QualitySizeReq qualitySize) {
        TestDataPreviewReturnEntity previewReturnEntity = new TestDataPreviewReturnEntity();
        List<TTorsionTestData> list = tTorsionTestDataMapper.exportTorsionInfo(qualitySize);
        List<TTorsionTestData> groupList = new ArrayList<>();
        Assert.isTrue(CollectionUtils.isNotEmpty(list), ReportResponseCode.DATA_NOT_EXIST);
        Map<Date, Map<String, List<TTorsionTestData>>> groupedList = list.stream().collect(Collectors.groupingBy(
                TTorsionTestData::getDateStr,
                Collectors.groupingBy(TTorsionTestData::getTimeStr)
        ));
        groupedList.forEach((dateStr, timeStrs) -> {
            timeStrs.forEach((timeStr, itemsInGroup) -> {
                groupList.add(itemsInGroup.get(0));
            });
        });
        groupList.sort(
                Comparator.comparing(TTorsionTestData::getDateStr)
                        .thenComparing(TTorsionTestData::getTimeStr)
        );
        // x值求和
        BigDecimal xSum = list.stream().map(TTorsionTestData::getAverageValue).reduce(BigDecimal.ZERO, BigDecimal::add);
        // x值平均值用于计算
        BigDecimal x = xSum.divide(BigDecimal.valueOf(list.size()), 3, BigDecimal.ROUND_HALF_UP);
        // r值求和
        BigDecimal rSum = list.stream().map(TTorsionTestData::getRValue).reduce(BigDecimal.ZERO, BigDecimal::add);
        // 取(最大-最小差值)平均值
        BigDecimal r = rSum.divide(BigDecimal.valueOf(list.size()), 3, BigDecimal.ROUND_HALF_UP);
        // uclx值
        double uclx = BigDecimalUtils.calculateUclx(x, r).setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue();
        // lclx值
        double lclx = BigDecimalUtils.calculatelclx(x, r).setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue();
        // uclr=2.115*r
        double uclr = r.multiply(BigDecimal.valueOf(2.115)).setScale(3, BigDecimal.ROUND_HALF_UP).doubleValue();
        // lclr
        double lclr = 0d;
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy/MM/dd");
        List<String> xAxisData = new ArrayList<>();
        List<Date> dates = groupList.stream().map(TTorsionTestData::getDateStr).collect(Collectors.toList());
        dates.forEach(date -> {
            xAxisData.add(formatter.format(date));
        });


        // X管制图数据填充
        List<BigDecimal> xSeriesUpperLimitData = new ArrayList<>();
        List<BigDecimal> xSeriesLowerLimitData = new ArrayList<>();
        List<BigDecimal> xSeriesAverageData = new ArrayList<>();
        TestDataPreviewEntity xPreview = new TestDataPreviewEntity();
        xPreview.setXAxisData(xAxisData);            // X轴数据
        xPreview.setYAxisMin(CalculateUtils.sub(lclx, 0.1d));  // Y轴最小值
        xPreview.setYAxisMax(CalculateUtils.add(uclx, 0.1d));  // Y轴最大值
        xPreview.setSeriesData(groupList.stream().map(TTorsionTestData::getAverageValue).collect(Collectors.toList()));               // series数据
        xSeriesUpperLimitData.addAll(Collections.nCopies(groupList.size(), BigDecimal.valueOf(uclx)));
        xPreview.setSeriesUpperLimitData(xSeriesUpperLimitData);                                                                    // series上限数据
        xSeriesLowerLimitData.addAll(Collections.nCopies(groupList.size(), BigDecimal.valueOf(lclx)));
        xPreview.setSeriesLowerLimitData(xSeriesLowerLimitData);                                                                    // series下限数据
        xSeriesAverageData.addAll(Collections.nCopies(groupList.size(), x));
        xPreview.setSeriesAverageData(xSeriesAverageData);                                                                          // series平均线数据
        previewReturnEntity.setXPreview(xPreview);

        // R管制图数据填充
        List<BigDecimal> rSeriesUpperLimitData = new ArrayList<>();
        List<BigDecimal> rSeriesLowerLimitData = new ArrayList<>();
        List<BigDecimal> rSeriesAverageData = new ArrayList<>();
        TestDataPreviewEntity rPreview = new TestDataPreviewEntity();
        rPreview.setXAxisData(xAxisData);            // X轴数据
        rPreview.setYAxisMin(lclr);  // Y轴最小值
        rPreview.setYAxisMax(CalculateUtils.add(uclr, 0.1d));  // Y轴最大值
        rPreview.setSeriesData(groupList.stream().map(TTorsionTestData::getRValue).collect(Collectors.toList()));               // series数据
        rSeriesUpperLimitData.addAll(Collections.nCopies(groupList.size(), BigDecimal.valueOf(uclr)));
        rPreview.setSeriesUpperLimitData(rSeriesUpperLimitData);      // series上限数据
        rSeriesLowerLimitData.addAll(Collections.nCopies(groupList.size(), BigDecimal.valueOf(lclr)));
        rPreview.setSeriesLowerLimitData(rSeriesLowerLimitData);      // series下限数据
        rSeriesAverageData.addAll(Collections.nCopies(groupList.size(), r));
        rPreview.setSeriesAverageData(rSeriesAverageData);     // series平均线数据
        previewReturnEntity.setRPreview(rPreview);
        return previewReturnEntity;
    }
}
