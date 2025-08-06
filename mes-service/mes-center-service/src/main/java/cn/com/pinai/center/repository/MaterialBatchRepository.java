package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.MaterialBatchEntity;
import cn.com.pinai.center.bean.entity.MaterialBatchQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 物料产品批次表 数据操作层
* </p>
*
* @author pinai
* @since 2023-05-25 17:26:41
*/
public interface MaterialBatchRepository {

    boolean add(MaterialBatchEntity materialBatchEntity);

    boolean edit(MaterialBatchEntity materialBatchEntity);

    PageResult<MaterialBatchEntity> pageQuery(MaterialBatchQueryEntity materialBatchQueryEntity, PageQueryEntity pageQueryEntity);

    List<MaterialBatchEntity> list(MaterialBatchQueryEntity materialBatchQueryEntity);

    MaterialBatchEntity getbyCode(String materialCode);

    boolean delete(Integer materialBatchId);

    MaterialBatchEntity getById(Long id);

    MaterialBatchEntity getOneByCode(String materialCode);
}