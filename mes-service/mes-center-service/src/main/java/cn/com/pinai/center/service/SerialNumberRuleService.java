package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.SerialNumberRuleEntity;
import cn.com.pinai.center.bean.entity.SerialNumberRuleQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 序列号编码规则表 服务类
* </p>
*
* @author pinai
* @since 2023-05-25 17:26:41
*/
public interface SerialNumberRuleService {
    void add(SerialNumberRuleEntity serialNumberRuleEntity);

    void edit(SerialNumberRuleEntity serialNumberRuleEntity);

    PageResult<SerialNumberRuleEntity> pageQuery(SerialNumberRuleQueryEntity serialNumberRuleQueryEntity, PageQueryEntity
            pageQueryEntity);

    void delete(Integer id);

    List<SerialNumberRuleEntity> listQuery(SerialNumberRuleQueryEntity serialNumberRuleQueryEntity, PageQueryEntity pageQueryEntity);

    SerialNumberRuleEntity getByMaterialCode(String materialCode);
}
