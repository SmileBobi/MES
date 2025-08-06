package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.PullControlRuleEntity;
import cn.com.pinai.center.bean.entity.PullControlRuleQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface PullControlRuleService {

    boolean add(PullControlRuleEntity pullControlRuleEntity);

    PageResult<PullControlRuleEntity> pageQuery(PullControlRuleQueryEntity pullControlRuleQueryEntity, PageQueryEntity pageQuery);


    boolean delete(String id);

    boolean edit(PullControlRuleEntity pullControlRuleEntity);

    List<PullControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode);

    PullControlRuleEntity getOne(String materialCode, String produceCode, String standardName);
}
