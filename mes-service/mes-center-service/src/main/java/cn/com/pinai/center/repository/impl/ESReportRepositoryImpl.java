package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.api.req.DownTimeReq;
import cn.com.pinai.center.bean.api.req.YieldTrendQueryReq;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.center.bean.es.MaterialProduceReportEs;
import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportTypeEnum;
import cn.com.pinai.center.converter.ESReportConverter;
import cn.com.pinai.center.converter.MaterialProduceReportConverter;
import cn.com.pinai.center.repository.ESReportRepository;
import cn.com.pinai.center.repository.WorkProcedureRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.aggregations.bucket.terms.TermsAggregationBuilder;
import org.elasticsearch.search.sort.FieldSortBuilder;
import org.elasticsearch.search.sort.SortBuilder;
import org.elasticsearch.search.sort.SortBuilders;
import org.elasticsearch.search.sort.SortOrder;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.core.ElasticsearchRestTemplate;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.NativeSearchQuery;
import org.springframework.data.elasticsearch.core.query.NativeSearchQueryBuilder;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Collectors;

import static org.elasticsearch.index.query.QueryBuilders.*;

/**
 * <p>
 * 日志表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-01-19 21:02:32
 */
@Repository
public class ESReportRepositoryImpl implements ESReportRepository {

    @Resource
    private ESReportConverter esReportConverter;
    @Resource
    private ElasticsearchRestTemplate elasticsearchRestTemplate;
    @Resource
    private UserFeign userFeign;
    @Resource
    private MaterialProduceReportConverter materialProduceReportConverter;
    @Resource
    private WorkProcedureRepository workProcedureRepository;


