package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.InspectItemEntity;
import cn.com.pinai.center.bean.entity.InspectItemQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 检验项 数据操作层
* </p>
*
* @author pinai
* @since 2024-05-17 08:53:54
*/
public interface InspectItemRepository {

    boolean add(InspectItemEntity inspectItemEntity);

    boolean edit(InspectItemEntity inspectItemEntity);

    PageResult<InspectItemEntity> pageQuery(InspectItemQueryEntity inspectItemQueryEntity, PageQueryEntity pageQueryEntity);

    List<InspectItemEntity> list(InspectItemQueryEntity inspectItemQueryEntity);

    InspectItemEntity getByCode(String inspectCode);

    Boolean deleteById(Long id);
}