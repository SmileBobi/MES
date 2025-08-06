package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.MaterialBillEntity;
import cn.com.pinai.center.bean.entity.MaterialBillQueryEntity;
import cn.com.pinai.center.bean.entity.MaterialEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 物料清单表 数据操作层
* </p>
*
* @author pinai
* @since 2023-05-30 09:23:14
*/
public interface MaterialBillRepository {

    boolean add(MaterialBillEntity materialBillEntity);

    boolean edit(MaterialBillEntity materialBillEntity);

    PageResult<MaterialBillEntity> pageQuery(MaterialBillQueryEntity materialBillQueryEntity, PageQueryEntity pageQueryEntity);

    List<MaterialBillEntity> list(MaterialBillQueryEntity materialBillQueryEntity);

    MaterialBillEntity getByEntity(MaterialBillEntity materialBillEntity);

    List<MaterialBillEntity> getByMaterialCode(String materialCode);

    MaterialBillEntity getByTcoMaterialCode(String tcoMaterialCode);

    MaterialBillEntity getById(Long id);

    boolean update(MaterialBillEntity materialEntity);

    boolean delById(Long id);

    MaterialBillEntity getByCode(String materialCode,String tcoMaterialCode);

    List<MaterialBillEntity> getReviewedMaterialBill(String materialCode);
}