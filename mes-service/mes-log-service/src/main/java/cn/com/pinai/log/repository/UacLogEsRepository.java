package cn.com.pinai.log.repository;

import cn.com.pinai.log.bean.es.UacLogEs;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

public interface UacLogEsRepository extends ElasticsearchRepository<UacLogEs, Long> {



}
