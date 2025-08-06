package cn.com.pinai.center.service.impl;

import cn.com.pinai.center.bean.api.req.QualitySizeReq;
import cn.com.pinai.center.bean.dataobject.TPullTestData;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.constant.BasicDataResponseCode;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.converter.PullTestDataConverter;
import cn.com.pinai.center.mapper.TPullTestDataMapper;
import cn.com.pinai.center.repository.MaterialRepository;
import cn.com.pinai.center.repository.PullControlRuleRepository;
import cn.com.pinai.center.repository.PullTestDataRepository;
import cn.com.pinai.center.repository.SizeControlRuleRepository;
import cn.com.pinai.center.service.PullTestDataService;
import cn.com.pinai.center.utils.BigDecimalUtils;
import cn.com.pinai.center.utils.CalculateUtils;
import cn.com.pinai.center.utils.DateUtil;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.core.helper.Assert;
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
import java.util.*;
import java.util.stream.Collectors;

@Service
public class PullTestDataServiceImpl implements PullTestDataService {

    @Resource
    private PullTestDataRepository pullTestDataRepository;
    @Resource
    private PullTestDataConverter pullTestDataConverter;
    @Resource
    private UserFeign userFeign;
    @Resource
    private TPullTestDataMapper tPullTestDataMapper;

    @Resource
    private MaterialRepository materialRepository;

    @Resource
    private PullControlRuleRepository pullControlRuleRepository;

