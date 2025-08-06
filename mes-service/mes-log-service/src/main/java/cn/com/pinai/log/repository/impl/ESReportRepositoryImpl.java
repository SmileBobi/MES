package cn.com.pinai.log.repository.impl;

import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.log.bean.es.MaterialProduceReportEs;
import cn.com.pinai.log.converter.ESReportConverter;
import cn.com.pinai.log.repository.ESReportRepository;
import cn.com.pinai.service.adapter.FeignExecutor;
import cn.com.pinai.service.relation.InjectRelation;
import cn.com.pinai.user.api.resp.UserOutInfo;
import cn.com.pinai.user.feign.UserFeign;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.search.sort.FieldSortBuilder;
import org.elasticsearch.search.sort.SortBuilder;
import org.elasticsearch.search.sort.SortBuilders;
import org.elasticsearch.search.sort.SortOrder;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.elasticsearch.core.ElasticsearchRestTemplate;
import org.springframework.data.elasticsearch.core.SearchHits;
import org.springframework.data.elasticsearch.core.query.NativeSearchQueryBuilder;
import org.springframework.data.elasticsearch.core.query.Query;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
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

    @Override
    public PageResult<MaterialProduceReportEntity> pageQuery(MaterialProduceReportQueryEntity materialProduceReportQueryEntity, PageQueryEntity pageQueryEntity) {
                BoolQueryBuilder queryBuilder = boolQuery();
        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("operation_time").order(SortOrder.DESC);
        if(StrUtil.isNotBlank(materialProduceReportQueryEntity.getReportType())){
            queryBuilder = queryBuilder.must(termQuery("report_type",
                    materialProduceReportQueryEntity.getReportType()));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getOrderId())) {
            queryBuilder = queryBuilder.must(wildcardQuery("order_id",
                    "*"+materialProduceReportQueryEntity.getOrderId()+"*"));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getMaterialProductionCode())) {
            queryBuilder = queryBuilder.must(wildcardQuery("material_production_code","*"+materialProduceReportQueryEntity.getMaterialProductionCode()+"*"));
        }
        if (materialProduceReportQueryEntity.getReportLock() != null) {
            queryBuilder = queryBuilder.must(termQuery("report_lock",materialProduceReportQueryEntity.getReportLock()));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getMachineTypeId())) {
            queryBuilder = queryBuilder.must(matchQuery("machine_type_id",materialProduceReportQueryEntity.getMachineTypeId()));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getErrorCode())) {
            queryBuilder = queryBuilder.must(wildcardQuery("error_code","*"+materialProduceReportQueryEntity.getErrorCode()+"*"));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getMaterialCode())) {
            queryBuilder = queryBuilder.must(wildcardQuery("material_code","*"+materialProduceReportQueryEntity.getMaterialCode()+"*"));
        }
        if (StrUtil.isNotBlank(materialProduceReportQueryEntity.getPackageCode())) {
            queryBuilder = queryBuilder.must(wildcardQuery("procedure_code","*"+materialProduceReportQueryEntity.getPackageCode()+"*"));
        }
        if (materialProduceReportQueryEntity.getResult() != null) {
            queryBuilder = queryBuilder.must(termQuery("result", materialProduceReportQueryEntity.getResult()));
        }
        if (CollectionUtil.isNotEmpty(materialProduceReportQueryEntity.getOperationTimeInterval())) {
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            try {
                queryBuilder = queryBuilder.must(rangeQuery("operation_time")
                        .gte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getOperationTimeInterval().get(0).getTime())))
                        .lte(dateFormat.parse(dateFormat.format(materialProduceReportQueryEntity.getOperationTimeInterval().get(1).getTime()))));
            }catch (ParseException e){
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

        queryBuilder = queryBuilder.must(matchQuery("new_record",1));
        queryBuilder = queryBuilder.mustNot(existsQuery("deleted"));

        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of((int) pageQueryEntity.getPageIndex() - 1, (int) pageQueryEntity.getPageSize()))
                .withSort(sortBuilder)
                .build();

        SearchHits<MaterialProduceReportEs> searchHits = elasticsearchRestTemplate.search(query, MaterialProduceReportEs.class);

        PageResult<MaterialProduceReportEntity> tPageResult = new PageResult<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize(),
                searchHits.getTotalHits(), searchHits.stream()
                .map(reportEsSearchHit -> esReportConverter.materialProduceReportEsToEntity(reportEsSearchHit.getContent()))
                .collect(Collectors.toList()));
        InjectRelation.inject(tPageResult);
        return tPageResult;
    }
}