package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.req.InspectNormsQueryReq;
import cn.com.pinai.center.bean.entity.InspectNormsEntity;
import cn.com.pinai.center.bean.entity.InspectNormsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 检验规格 数据操作层
* </p>
*
* @author pinai
* @since 2024-05-21 15:34:44
*/
public interface InspectNormsRepository {

    boolean add(InspectNormsEntity inspectNormsEntity);

    boolean edit(InspectNormsEntity inspectNormsEntity);

    PageResult<InspectNormsEntity> pageQuery(InspectNormsQueryEntity inspectNormsQueryEntity, PageQueryEntity pageQueryEntity);

    List<InspectNormsEntity> list(InspectNormsQueryEntity inspectNormsQueryEntity);

    Boolean deleteById(Long id);

    List<InspectNormsEntity> getNorms(InspectNormsQueryReq inspectNormsQueryReq);

    InspectNormsEntity getById(Long inspectNormsId);
}