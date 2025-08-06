package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.CCDPointDataEntity;
import cn.com.pinai.center.bean.entity.CCDPointDataQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 服务类
 * </p>
 *
 */
public interface CCDPointDataService {

    boolean replaceImg(CCDPointDataEntity pointDataEntity);

    PageResult<CCDPointDataEntity> pageQuery(CCDPointDataQueryEntity pointDataQueryEntity, PageQueryEntity pageQueryEntity);

    List<Integer> getLatestCCDRecord(String materialProductionCode);
}
