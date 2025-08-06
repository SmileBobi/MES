package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.LabelComparisonEntity;
import cn.com.pinai.center.bean.entity.LabelComparisonQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface LabelComparisonService {

    PageResult<LabelComparisonEntity> pageQuery(LabelComparisonQueryEntity LabelComparisonQueryEntity, PageQueryEntity pageQuery);


    boolean add(LabelComparisonEntity labelComparisonEntity);
}
