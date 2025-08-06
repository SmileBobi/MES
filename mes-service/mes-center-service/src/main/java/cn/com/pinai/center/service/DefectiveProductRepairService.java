package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.DefectiveProductRepairEntity;
import cn.com.pinai.center.bean.entity.DefectiveProductRepairQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

public interface DefectiveProductRepairService {

    boolean add(DefectiveProductRepairEntity entity);

    PageResult<DefectiveProductRepairEntity> pageQuery(DefectiveProductRepairQueryEntity queryEntity, PageQueryEntity pageQuery);

    boolean delete(String id);

}
