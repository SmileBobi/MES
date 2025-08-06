package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.es.UacLogEs;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface UacLogEsRepository extends ElasticsearchRepository<UacLogEs, Long> {



}
