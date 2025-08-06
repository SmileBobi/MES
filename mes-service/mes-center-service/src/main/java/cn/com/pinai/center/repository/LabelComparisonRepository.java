package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.LabelComparisonEntity;
import cn.com.pinai.center.bean.entity.LabelComparisonQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface LabelComparisonRepository {
    
    PageResult<LabelComparisonEntity> pageQuery(LabelComparisonQueryEntity LabelComparisonQueryEntity, PageQueryEntity pageQueryEntity);

    boolean add(LabelComparisonEntity labelComparisonEntity);
}
