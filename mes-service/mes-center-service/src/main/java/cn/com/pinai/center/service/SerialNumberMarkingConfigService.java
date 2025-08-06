package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 喷码配置表 服务类
 * </p>
 *
 * @author ljzhong
 */
public interface SerialNumberMarkingConfigService {

    boolean add(SerialNumberMarkingConfigEntity entity);

    boolean edit(SerialNumberMarkingConfigEntity entity);

    PageResult<SerialNumberMarkingConfigEntity> pageQuery(SerialNumberMarkingConfigQueryEntity SerialNumberMarkingConfigQueryEntity, PageQueryEntity
            pageQueryEntity);

    boolean delete(Long id);

    List<SerialNumberMarkingConfigEntity> listQuery(SerialNumberMarkingConfigQueryEntity SerialNumberMarkingConfigQueryEntity, PageQueryEntity pageQueryEntity);

}
