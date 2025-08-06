package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.MaterialProductEntity;
import cn.com.pinai.center.bean.entity.MaterialProductQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 物料产品表 服务类
* </p>
*
* @author linpl
* @since 2022-01-12 19:45:54
*/
public interface MaterialProductService  {
    void add(MaterialProductEntity materialProductEntity);

    void edit(MaterialProductEntity materialProductEntity);

    PageResult<MaterialProductEntity> pageQuery(MaterialProductQueryEntity materialProductQueryEntity, PageQueryEntity
            pageQueryEntity);

    List<MaterialProductEntity> queryListByPackageCode(String packageCode);

    List<String> queryMaterialCodeByPackageCode(String packageCode);

    Long countByPackageCode(String packageCode);
}
