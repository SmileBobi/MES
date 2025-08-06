package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TorsionControlRuleEntity;
import cn.com.pinai.center.bean.entity.TorsionControlRuleQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface TorsionControlRuleService {

    boolean add(TorsionControlRuleEntity torsionControlRuleEntity);

    PageResult<TorsionControlRuleEntity> pageQuery(TorsionControlRuleQueryEntity torsionControlRuleQueryEntity, PageQueryEntity pageQuery);


    boolean delete(String id);

    boolean edit(TorsionControlRuleEntity torsionControlRuleEntity);

    List<TorsionControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode);

    TorsionControlRuleEntity getOne(String materialCode, String produceCode, String standard);
}
