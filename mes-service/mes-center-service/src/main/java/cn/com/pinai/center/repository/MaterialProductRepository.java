package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.MaterialProductEntity;
import cn.com.pinai.center.bean.entity.MaterialProductQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * <p>
 * 物料产品表 数据操作层
 * </p>
 *
 * @author linpl
 * @since 2022-01-12 19:45:54
 */
public interface MaterialProductRepository {

    boolean add(MaterialProductEntity materialProductEntity);

    boolean edit(MaterialProductEntity materialProductEntity);

    boolean delete(String materialProductionCode);

    PageResult<MaterialProductEntity> pageQuery(MaterialProductQueryEntity materialProductQueryEntity, PageQueryEntity pageQueryEntity);

    List<MaterialProductEntity> list(MaterialProductQueryEntity materialProductQueryEntity);

    MaterialProductEntity getOne(String materialProductCode);

    boolean updateCurrentProduce(String materialProductCode, String currentProcedure);

    boolean updatePackageType(String materialProductCode, String packageType);

    List<MaterialProductEntity> getProductionEntityListByOrderId(String orderId);

    Boolean updateProductionCode(String newProductionCode,String oldProductionCode);

    MaterialProductEntity getFirstProductionByPackageCode(String boxNumber);

    List<String> queryMaterialCodeByPackageCode(String packageCode);

    Long countByPackageCode(String packageCode);
}