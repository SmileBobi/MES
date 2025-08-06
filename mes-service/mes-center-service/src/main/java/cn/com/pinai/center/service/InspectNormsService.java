package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.InspectNormsQueryReq;
import cn.com.pinai.center.bean.api.resp.InspectNormsOutput;
import cn.com.pinai.center.bean.entity.InspectNormsEntity;
import cn.com.pinai.center.bean.entity.InspectNormsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 检验规格 服务类
* </p>
*
* @author pinai
* @since 2024-05-21 15:34:44
*/
public interface InspectNormsService {
    void add(InspectNormsEntity inspectNormsEntity);

    void edit(InspectNormsEntity inspectNormsEntity);

    PageResult<InspectNormsEntity> pageQuery(InspectNormsQueryEntity inspectNormsQueryEntity, PageQueryEntity pageQueryEntity);

    Boolean deleteById(Long id);

    List<InspectNormsOutput> getNorms(InspectNormsQueryReq inspectNormsQueryReq);
}
