package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.PullControlRuleEntity;
import cn.com.pinai.center.bean.entity.PullControlRuleQueryEntity;
import cn.com.pinai.center.bean.entity.SizeControlRuleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface PullControlRuleRepository {

    boolean add(PullControlRuleEntity pullControlRuleEntity);


    PageResult<PullControlRuleEntity> pageQuery(PullControlRuleQueryEntity pullControlRuleQueryEntity, PageQueryEntity pageQueryEntity);

    PullControlRuleEntity getOne(String materialCode, String produceCode, String standardName);

    PullControlRuleEntity getOneByProduce(String materialCode, String produce, String standard,String standardName);

    PullControlRuleEntity getOneExcludingId(String materialCode, String produceCode, String standardName, Long id);

    boolean delete(String id);

    boolean edit(PullControlRuleEntity pullControlRuleEntity);

    List<PullControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode);
}
