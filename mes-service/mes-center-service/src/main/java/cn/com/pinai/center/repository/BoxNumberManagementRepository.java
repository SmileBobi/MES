package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.BoxNumberManagementEntity;
import cn.com.pinai.center.bean.entity.BoxNumberManagementQueryEntity;
import cn.com.pinai.center.bean.entity.BoxNumberManagementUnbindEntity;
import cn.com.pinai.center.bean.entity.MaterialProduceReportEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface BoxNumberManagementRepository {

    void add(BoxNumberManagementEntity entity);

    void edit(BoxNumberManagementEntity entity);

    PageResult<BoxNumberManagementEntity> pageQuery(BoxNumberManagementQueryEntity entity, PageQueryEntity pageQueryEntity);

    PageResult<BoxNumberManagementEntity> boxNumberManagementPageQuery(BoxNumberManagementQueryEntity materialQueryEntity);

    List<MaterialProduceReportEntity> getMaterialDate(String boxNumber);

    BoxNumberManagementEntity getOneByPackageCode(String packageCode);

    BoxNumberManagementEntity getOneById(Long id);

    void unbind(BoxNumberManagementUnbindEntity unbindEntity);

    /**
     *
     * @param boxNumber
     * @return
     */
    boolean unLock(String boxNumber);
}
