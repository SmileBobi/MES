package cn.com.pinai.service.converter;

import cn.com.pinai.core.bean.resp.PageResult;
import cn.hutool.core.collection.CollectionUtil;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public interface EntityOutConverter<Entity, OUT> {

    OUT entityToOut(Entity entity);

    default List<OUT> entitiesToOutList(List<Entity> entities) {
        if (CollectionUtil.isEmpty(entities)) {
            return Collections.emptyList();
        }
        return entities.stream().map(this::entityToOut).collect(Collectors.toList());
    }

    PageResult<OUT> pageEntityToPageOut(PageResult<Entity> pageResult);

}
