package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.C0002LabelEntity;
import cn.com.pinai.center.bean.entity.C0002LabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface C0002LabelRepository {

    boolean add(C0002LabelEntity entity);

    void addList(List<C0002LabelEntity> entityList);

    void edit(C0002LabelEntity entity);

    boolean delete(Long id);

    PageResult<C0002LabelEntity> pageQuery(C0002LabelQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    C0002LabelEntity getOne(Long id);

}
