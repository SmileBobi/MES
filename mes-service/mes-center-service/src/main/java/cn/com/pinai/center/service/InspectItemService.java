package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.InspectItemOutput;
import cn.com.pinai.center.bean.entity.InspectItemEntity;
import cn.com.pinai.center.bean.entity.InspectItemQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 检验项 服务类
* </p>
*
* @author pinai
* @since 2024-05-17 08:53:54
*/
public interface InspectItemService {
    void add(InspectItemEntity inspectItemEntity);

    void edit(InspectItemEntity inspectItemEntity);

    PageResult<InspectItemEntity> pageQuery(InspectItemQueryEntity inspectItemQueryEntity, PageQueryEntity
            pageQueryEntity);

    List<InspectItemOutput> getAllInspectItem();

    Boolean deleteById(Long id);
}
