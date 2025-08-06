package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.CustomOutInfo;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface CustomLabelCodeRuleService {

    void add(CustomLabelCodeRuleEntity customLabelCodeRuleEntity);

    PageResult<CustomLabelCodeRuleEntity> pageQuery(CustomLabelCodeRuleQueryEntity customQueryEntity, PageQueryEntity pageQuery);

    void delete(String customLabelCode);

    void edit(CustomLabelCodeRuleEntity customLabelCodeRuleEntity);
}
