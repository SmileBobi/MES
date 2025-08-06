package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.SolderPadMaterialPointDO;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointEntity;
import cn.com.pinai.center.bean.entity.SolderPadMaterialPointQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface SolderPadMaterialPointRepository {

    boolean add(SolderPadMaterialPointEntity solderPadMaterialPointEntity);

    PageResult<SolderPadMaterialPointEntity> pageQuery(SolderPadMaterialPointQueryEntity solderPadMaterialPointQueryEntity, PageQueryEntity pageQueryEntity);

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
    List<SolderPadMaterialPointEntity> listByMaterialProductionCodeAndOperationType(String materialProductionCode, String operationType);

    /**
     * 根据序列号查询OK记录
     *
     * @param materialProductionCode
     * @return
     */
    List<SolderPadMaterialPointEntity> listOk(String materialProductionCode, String operationType);

    List<SolderPadMaterialPointEntity> listPointByMaterialProductionCode(String materialProductionCode, String operationType);

    SolderPadMaterialPointEntity getOneByConditions(String materialProductionCode, String point, String operationType);

    List<SolderPadMaterialPointDO> getRandomCode();

    void addBatch(List<SolderPadMaterialPointDO> pointDo);
}
