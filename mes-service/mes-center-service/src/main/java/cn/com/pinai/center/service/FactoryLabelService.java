package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.FactoryLabelEntity;
import cn.com.pinai.center.bean.entity.FactoryLabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface FactoryLabelService {

    void add(FactoryLabelEntity factoryLabelEntity);

    PageResult<FactoryLabelEntity> pageQuery(FactoryLabelQueryEntity factoryLabelQueryEntity, PageQueryEntity pageQuery);

    FactoryLabelEntity geOneByFactoryCode(String factoryCode);

    boolean delete(String packageCode);
}
