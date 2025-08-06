package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0001LabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface C0001LabelRepository {

    void add(List<C0001LabelEntity> entityList);

    void edit(C0001LabelEntity entity);

    boolean delete(Long id);

    PageResult<C0001LabelEntity> pageQuery(C0001LabelQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    C0001LabelEntity getOne(Long id);

}
