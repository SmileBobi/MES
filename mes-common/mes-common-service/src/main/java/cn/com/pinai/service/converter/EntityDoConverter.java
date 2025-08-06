package cn.com.pinai.service.converter;

import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;

import java.util.List;

public interface EntityDoConverter<Entity, DO> {

    DO entityToDo(Entity entity);

    List<DO> entitiesToDos(List<Entity> entities);

    Entity doToEntity(DO doObj);

    List<Entity> dosToEntities(List<DO> dos);

    @Mappings({
            @Mapping(target = "pageIndex", source = "current"),
            @Mapping(target = "pageSize", source = "size"),
            @Mapping(target = "data", source = "records")
    })
    PageResult<Entity> pageDoToPageEntity(Page<DO> page);

}
