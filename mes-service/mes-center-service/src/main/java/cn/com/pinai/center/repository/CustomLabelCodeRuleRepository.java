package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface CustomLabelCodeRuleRepository {

    void add(CustomLabelCodeRuleEntity customLabelCodeRuleEntity);


    PageResult<CustomLabelCodeRuleEntity> pageQuery(CustomLabelCodeRuleQueryEntity customLabelCodeRuleQueryEntity, PageQueryEntity pageQueryEntity);

    CustomLabelCodeRuleEntity getOneByCustomLabelCode(String customLabelCode);

    void delete(String customId);


    boolean edit(CustomLabelCodeRuleEntity customLabelCodeRuleEntity);
}
