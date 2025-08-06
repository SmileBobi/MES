package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.SerialNumberRuleEntity;
import cn.com.pinai.center.bean.entity.SerialNumberRuleQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 序列号编码规则表 数据操作层
* </p>
*
* @author pinai
* @since 2023-05-25 17:26:41
*/
public interface SerialNumberRuleRepository {

    boolean add(SerialNumberRuleEntity serialNumberRuleEntity);

    boolean edit(SerialNumberRuleEntity serialNumberRuleEntity);

    PageResult<SerialNumberRuleEntity> pageQuery(SerialNumberRuleQueryEntity serialNumberRuleQueryEntity, PageQueryEntity pageQueryEntity);

    List<SerialNumberRuleEntity> list(SerialNumberRuleQueryEntity serialNumberRuleQueryEntity);

    SerialNumberRuleEntity getByMaterialCode(String materialCode);

    boolean delete(Integer id);

    SerialNumberRuleEntity getById(Long id);
}