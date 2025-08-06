package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.DefectiveProductRepairEntity;
import cn.com.pinai.center.bean.entity.DefectiveProductRepairQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface DefectiveProductRepairRepository {

    boolean add(DefectiveProductRepairEntity entity);

    PageResult<DefectiveProductRepairEntity> pageQuery(DefectiveProductRepairQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    boolean delete(String id);

}
