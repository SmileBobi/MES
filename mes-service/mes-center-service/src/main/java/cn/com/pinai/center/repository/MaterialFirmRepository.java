package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.MaterialFirmEntity;
import cn.com.pinai.center.bean.entity.MaterialFirmQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface MaterialFirmRepository {

    boolean add(MaterialFirmEntity MaterialFirmEntity);

    PageResult<MaterialFirmEntity> pageQuery(MaterialFirmQueryEntity MaterialFirmQueryEntity, PageQueryEntity pageQueryEntity);

    boolean delete(String id);

    boolean edit(MaterialFirmEntity MaterialFirmEntity);

    MaterialFirmEntity getOneById(Long id);

    List<MaterialFirmEntity> listByMaterialCode(String materialCode);

    MaterialFirmEntity getOne(String materialCode, String firm);

    List<MaterialFirmEntity> listAllFirms();
}
