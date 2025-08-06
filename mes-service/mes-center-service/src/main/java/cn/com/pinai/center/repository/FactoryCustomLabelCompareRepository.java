package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareEntity;
import cn.com.pinai.center.bean.entity.FactoryCustomLabelCompareQueryEntity;
import cn.com.pinai.center.bean.entity.UserEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface FactoryCustomLabelCompareRepository {

    void add(FactoryCustomLabelCompareEntity entity);

    void edit(FactoryCustomLabelCompareEntity entity);

    boolean delete(String batchCode);

    PageResult<FactoryCustomLabelCompareEntity> pageQuery(FactoryCustomLabelCompareQueryEntity entity, PageQueryEntity pageQueryEntity);

    FactoryCustomLabelCompareEntity getEntityByConditons(String batchCode, String customCode);

    List<FactoryCustomLabelCompareEntity> list(FactoryCustomLabelCompareQueryEntity queryEntity);

    List<FactoryCustomLabelCompareEntity> listTcoRetrospectResults(String batchCode);

    UserEntity getUserInfoByUserId(String userId);
}
