package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.CCDPointDataEntity;
import cn.com.pinai.center.bean.entity.CCDPointDataQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
 * <p>
 * 数据操作层
 * </p>
 */
public interface CCDPointDataRepository {


    boolean add(CCDPointDataEntity pointDataEntity);

    PageResult<CCDPointDataEntity> pageQuery(CCDPointDataQueryEntity pointDataQueryEntity, PageQueryEntity pageQueryEntity);

}