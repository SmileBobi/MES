package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationDelReq;
import cn.com.pinai.center.bean.api.resp.PreProcessOrderRelationOutput;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationEntity;
import cn.com.pinai.center.bean.entity.PreProcessOrderRelationQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* cu标签 数据操作层
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
public interface PreProcessOrderRelationRepository {

    boolean add(PreProcessOrderRelationEntity preProcessOrderRelationEntity);

    PageResult<PreProcessOrderRelationEntity> pageQuery(PreProcessOrderRelationQueryEntity preProcessOrderRelationQueryEntity, PageQueryEntity pageQueryEntity);

    List<PreProcessOrderRelationEntity> list(PreProcessOrderRelationQueryEntity preProcessOrderRelationQueryEntity);

    List<PreProcessOrderRelationOutput> listByOrderIds(List<String> orderIds);

    void delete(PreProcessOrderRelationDelReq preProcessOrderRelationDelReq);
}