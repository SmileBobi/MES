package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigEntity;
import cn.com.pinai.center.bean.entity.SerialNumberMarkingConfigQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;


/**
 * <p>
 * 喷码配置表 数据操作层
 * </p>
 *
 * @author ljzhong
 */
public interface SerialNumberMarkingConfigRepository {

    boolean add(SerialNumberMarkingConfigEntity entity);

    boolean edit(SerialNumberMarkingConfigEntity entity);

    PageResult<SerialNumberMarkingConfigEntity> pageQuery(SerialNumberMarkingConfigQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    List<SerialNumberMarkingConfigEntity> list(SerialNumberMarkingConfigQueryEntity queryEntity);

    boolean delete(Long id);

    SerialNumberMarkingConfigEntity getById(Long id);

    SerialNumberMarkingConfigEntity getOneByMaterialCode(String materialCode);
}