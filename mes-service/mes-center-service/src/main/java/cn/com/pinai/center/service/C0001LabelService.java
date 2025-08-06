package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0001LabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * C0001标签打印记录服务
 *
 * @author ljzhong
 */
public interface C0001LabelService {

    List<String> print(C0001LabelEntity tcoFeedingEntity, Integer printNumber);

    void edit(C0001LabelEntity tcoFeedingEntity);

    boolean delete(Long id);

    PageResult<C0001LabelEntity> pageQuery(C0001LabelQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

    C0001LabelEntity getOne(Long id);

}
