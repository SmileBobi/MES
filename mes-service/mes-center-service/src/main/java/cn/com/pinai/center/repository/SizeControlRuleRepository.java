package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.SizeControlRuleEntity;
import cn.com.pinai.center.bean.entity.SizeControlRuleQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface SizeControlRuleRepository {

    boolean add(SizeControlRuleEntity sizeControlRuleEntity);


    PageResult<SizeControlRuleEntity> pageQuery(SizeControlRuleQueryEntity sizeControlRuleQueryEntity, PageQueryEntity pageQueryEntity);

    SizeControlRuleEntity getOne(String materialCode, String produceCode, String standard);

    SizeControlRuleEntity getOneByProduce(String materialCode, String produce, String standard);

    SizeControlRuleEntity getOneExcludingId(String materialCode, String produceCode, String standard, Long id);

    boolean delete(String id);

    boolean edit(SizeControlRuleEntity sizeControlRuleEntity);

    List<SizeControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode);
}
