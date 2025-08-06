package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.VerifyRuleEntity;
import cn.com.pinai.center.bean.entity.VerifyRuleQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 序列号编码规则表 服务类
* </p>
*
* @author pinai
* @since 2024-04-16 15:51:27
*/
public interface VerifyRuleService {
    void add(VerifyRuleEntity verifyRuleEntity);

    void edit(VerifyRuleEntity verifyRuleEntity);

    PageResult<VerifyRuleEntity> pageQuery(VerifyRuleQueryEntity verifyRuleQueryEntity, PageQueryEntity
            pageQueryEntity);

    Boolean delete(Long id);

    List<VerifyRuleEntity> getAllList();
}
