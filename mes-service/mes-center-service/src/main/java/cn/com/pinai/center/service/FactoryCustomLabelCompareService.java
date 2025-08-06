package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareEntity;
import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * TCO投料服务
 *
 * @author ljzhong
 * @date 2022/06/22
 */
public interface FactoryCustomLabelCompareService {

    void add(FactoryCustomLabelCompareEntity tcoFeedingEntity);

    void edit(FactoryCustomLabelCompareEntity tcoFeedingEntity);

    boolean delete(String batchCode);

    PageResult<FactoryCustomLabelCompareEntity> pageQuery(FactoryCustomLabelCompareQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    List<FactoryCustomLabelCompareEntity> getLabelCompareList(FactoryCustomLabelCompareQueryEntity queryEntity);
}
