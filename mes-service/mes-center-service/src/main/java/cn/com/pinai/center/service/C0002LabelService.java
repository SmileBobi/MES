package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.C0002LabelEntity;
import cn.com.pinai.center.bean.entity.C0002LabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * C0002标签打印记录服务
 *
 * @author ljzhong
 */
public interface C0002LabelService {

    boolean printInnerBox(C0002LabelEntity entity);

    List<C0002LabelEntity> printOuterBox(C0002LabelEntity tcoFeedingEntity, Integer printNumber);

    void edit(C0002LabelEntity tcoFeedingEntity);

    boolean delete(Long id);

    PageResult<C0002LabelEntity> pageQuery(C0002LabelQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    C0002LabelEntity getOne(Long id);

}
