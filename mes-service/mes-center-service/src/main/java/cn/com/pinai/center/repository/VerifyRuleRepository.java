package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.VerifyRuleEntity;
import cn.com.pinai.center.bean.entity.VerifyRuleQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 序列号编码规则表 数据操作层
* </p>
*
* @author pinai
* @since 2024-04-16 15:51:27
*/
public interface VerifyRuleRepository {

    boolean add(VerifyRuleEntity verifyRuleEntity);

    boolean edit(VerifyRuleEntity verifyRuleEntity);

    PageResult<VerifyRuleEntity> pageQuery(VerifyRuleQueryEntity verifyRuleQueryEntity, PageQueryEntity pageQueryEntity);

    List<VerifyRuleEntity> list(VerifyRuleQueryEntity verifyRuleQueryEntity);

    VerifyRuleEntity getByType(String type);

    Boolean delById(Long id);

    List<VerifyRuleEntity> getAllList();
}