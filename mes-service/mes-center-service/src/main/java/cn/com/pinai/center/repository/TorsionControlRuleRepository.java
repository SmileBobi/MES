package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TorsionControlRuleEntity;
import cn.com.pinai.center.bean.entity.TorsionControlRuleQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface TorsionControlRuleRepository {

    boolean add(TorsionControlRuleEntity torsionControlRuleEntity);


    PageResult<TorsionControlRuleEntity> pageQuery(TorsionControlRuleQueryEntity torsionControlRuleQueryEntity, PageQueryEntity pageQueryEntity);

    TorsionControlRuleEntity getOne(String materialCode, String produceCode, String standard);

    TorsionControlRuleEntity getOneByProduce(String materialCode, String produce, String standard);

    TorsionControlRuleEntity getOneExcludingId(String materialCode, String produceCode, String standard, Long id);

    boolean delete(String id);

    boolean edit(TorsionControlRuleEntity torsionControlRuleEntity);

    List<TorsionControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode);
}
