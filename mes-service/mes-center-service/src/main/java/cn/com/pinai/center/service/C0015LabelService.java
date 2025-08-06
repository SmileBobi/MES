package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.C0001LabelEntity;
import cn.com.pinai.center.bean.entity.C0001LabelQueryEntity;
import cn.com.pinai.center.bean.entity.C0015LabelEntity;
import cn.com.pinai.center.bean.entity.C0015LabelQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * C0015标签打印记录服务
 *
 * @author junhe
 */
public interface C0015LabelService {

    List<String> print(C0015LabelEntity tcoFeedingEntity, Integer printNumber);
    PageResult<C0015LabelEntity> pageQuery(C0015LabelQueryEntity tcoFeedingQueryEntity, PageQueryEntity pageQueryEntity);

}