    @Override
    public Response importSave(List<PullTestDataImportEntity> entities, Integer importType) {
        entities = entities.stream().filter(x -> ObjectUtil.isNotNull(x.getTestValue())).collect(Collectors.toList());
        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");
        for (PullTestDataImportEntity checkEntity:entities) {
            if(ObjectUtil.isNull(checkEntity.getMaterialCode())){
                return Response.fail(BasicDataResponseCode.EXCEL_MATERIAL_CODE_NOT_EXIST);
            }
            if(ObjectUtil.isNull(checkEntity.getProduce())){
                return Response.fail(BasicDataResponseCode.EXCEL_PRODUCE_NOT_EXIST);
            }
            if(ObjectUtil.isNull(checkEntity.getStandard())){
                return Response.fail(BasicDataResponseCode.EXCEL_PULL_STANDARD_NOT_EXIST);
            }
            if(ObjectUtil.isNull(checkEntity.getTestValue())){
                return Response.fail(BasicDataResponseCode.EXCEL_TEST_VALUE_NOT_EXIST);
            }
            if(ObjectUtil.isNull(checkEntity.getCreateTime())){
                return Response.fail(BasicDataResponseCode.EXCEL_TEST_TIME_NOT_EXIST);
            }
            if(ObjectUtil.isNull(checkEntity.getStandardName())){
                return Response.fail(BasicDataResponseCode.EXCEL_STANDARD_NAME_NOT_EXIST);
            }


        }
        Map<Date, Map<String, List<PullTestDataImportEntity>>> groupedList = entities.stream()
                .collect(Collectors.groupingBy(
                        PullTestDataImportEntity::getCreateTime, // 按照 测试时间 分组
                        Collectors.groupingBy(PullTestDataImportEntity::getStandard) // 然后按照 尺寸标准 分组
                ));
        Map<String, Map<String, Double>> maxValues = new HashMap<>();
        Map<String, Map<String, Double>> minValues = new HashMap<>();
        Map<String, Map<String, Double>> sumValues = new HashMap<>();
        Map<String, Map<String, Double>> averageValues = new HashMap<>();
        groupedList.forEach((createTime, standardMap) -> {
            String formattedTime = sdf.format(createTime);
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
                String flag = formattedTime + "-"+standard;
                maxValues.put(flag,maxMap);
                minValues.put(flag,minMap);
                sumValues.put(flag,sumMap);
                averageValues.put(flag,averageMap);
            });
        });
        List<PullTestDataEntity> sizeTestDataEntities = new ArrayList<>();
        for (PullTestDataImportEntity entity:entities) {
            //1、验证物料编码在基础资料管理--物料管理中是否存在
            MaterialEntity materialEntity = materialRepository.getByCode(entity.getMaterialCode());
            if(ObjectUtil.isNull(materialEntity)){
                return Response.fail(BasicDataResponseCode.MATERIAL_CODE_NOT_EXIST, entity.getMaterialCode());
            }
            PullTestDataEntity pullTestDataEntity = new PullTestDataEntity();
            //2、验证制造物料编码+制造站别+尺寸标准在品保管理--尺寸管控规则中是否存在唯一一条
            PullControlRuleEntity pullControlRuleEntity = pullControlRuleRepository.getOneByProduce(entity.getMaterialCode(), entity.getProduce(), entity.getStandard(),entity.getStandardName());
            if(ObjectUtil.isNotNull(pullControlRuleEntity)){
                pullTestDataEntity.setProduceCode(pullControlRuleEntity.getProduceCode());
                pullTestDataEntity.setNorms(pullControlRuleEntity.getNorms());
                pullTestDataEntity.setNormsUpperLimit(pullControlRuleEntity.getNormsUpperLimit());
                pullTestDataEntity.setNormsCore(pullControlRuleEntity.getNormsCore());
                pullTestDataEntity.setNormsLowerLimit(pullControlRuleEntity.getNormsLowerLimit());
                pullTestDataEntity.setMachineNumber(pullControlRuleEntity.getMachineNumber());
                pullTestDataEntity.setInspector(pullControlRuleEntity.getInspector());
                pullTestDataEntity.setSamplingQuantity(pullControlRuleEntity.getSamplingQuantity());
                pullTestDataEntity.setProductionUnit(pullControlRuleEntity.getProductionUnit());
                pullTestDataEntity.setPointNumber(pullControlRuleEntity.getPointNumber());
            }else{
                return Response.fail(BasicDataResponseCode.PULL_CONTROL_NOT_EXIST);
            }
            pullTestDataEntity.setStandardName(entity.getStandardName());
            pullTestDataEntity.setMaterialCode(entity.getMaterialCode());
            pullTestDataEntity.setProduce(entity.getProduce());
            pullTestDataEntity.setStandard(entity.getStandard());
            pullTestDataEntity.setTestValue(entity.getTestValue());
            pullTestDataEntity.setCreateTime(entity.getCreateTime());
            String time = sdf.format(entity.getCreateTime());
            String flag = time + "-"+ entity.getStandard();
            pullTestDataEntity.setMaxValue(maxValues.get(flag).get(entity.getStandard()));
            pullTestDataEntity.setMinValue(minValues.get(flag).get(entity.getStandard()));
            pullTestDataEntity.setSumValue(sumValues.get(flag).get(entity.getStandard()));
            pullTestDataEntity.setAverageValue(averageValues.get(flag).get(entity.getStandard()));
            if (maxValues.get(flag).get(entity.getStandard()) == null || minValues.get(flag).get(entity.getStandard()) == null) {
                continue;
            }
            pullTestDataEntity.setRValue(maxValues.get(flag).get(entity.getStandard())-minValues.get(flag).get(entity.getStandard()));
            pullTestDataEntity.setCategory("拉力");
            pullTestDataEntity.setDateStr(entity.getCreateTime());
            pullTestDataEntity.setTimeStr(DateUtil.convertFormat(entity.getCreateTime(), "HH:mm"));
            pullTestDataEntity.setCreateUser(entity.getCreateUser());
            //追加：直接添加
            if (importType.equals(ImportTypeEnum.APPEND.getType())) {
                sizeTestDataEntities.add(pullTestDataEntity);
            }
        }
        pullTestDataRepository.addBatch(sizeTestDataEntities);
        return Response.OK_VOID;
    }

    @Override
    public boolean add(PullTestDataEntity pullTestDataEntity) {
        return pullTestDataRepository.add(pullTestDataEntity);
    }

    @Override
    public boolean addBatch(List<PullTestDataEntity> entityList) {
        return pullTestDataRepository.addBatch(entityList);
    }

    @Override
    public boolean edit(PullTestDataEntity pullTestDataEntity) {
        // 校验重复
        PullTestDataEntity entity = pullTestDataRepository.getOneById(pullTestDataEntity.getId());
        pullTestDataRepository.edit(pullTestDataEntity);
        List<PullTestDataEntity> list = pullTestDataRepository.getListByCreateTime(entity.getCreateTime());
        if (CollectionUtil.isNotEmpty(list)) {
            List<Double> testValues = list.stream().map(PullTestDataEntity::getTestValue).collect(Collectors.toList());
            Double max = Collections.max(testValues);
            Double min = Collections.min(testValues);
            Double sum = testValues.stream().mapToDouble(Double::doubleValue).sum();
            Double avg = testValues.stream().collect(Collectors.summarizingDouble(Double::doubleValue)).getAverage();
            Double r = max - min;
            return pullTestDataRepository.editByCreateTime(entity.getCreateTime(), max, min, sum, avg, r);
        }
        return false;
    }

    @Override
    public boolean delete(String id) {
        return pullTestDataRepository.delete(id);
    }

    @Override
    public PageResult<PullTestDataEntity> pageQuery(PullTestDataQueryEntity pullTestDataQueryEntity, PageQueryEntity pageQuery) {
        //获取是否有负责人
        if (StrUtil.isNotBlank(pullTestDataQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), pullTestDataQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                pullTestDataQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
            }
        }
        PageResult<PullTestDataEntity> pageResult = pullTestDataRepository.pageQuery(pullTestDataQueryEntity, pageQuery);
        InjectRelation.inject(pageResult);
        return pageResult;
    }

    @Override
    public List<PullTestDataEntity> groupByCreateTime(String materialCode, String produceCode, String standardName) {
        return pullTestDataRepository.groupByCreateTime(materialCode, produceCode, standardName);
    }

    /**
     * 拉力测试数据预览
     */
    @Override
    public TestDataPreviewReturnEntity pullPreview(QualitySizeReq qualitySize) {
        TestDataPreviewReturnEntity previewReturnEntity = new TestDataPreviewReturnEntity();
        List<TPullTestData> list = tPullTestDataMapper.exportPullInfo(qualitySize);
        List<TPullTestData> groupList = new ArrayList<>();
        Assert.isTrue(CollectionUtils.isNotEmpty(list), ReportResponseCode.DATA_NOT_EXIST);
        Map<Date, Map<String, List<TPullTestData>>> groupedList = list.stream().collect(Collectors.groupingBy(
                TPullTestData::getDateStr,
                Collectors.groupingBy(TPullTestData::getTimeStr)
        ));
        groupedList.forEach((dateStr, timeStrs) -> {
            timeStrs.forEach((timeStr, itemsInGroup) -> {
                groupList.add(itemsInGroup.get(0));
            });
        });
        groupList.sort(
                Comparator.comparing(TPullTestData::getDateStr)
                        .thenComparing(TPullTestData::getTimeStr)
        );
        // x值求和
        BigDecimal xSum = list.stream().map(TPullTestData::getAverageValue).reduce(BigDecimal.ZERO, BigDecimal::add);
        // x值平均值用于计算
        BigDecimal x = xSum.divide(BigDecimal.valueOf(list.size()), 3, BigDecimal.ROUND_HALF_UP);
        // r值求和
        BigDecimal rSum = list.stream().map(TPullTestData::getRValue).reduce(BigDecimal.ZERO, BigDecimal::add);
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
        List<Date> dates = groupList.stream().map(TPullTestData::getDateStr).collect(Collectors.toList());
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
        xPreview.setSeriesData(groupList.stream().map(TPullTestData::getAverageValue).collect(Collectors.toList()));               // series数据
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
        rPreview.setSeriesData(groupList.stream().map(TPullTestData::getRValue).collect(Collectors.toList()));               // series数据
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
