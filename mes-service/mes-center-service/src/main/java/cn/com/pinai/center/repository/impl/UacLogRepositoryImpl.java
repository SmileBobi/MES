package cn.com.pinai.center.repository.impl;

import cn.com.pinai.center.bean.dataobject.UacLogDO;
import cn.com.pinai.center.bean.entity.UacLogEntity;
import cn.com.pinai.center.bean.entity.UacLogQueryEntity;
import cn.com.pinai.center.bean.es.UacLogEs;
import cn.com.pinai.center.converter.UacLogConverter;
import cn.com.pinai.center.mapper.UacLogMapper;
import cn.com.pinai.center.repository.UacLogRepository;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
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
public class UacLogRepositoryImpl extends ServiceImpl<UacLogMapper, UacLogDO> implements UacLogRepository {

    @Resource
    private UacLogConverter uacLogConverter;
    @Resource
    private ElasticsearchRestTemplate elasticsearchRestTemplate;

    @Override
    public void add(UacLogEntity uacLogEntity) {
        UacLogEs uacLogEs = uacLogConverter.uacLogEntityToEs(uacLogEntity);
        elasticsearchRestTemplate.save(uacLogEs);
    }

    @Override
    public PageResult<UacLogEntity> pageQuery(UacLogQueryEntity uacLogQueryEntity,
                                              PageQueryEntity pageQueryEntity) {
        BoolQueryBuilder queryBuilder = boolQuery();
        if (StrUtil.isNotBlank(uacLogQueryEntity.getRequestData())) {
            queryBuilder = queryBuilder.must(matchQuery("requestData",
                    uacLogQueryEntity.getRequestData()));
        }
        if (StrUtil.isNotBlank(uacLogQueryEntity.getApi())) {
            queryBuilder = queryBuilder.must(multiMatchQuery(uacLogQueryEntity.getApi(), "requestUrl", "methodName"));
        }
        if (uacLogQueryEntity.getResult() != null) {
            queryBuilder = queryBuilder.must(termQuery("result", uacLogQueryEntity.getResult()));
        }
        if (StrUtil.isNotBlank(uacLogQueryEntity.getResponseData())) {
            queryBuilder = queryBuilder.must(matchQuery("responseData", uacLogQueryEntity.getResponseData()));
        }
        if (CollectionUtil.isNotEmpty(uacLogQueryEntity.getStartTimeInterval())) {
            queryBuilder = queryBuilder.must(rangeQuery("startTime")
                    .gte(uacLogQueryEntity.getStartTimeInterval().get(0).getTime())
                    .lte(uacLogQueryEntity.getStartTimeInterval().get(1).getTime()));
        }
        if (StrUtil.isNotBlank(uacLogQueryEntity.getUser())) {
            queryBuilder = queryBuilder.must(multiMatchQuery(uacLogQueryEntity.getUser(),
                    "userId", "username"));
        }

        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("startTime").order(SortOrder.DESC);

        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withPageable(PageRequest.of((int) pageQueryEntity.getPageIndex() - 1, (int) pageQueryEntity.getPageSize()))
                .withSort(sortBuilder)
                .build();

        SearchHits<UacLogEs> searchHits = elasticsearchRestTemplate.search(query, UacLogEs.class);

        return new PageResult<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize(),
                searchHits.getTotalHits(), searchHits.stream()
                .map(uacLogEsSearchHit -> uacLogConverter.uacLogEsToEntity(uacLogEsSearchHit.getContent()))
                .collect(Collectors.toList()));
    }

    @Override
    public List<UacLogEntity> listQuery(UacLogQueryEntity uacLogQueryEntity) {
        BoolQueryBuilder queryBuilder = boolQuery();
        if (StrUtil.isNotBlank(uacLogQueryEntity.getRequestData())) {
            queryBuilder = queryBuilder.must(matchQuery("requestData",
                    uacLogQueryEntity.getRequestData()));
        }
        if (StrUtil.isNotBlank(uacLogQueryEntity.getApi())) {
            queryBuilder = queryBuilder.must(multiMatchQuery(uacLogQueryEntity.getApi(), "requestUrl", "methodName"));
        }
        if (uacLogQueryEntity.getResult() != null) {
            queryBuilder = queryBuilder.must(termQuery("result", uacLogQueryEntity.getResult()));
        }
        if (StrUtil.isNotBlank(uacLogQueryEntity.getResponseData())) {
            queryBuilder = queryBuilder.must(matchQuery("responseData", uacLogQueryEntity.getResponseData()));
        }
        if (CollectionUtil.isNotEmpty(uacLogQueryEntity.getStartTimeInterval())) {
            queryBuilder = queryBuilder.must(rangeQuery("startTime")
                    .gte(uacLogQueryEntity.getStartTimeInterval().get(0).getTime())
                    .lte(uacLogQueryEntity.getStartTimeInterval().get(1).getTime()));
        }
        if (StrUtil.isNotBlank(uacLogQueryEntity.getUser())) {
            queryBuilder = queryBuilder.must(multiMatchQuery(uacLogQueryEntity.getUser(),
                    "userId", "username"));
        }

        SortBuilder<FieldSortBuilder> sortBuilder = SortBuilders.fieldSort("startTime").order(SortOrder.DESC);

        Query query = new NativeSearchQueryBuilder()
                .withQuery(queryBuilder)
                .withSort(sortBuilder)
                .build();

        SearchHits<UacLogEs> searchHits = elasticsearchRestTemplate.search(query, UacLogEs.class);

        return searchHits.stream()
                .map(uacLogEsSearchHit -> uacLogConverter.uacLogEsToEntity(uacLogEsSearchHit.getContent()))
                .collect(Collectors.toList());
    }

    @Override
    public boolean dataBaseSave(UacLogEntity uacLogEntity) {
        UacLogDO uacLogDO = uacLogConverter.entityToDo(uacLogEntity);
        return super.save(uacLogDO);
    }
}