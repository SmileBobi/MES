package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0015LabelEntity;
import cn.com.pinai.center.bean.entity.C0015LabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface C0015LabelRepository {

    void add(List<C0015LabelEntity> entityList);
    PageResult<C0015LabelEntity> pageQuery(C0015LabelQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

}
