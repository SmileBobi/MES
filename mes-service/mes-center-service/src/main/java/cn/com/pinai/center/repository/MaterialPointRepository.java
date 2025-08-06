package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.MaterialPointEntity;
import cn.com.pinai.center.bean.entity.MaterialPointQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface MaterialPointRepository {

    boolean add(MaterialPointEntity materialPointEntity);

    PageResult<MaterialPointEntity> pageQuery(MaterialPointQueryEntity materialPointQueryEntity, PageQueryEntity pageQueryEntity);

    /**
     * 根据序列号和操作类型查询记录条数
     *
     * @param materialProductionCode
     * @return
     */
    Long countByMaterialProductionCodeAndOperationType(String materialProductionCode, String operationType);

    /**
     * 根据序列号和操作类型按照创建时间倒叙查询
     *
     * @param materialProductionCode
     * @return
     */
    List<MaterialPointEntity> listByMaterialProductionCodeAndOperationType(String materialProductionCode, String operationType);

    /**
     * 根据序列号查询OK记录
     *
     * @param materialProductionCode
     * @return
     */
    List<MaterialPointEntity> listOk(String materialProductionCode, String operationType);

    List<MaterialPointEntity> listPointByMaterialProductionCode(String materialProductionCode, String operationType);

    MaterialPointEntity getOneByConditions(String materialProductionCode, String point, String operationType);

    boolean edit(MaterialPointEntity materialPointEntity);

    boolean batchUpdate(List<MaterialPointEntity> updateMaterialPointEntities);

    boolean deleteByMaterialProduce(String materialProductionCode);
}
