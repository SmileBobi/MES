package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.CuLabelEntity;
import cn.com.pinai.center.bean.entity.CuLabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
* <p>
* cu标签 服务类
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
public interface CuLabelService {
    void add(CuLabelEntity cuLabelEntity);

    void edit(CuLabelEntity cuLabelEntity);

    PageResult<CuLabelEntity> pageQuery(CuLabelQueryEntity cuLabelQueryEntity, PageQueryEntity
            pageQueryEntity);
}