    @Override
    public PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity pageQueryEntity) {
        boolean isNewRecord = false;
        if(materialProduceReportQueryEntity.getNewRecord() == 1){
            isNewRecord = true;
        }
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, isNewRecord, false, Boolean.FALSE);
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.DESC);
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of((int) pageQueryEntity.getPageIndex() - 1, (int) pageQueryEntity.getPageSize()))
                .withSort(sortBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        PageResult<MaterialProduceReportEntity> tPageResult = new PageResult<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize(),
                searchHits.getTotalHits(), searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList()));
        InjectRelation.inject(tPageResult);
        return tPageResult;
    }

    @Override
    public List<MaterialProduceReportEntity> queryList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, Boolean limitNum, Boolean isNewRecord, Boolean isUnbindSign) {
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, isNewRecord, isUnbindSign, Boolean.FALSE);
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.DESC);
        Query query = null;
        if (limitNum) {
            query = new NativeSearchQueryBuilder()
                    .withQuery(queryBuilder)
                    .withPageable(PageRequest.of(0, 500000))
                    .withSort(sortBuilder)
                    .build();
        } else {
            query = new NativeSearchQueryBuilder()
                    .withQuery(queryBuilder)
                    .withSort(sortBuilder)
                    .build();
        }
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<MaterialProduceReportEntity> queryListByPackageCode(String packageCode, Boolean limitNum, Boolean isNewRecord, Boolean isUnbindSign) {
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setPackageCode(packageCode);
        materialProduceReportQueryEntity.setReportType( ReportTypeEnum.PACK.getType());
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, isNewRecord, isUnbindSign, Boolean.FALSE);
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.DESC);
        Query query = null;
        if (limitNum) {
            query = new NativeSearchQueryBuilder()
                    .withQuery(queryBuilder)
                    .withPageable(PageRequest.of(0, 500000))
                    .withSort(sortBuilder)
                    .build();
        } else {
            query = new NativeSearchQueryBuilder()
                    .withQuery(queryBuilder)
                    .withSort(sortBuilder)
                    .build();
        }
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<MaterialProduceReportEntity> queryResList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, Boolean limitNum, Boolean isNewRecord, Boolean isUnbindSign) {
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, isNewRecord, isUnbindSign, Boolean.FALSE);
        if(!isNewRecord){
            queryBuilder = queryBuilder.must(matchQuery("new_record", 0));
        }
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.DESC);
        Query query = null;
        if (limitNum) {
            query = new NativeSearchQueryBuilder()
                    .withQuery(queryBuilder)
                    .withPageable(PageRequest.of(0, 500000))
                    .withSort(sortBuilder)
                    .build();
        } else {
            query = new NativeSearchQueryBuilder()
                    .withQuery(queryBuilder)
                    .withSort(sortBuilder)
                    .build();
        }
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<MaterialProduceReportEntity> queryExportList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, int pageIndex, int pageSize) {
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE);
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.DESC);
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of(pageIndex, pageSize))
                .withSort(sortBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        InjectRelation.inject(entitys);
        return entitys;
    }

    @Override
    public MaterialProduceReportEntity getOne(MaterialProduceReportQueryEntity materialProduceReportQueryEntity) {
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, true, true, Boolean.FALSE);
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.DESC);
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of((int) 0, (int) 1))
                .withSort(sortBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys.isEmpty() ? null : entitys.get(0);
    }

    @Override
    public MaterialProduceReportEntity getOldOne(MaterialProduceReportQueryEntity materialProduceReportQueryEntity) {
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, false, true, Boolean.FALSE);
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.DESC);
        if(materialProduceReportQueryEntity.getNewRecord()!=null){
            queryBuilder.must(matchQuery("new_record", materialProduceReportQueryEntity.getNewRecord()));
        }
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of((int) 0, (int) 1))
                .withSort(sortBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys.isEmpty() ? null : entitys.get(0);
    }

    @Override
    public MaterialProduceReportEntity getOneBySort(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, String field, String sort) {
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, true, true, Boolean.FALSE);
        SortBuilder<FieldSortBuilder> sortBuilder = null;
        if ("desc".equals(sort)) {
            sortBuilder = SortBuilders.fieldSort(field).order(SortOrder.DESC);
        } else {
            sortBuilder = SortBuilders.fieldSort(field).order(SortOrder.ASC);
        }
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of((int) 0, (int) 1))
                .withSort(sortBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys.isEmpty() ? null : entitys.get(0);
    }

    @Override
    public Long selectCountByMachIneTypeId(DownTimeReq downTimeReq) {
        BoolQueryBuilder queryBuilder = boolQuery();
        queryBuilder.must(termQuery("machine_type_id", downTimeReq.getMachineTypeId()));
        queryBuilder.must(termQuery("report_type", ReportTypeEnum.PACK.getType()));
        queryBuilder.must(rangeQuery("operation_time")
                .gte(downTimeReq.getStartTime())
                .lte(downTimeReq.getEndTime()));
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .build();
        query.setTrackTotalHits(true);
        return elasticsearchRestTemplate.count(query, MaterialProduceReportEs.class);
    }

    @Override
    public List<MaterialProduceReportEntity> selectListByMachIneTypeId(DownTimeReq downTimeReq) {
        BoolQueryBuilder queryBuilder = boolQuery();
        queryBuilder.must(termQuery("machine_type_id", downTimeReq.getMachineTypeId()));
        queryBuilder.must(termQuery("report_type", ReportTypeEnum.PACK.getType()));
        queryBuilder.must(rangeQuery("operation_time")
                .gte(downTimeReq.getStartTime())
                .lte(downTimeReq.getEndTime()));
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<MaterialProduceReportEntity> selectNgCountByMachIneTypeId(DownTimeReq downTimeReq) {
        BoolQueryBuilder queryBuilder = boolQuery();
        queryBuilder.must(termQuery("machine_type_id", downTimeReq.getMachineTypeId()));
        queryBuilder.must(termQuery("result", OkNgEnum.NG.getCode()));
        queryBuilder.must(rangeQuery("operation_time")
                .gte(downTimeReq.getStartTime())
                .lte(downTimeReq.getEndTime()));
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of((int) 0, (int) 200000))
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    public BoolQueryBuilder getQueryBuilder(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, boolean isNewRecord, boolean isUnbindSign, boolean isDeleted) {
        BoolQueryBuilder queryBuilder = boolQuery();
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getReportId())) {
            queryBuilder = queryBuilder.must(termQuery("report_id",
                    materialProduceReportQueryEntity.getReportId()));
        }

        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getReportType())) {
            queryBuilder = queryBuilder.must(termQuery("report_type",
                    materialProduceReportQueryEntity.getReportType()));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getOperationType())) {
            queryBuilder = queryBuilder.must(termQuery("operation_type",
                    materialProduceReportQueryEntity.getOperationType()));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getOrderId())) {
            queryBuilder = queryBuilder.must(wildcardQuery("order_id",
                    "*" + materialProduceReportQueryEntity.getOrderId() + "*"));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getMaterialProductionCode())) {
            queryBuilder = queryBuilder.must(wildcardQuery("material_production_code", "*" + materialProduceReportQueryEntity.getMaterialProductionCode() + "*"));
        }
        if (materialProduceReportQueryEntity.getReportLock() != null) {
            queryBuilder = queryBuilder.must(termQuery("report_lock", materialProduceReportQueryEntity.getReportLock()));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getMachineTypeId())) {
            queryBuilder = queryBuilder.must(termQuery("machine_type_id", materialProduceReportQueryEntity.getMachineTypeId()));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getEquipmentId())) {
            queryBuilder = queryBuilder.must(termQuery("equipment_id", materialProduceReportQueryEntity.getEquipmentId()));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getExtraInfo())) {
            queryBuilder = queryBuilder.must(wildcardQuery("extra_info", "*" + materialProduceReportQueryEntity.getExtraInfo() + "*"));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getErrorCode())) {
            queryBuilder = queryBuilder.must(wildcardQuery("error_code", "*" + materialProduceReportQueryEntity.getErrorCode() + "*"));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getMaterialCode())) {
            queryBuilder = queryBuilder.must(wildcardQuery("material_code", "*" + materialProduceReportQueryEntity.getMaterialCode() + "*"));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getPackageCode())) {
            queryBuilder = queryBuilder.must(wildcardQuery("package_code", "*" + materialProduceReportQueryEntity.getPackageCode() + "*"));
        }
        if (materialProduceReportQueryEntity.getResult() != null) {
            queryBuilder = queryBuilder.must(termQuery("result", materialProduceReportQueryEntity.getResult()));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getProcedureCode())) {
            queryBuilder = queryBuilder.must(termQuery("procedure_code", materialProduceReportQueryEntity.getProcedureCode()));
        }
        if (CollectionUtil.isNotEmpty(materialProduceReportQueryEntity.getOperationTimeInterval())) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            try {
                if (materialProduceReportQueryEntity.getOperationTimeInterval().size() == 2) {
                    queryBuilder = queryBuilder.must(rangeQuery("operation_time")
                            .gte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getOperationTimeInterval().get(0).getTime())))
                            .lte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getOperationTimeInterval().get(1).getTime()))));
                } else {
                    queryBuilder = queryBuilder.must(rangeQuery("operation_time")
                            .gte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getOperationTimeInterval().get(0).getTime()))));
                }

            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        if (CollectionUtil.isNotEmpty(materialProduceReportQueryEntity.getUpdateTimeInterval())) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            try {
                if (materialProduceReportQueryEntity.getUpdateTimeInterval().size() == 2) {
                    queryBuilder = queryBuilder.must(rangeQuery("update_time")
                            .gte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getUpdateTimeInterval().get(0).getTime())))
                            .lte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getUpdateTimeInterval().get(1).getTime()))));
                } else {
                    queryBuilder = queryBuilder.must(rangeQuery("update_time")
                            .gte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getUpdateTimeInterval().get(0).getTime()))));
                }

            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        if (CollectionUtil.isNotEmpty(materialProduceReportQueryEntity.getProductionDateInterval())) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            try {
                if (materialProduceReportQueryEntity.getProductionDateInterval().size() == 2) {
                    queryBuilder = queryBuilder.must(rangeQuery("production_date")
                            .gte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getProductionDateInterval().get(0).getTime())))
                            .lte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getProductionDateInterval().get(1).getTime()))));
                } else {
                    queryBuilder = queryBuilder.must(rangeQuery("production_date")
                            .gte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getProductionDateInterval().get(0).getTime()))));
                }

            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        //获取是否有负责人
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getCreateNickname())) {
            List<UserOutInfo> infoList = FeignExecutor.executeForList(nickname -> userFeign.getUserListByNickname(nickname), materialProduceReportQueryEntity.getCreateNickname());
            if (CollectionUtil.isNotEmpty(infoList)) {
                materialProduceReportQueryEntity.setUserIds(infoList.stream().map(UserOutInfo::getUserId).collect(Collectors.toList()));
                queryBuilder = queryBuilder.must(termsQuery("operation_user", materialProduceReportQueryEntity.getUserIds()));
            }
        }

        if (isNewRecord) {
            queryBuilder = queryBuilder.must(matchQuery("new_record", 1));
        }

        if (isUnbindSign) {
            queryBuilder = queryBuilder.must(matchQuery("unbind_sign", 0));
        }

        if (!isDeleted) {
            queryBuilder = queryBuilder.mustNot(existsQuery("deleted"));
        }

        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getProductionLineId())) {
            queryBuilder = queryBuilder.must(wildcardQuery("production_line_id", "*" + materialProduceReportQueryEntity.getProductionLineId() + "*"));
        }

        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getTcoLot())) {
            queryBuilder = queryBuilder.must(matchPhraseQuery("tco_lot", materialProduceReportQueryEntity.getTcoLot()));

        }

        return queryBuilder;
    }

    @Override
    public Long selectCount(MaterialProduceReportQueryEntity materialProduceReportQueryEntity) {
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, true, true, Boolean.FALSE);
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .build();
        query.setTrackTotalHits(true);
        return elasticsearchRestTemplate.count(query, MaterialProduceReportEs.class);
    }

    @Override
    public Long selectReportCount(MaterialProduceReportQueryEntity materialProduceReportQueryEntity) {
        Boolean isNewRecord = false;
        if(materialProduceReportQueryEntity.getNewRecord()!=null&&materialProduceReportQueryEntity.getNewRecord()==1){
            isNewRecord = true;
        }
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, isNewRecord, true, Boolean.FALSE);
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .build();
        query.setTrackTotalHits(true);
        return elasticsearchRestTemplate.count(query, MaterialProduceReportEs.class);
    }

    @Override
    public Long selectResCount(MaterialProduceReportQueryEntity materialProduceReportQueryEntity) {
        Boolean isNewRecord = false;
        if(materialProduceReportQueryEntity.getNewRecord()!=null&&materialProduceReportQueryEntity.getNewRecord()==1){
            isNewRecord = true;
        }
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, isNewRecord, true, Boolean.FALSE);
        queryBuilder.must(matchQuery("new_record", 0));
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .build();
        query.setTrackTotalHits(true);
        return elasticsearchRestTemplate.count(query, MaterialProduceReportEs.class);
    }

    @Override
    public ReportCensusEntity getReportCensus(ReportCensusQueryEntity entity) {
        ReportCensusEntity reportCensus = new ReportCensusEntity();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.censusEntityToQueryEntity(entity);
        List<Date> operationTimeInterval = new ArrayList<>();
        if (entity.getStartTime() != null) {
            operationTimeInterval.add(DateHelper.asDate(entity.getStartTime()));
        }
        if (entity.getEndTime() != null) {
            operationTimeInterval.add(DateHelper.asDate(entity.getEndTime()));
        }
        materialProduceReportQueryEntity.setOperationTimeInterval(operationTimeInterval);

        //查询OK数量
        materialProduceReportQueryEntity.setResult(1);
        BoolQueryBuilder queryOkBuilder = getQueryBuilder(materialProduceReportQueryEntity, true, true, Boolean.FALSE);
        Query queryOk = new NativeSearchQueryBuilder()
                .withQuery(queryOkBuilder)
                .build();
        queryOk.setTrackTotalHits(true);
        long okNum = elasticsearchRestTemplate.count(queryOk, MaterialProduceReportEs.class);

        //查询NG数量
        materialProduceReportQueryEntity.setResult(0);
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, true, true, Boolean.FALSE);
        Query queryNg = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .build();
        queryNg.setTrackTotalHits(true);
        long ngNum = elasticsearchRestTemplate.count(queryNg, MaterialProduceReportEs.class);
        reportCensus.setTotal((int) okNum + (int) ngNum);
        reportCensus.setOkNum((int) okNum);
        reportCensus.setNgNum((int) ngNum);
        return reportCensus;
    }

    @Override
    public List<MaterialProduceReportEntity> getReportData(ReportCensusQueryEntity entity, boolean result) {
        ReportCensusEntity reportCensus = new ReportCensusEntity();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = materialProduceReportConverter.censusEntityToQueryEntity(entity);
        List<Date> operationTimeInterval = new ArrayList<>();
        if (entity.getStartTime() != null) {
            operationTimeInterval.add(DateHelper.asDate(entity.getStartTime()));
        }
        if (entity.getEndTime() != null) {
            operationTimeInterval.add(DateHelper.asDate(entity.getEndTime()));
        }
        materialProduceReportQueryEntity.setOperationTimeInterval(operationTimeInterval);

        //查询数量 true->ok false->ng
        materialProduceReportQueryEntity.setResult(result ? 1 : 0);
        BoolQueryBuilder queryOkBuilder = getQueryBuilder(materialProduceReportQueryEntity, true, true, Boolean.FALSE);
        Query queryOk = new NativeSearchQueryBuilder()
                .withQuery(queryOkBuilder)
                .build();
        queryOk.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(queryOk, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<ErrorCensusEntity> getErrorCensus(ProductionErrorCensusEntity params) {
        List<ErrorCensusEntity> infos = new ArrayList<>();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        List<Date> operationTimeInterval = new ArrayList<>();
        if (params.getStartTime() != null) {
            operationTimeInterval.add(DateHelper.asDate(params.getStartTime()));
        }
        if (params.getEndTime() != null) {
            operationTimeInterval.add(DateHelper.asDate(params.getEndTime()));
        }
        materialProduceReportQueryEntity.setMachineTypeId(params.getMachineTypeId());
        materialProduceReportQueryEntity.setOperationTimeInterval(operationTimeInterval);
        materialProduceReportQueryEntity.setResult(0);
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, true, true, Boolean.FALSE);

        TermsAggregationBuilder agg = AggregationBuilders.terms("error_code_group").field("error_code");
        NativeSearchQuery build = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .addAggregation(agg)
                .build();
        build.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(build, MaterialProduceReportEs.class);
        Terms bookType = searchHits.getAggregations().get("error_code_group");
        List<? extends Terms.Bucket> buckets = bookType.getBuckets();
        buckets.forEach(item -> {
            ErrorCensusEntity info = new ErrorCensusEntity();
            info.setErrorCode(item.getKeyAsString());
            info.setNum((int) item.getDocCount());
            infos.add(info);
        });
        return infos;
    }

    @Override
    public List<MaterialProduceReportEntity> getMaterialDate(String boxNumber) {
        MaterialProduceReportQueryEntity queryEntity = new MaterialProduceReportQueryEntity();
        queryEntity.setPackageCode(boxNumber);
        List<MaterialProduceReportEntity> entities = queryList(queryEntity, Boolean.FALSE, Boolean.FALSE, Boolean.TRUE);
        List<String> materialProductionCodes = entities.stream().map(MaterialProduceReportEntity::getMaterialProductionCode).collect(Collectors.toList());
        LinkedHashSet<String> codes = new LinkedHashSet<>();
        materialProductionCodes.parallelStream().forEach(item -> {
            if ("YK1".equals(item.substring(0, 2))) {
                codes.add(item.substring(1, 7));
            } else if ("PYK".equals(item.substring(0, 2))) {
                codes.add(item.substring(0, 11));
            } else {
                codes.add(item.substring(0, 8));
            }
        });
        List<MaterialProduceReportEntity> reportEntities = new ArrayList<>();
        codes.parallelStream().forEach(item -> {
            MaterialProduceReportEntity materialProduceReportEntity = new MaterialProduceReportEntity();
            materialProduceReportEntity.setMaterialProductionCode(item);
            reportEntities.add(materialProduceReportEntity);
        });
        return reportEntities;
    }

    /**
     * 根据产品序列号、报工类型、自定义字段和自定义字段值来查询list
     *
     * @param entityList 产品序列号list
     * @param reportType 报工类型
     * @param fieldName  自定义字段
     * @param fieldValue 自定义字段值
     * @return
     */
    @Override
    public List<MaterialProduceReportEntity> getListByProductionCodeAndReportType(List<String> entityList, String reportType, String fieldName, String fieldValue) {
        BoolQueryBuilder queryBuilder = boolQuery();
        queryBuilder.must(termsQuery("material_production_code", entityList));
        queryBuilder.must(termQuery("report_type", reportType));
        queryBuilder.must(termQuery("new_record", 1));
        queryBuilder.must(termQuery(fieldName, fieldValue));
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<MaterialProduceReportEntity> getListByProcedureCode(String procedureCode) {
        BoolQueryBuilder queryBuilder = boolQuery();
        queryBuilder.must(termQuery("procedure_code", procedureCode));
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<MaterialProduceReportEntity> getListByProcedureCodes(List<String> workProcedures, MaterialProduceReportQueryEntity materialProduceReportQueryEntity,Boolean isNewRecord) {
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, isNewRecord, Boolean.FALSE, Boolean.FALSE);
        if(materialProduceReportQueryEntity.getNewRecord()!=null&&materialProduceReportQueryEntity.getNewRecord()==0){
            queryBuilder.must(matchQuery("new_record", 0));
        }
        queryBuilder.must(QueryBuilders.termsQuery("procedure_code", workProcedures));
        if (CollectionUtil.isNotEmpty(materialProduceReportQueryEntity.getOperationTimeInterval())) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            try {
                if (materialProduceReportQueryEntity.getOperationTimeInterval().size() == 2) {
                    queryBuilder = queryBuilder.must(rangeQuery("operation_time")
                            .gte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getOperationTimeInterval().get(0).getTime())))
                            .lte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getOperationTimeInterval().get(1).getTime()))));
                } else {
                    queryBuilder = queryBuilder.must(rangeQuery("operation_time")
                            .gte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getOperationTimeInterval().get(0).getTime()))));
                }

            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<MaterialProduceReportEntity> queryPageList(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, int pageIndex, int pageSize, Boolean isNewRecord) {
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, isNewRecord, Boolean.FALSE, Boolean.FALSE);
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.DESC);
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of(pageIndex, pageSize))
                .withSort(sortBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<MaterialProduceReportEntity> listDeleted(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, Boolean isNewRecord, Boolean isUnbindSign, Boolean isDeleted) {
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, isNewRecord, isUnbindSign, isDeleted);
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.ASC);
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withSort(sortBuilder)
                .build();
        query.setTrackTotalHits(true);
        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    /**
     * 根据序列号批量查询报工记录
     * @param reportDataList
     * @param reportType
     * @return
     */
    @Override
    public List<MaterialProduceReportEntity> queryListByCode(List<ReportDataEntity> reportDataList, String reportType) {
        List<String> queryList = new ArrayList<>();
        if(CollectionUtil.isNotEmpty(reportDataList)){
            queryList= reportDataList.stream().map(ReportDataEntity::getMaterialProductionCode).filter(s -> !s.trim().isEmpty()).collect(Collectors.toList());
        }
        /*Criteria criteria = new Criteria("material_production_code").in(queryList)
                .and(new Criteria("report_type").is(reportType))
                .and(new Criteria("new_record").is("1"))
                .and(new Criteria("unbind_sign").is("0"))
                .and(new Criteria("deleted").exists());
        Query query = new CriteriaQuery(criteria);
        query.addSort(Sort.by(Sort.Order.asc("operation_time")));
        query.setTrackTotalHits(true);*/
        MaterialProduceReportQueryEntity reportQueryEntity = new MaterialProduceReportQueryEntity();
        reportQueryEntity.setReportType(reportType);
        BoolQueryBuilder queryBuilder = getQueryBuilder(reportQueryEntity,true, true, Boolean.FALSE);
        queryBuilder.must(QueryBuilders.termsQuery("material_production_code", queryList));
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.ASC);
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of(0, 50000))
                .withSort(sortBuilder)
                .build();

        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<MaterialProduceReportEntity> queryListByPackageCodes(List<PackageCodeDataEntity> packageCodes) {
        List<String> queryList = new ArrayList<>();
        if(CollectionUtil.isNotEmpty(packageCodes)){
            queryList= packageCodes.stream().map(PackageCodeDataEntity::getPackageCode).filter(s -> !s.trim().isEmpty()).collect(Collectors.toList());
        }
        /*Criteria criteria = new Criteria("material_production_code").in(queryList)
                .and(new Criteria("report_type").is(reportType))
                .and(new Criteria("new_record").is("1"))
                .and(new Criteria("unbind_sign").is("0"))
                .and(new Criteria("deleted").exists());
        Query query = new CriteriaQuery(criteria);
        query.addSort(Sort.by(Sort.Order.asc("operation_time")));
        query.setTrackTotalHits(true);*/
        MaterialProduceReportQueryEntity reportQueryEntity = new MaterialProduceReportQueryEntity();
        BoolQueryBuilder queryBuilder = getQueryBuilder(reportQueryEntity,true, false, Boolean.FALSE);
        queryBuilder.must(QueryBuilders.termsQuery("package_code", queryList));
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.ASC);
        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of(0, 50000))
                .withSort(sortBuilder)
                .build();

        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);
        List<MaterialProduceReportEntity> entitys = searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList());
        return entitys;
    }

    @Override
    public List<YieldTrendEntity> getYieldTrend(YieldTrendQueryReq yieldTrendQueryReq) {
        List<YieldTrendEntity> resultList = new ArrayList<>();
        List<Date> createTimeInterval = yieldTrendQueryReq.getCreateTimeInterval();
        Date startTime = createTimeInterval.get(0);
        Date endTime = createTimeInterval.get(1);
        String materialCode = yieldTrendQueryReq.getMaterialCode();
        String workProcedureCode = yieldTrendQueryReq.getWorkProcedureCode();
        WorkProcedureEntity workProcedureEntity = workProcedureRepository.getByCode(workProcedureCode);
        long days = ChronoUnit.DAYS.between(DateHelper.asLocalDateTime(startTime), DateHelper.asLocalDateTime(endTime));
        for (int i = 0; i < days + 1; i++) {
            //当前日期
            Date currentDate = DateHelper.getSpecifyDate(startTime, i);

            //A班
            ReportCensusEntity aCensusData = getYieldData(materialCode, workProcedureCode, DateHelper.getMorningShiftInterval(currentDate));
            YieldTrendEntity aYieldTrendEntity = new YieldTrendEntity();
            aYieldTrendEntity.setMaterialCode(materialCode);
            aYieldTrendEntity.setWorkProcedureCode(workProcedureCode);
            aYieldTrendEntity.setWorkProcedureName(workProcedureEntity.getName());
            aYieldTrendEntity.setOkNum(aCensusData.getOkNum());
            aYieldTrendEntity.setNgNum(aCensusData.getNgNum());
            aYieldTrendEntity.setYield(aCensusData.getYield());
            SimpleDateFormat dateSdf = new SimpleDateFormat("yyyy/MM/dd");
            aYieldTrendEntity.setDate(dateSdf.format(currentDate) + " A");
            SimpleDateFormat sdf = new SimpleDateFormat("MMdd");
            aYieldTrendEntity.setHorizontalAxisDate(sdf.format(currentDate) + "a");
            resultList.add(aYieldTrendEntity);

            //B班
            ReportCensusEntity bCensusData = getYieldData(materialCode, workProcedureCode, DateHelper.getEveningShiftInterval(currentDate));
            YieldTrendEntity bYieldTrendEntity = new YieldTrendEntity();
            bYieldTrendEntity.setMaterialCode(materialCode);
            bYieldTrendEntity.setWorkProcedureCode(workProcedureCode);
            bYieldTrendEntity.setWorkProcedureName(workProcedureEntity.getName());
            bYieldTrendEntity.setOkNum(bCensusData.getOkNum());
            bYieldTrendEntity.setNgNum(bCensusData.getNgNum());
            bYieldTrendEntity.setYield(bCensusData.getYield());
            bYieldTrendEntity.setDate(dateSdf.format(currentDate) + " B");
            bYieldTrendEntity.setHorizontalAxisDate(sdf.format(currentDate) + "b");
            resultList.add(bYieldTrendEntity);
        }


        return resultList;
    }

    public ReportCensusEntity getYieldData(String materialCode,String workProcedureCode,List<Date> operationTimeInterval) {
        ReportCensusEntity reportCensus = new ReportCensusEntity();
        MaterialProduceReportQueryEntity materialProduceReportQueryEntity = new MaterialProduceReportQueryEntity();
        materialProduceReportQueryEntity.setMaterialCode(materialCode);
        materialProduceReportQueryEntity.setProcedureCode(workProcedureCode);
        materialProduceReportQueryEntity.setOperationTimeInterval(operationTimeInterval);

        //查询OK数量
        materialProduceReportQueryEntity.setResult(1);
        BoolQueryBuilder queryOkBuilder = getQueryBuilder(materialProduceReportQueryEntity, true, true, Boolean.FALSE);
        Query queryOk = new NativeSearchQueryBuilder()
                .withQuery(queryOkBuilder)
                .build();
        queryOk.setTrackTotalHits(true);
        long okNum = elasticsearchRestTemplate.count(queryOk, MaterialProduceReportEs.class);

        //查询NG数量
        materialProduceReportQueryEntity.setResult(0);
        BoolQueryBuilder queryBuilder = getQueryBuilder(materialProduceReportQueryEntity, true, true, Boolean.FALSE);
        Query queryNg = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .build();
        queryNg.setTrackTotalHits(true);
        long ngNum = elasticsearchRestTemplate.count(queryNg, MaterialProduceReportEs.class);
        reportCensus.setTotal((int) okNum + (int) ngNum);
        reportCensus.setOkNum((int) okNum);
        reportCensus.setNgNum((int) ngNum);
        return reportCensus;
    }
}