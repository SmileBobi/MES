package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.WeldReworkEntity;
import cn.com.pinai.center.bean.entity.WeldReworkQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 焊接返工表 服务类
 * </p>
 */
public interface WeldReworkService {
    boolean add(WeldReworkEntity weldReworkEntity);

    boolean edit(WeldReworkEntity weldReworkEntity);

    PageResult<WeldReworkEntity> pageQuery(WeldReworkQueryEntity weldReworkQueryEntity, PageQueryEntity
            pageQueryEntity);
    List<WeldReworkEntity> queryList(WeldReworkQueryEntity weldReworkQueryEntity, PageQueryEntity
            pageQueryEntity);

    boolean delete(Integer id);
}
