package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.SizeControlRuleEntity;
import cn.com.pinai.center.bean.entity.SizeControlRuleQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface SizeControlRuleService {

    boolean add(SizeControlRuleEntity sizeControlRuleEntity);

    PageResult<SizeControlRuleEntity> pageQuery(SizeControlRuleQueryEntity sizeControlRuleQueryEntity, PageQueryEntity pageQuery);


    boolean delete(String id);

    boolean edit(SizeControlRuleEntity sizeControlRuleEntity);

    List<SizeControlRuleEntity> listByMaterialCodeAndProduceCode(String materialCode, String produceCode);

    SizeControlRuleEntity getOne(String materialCode, String produceCode, String standard);
}
