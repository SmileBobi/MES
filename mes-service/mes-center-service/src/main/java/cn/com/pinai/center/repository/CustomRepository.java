package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.CustomEntity;
import cn.com.pinai.center.bean.entity.CustomImportEntity;
import cn.com.pinai.center.bean.entity.CustomQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface CustomRepository {

    void add(CustomEntity customEntity);


    PageResult<CustomEntity> pageQuery(CustomQueryEntity customQueryEntity, PageQueryEntity pageQueryEntity);

    CustomEntity getOne(String code);

    CustomEntity getOneByCustomId(String customId);

    List<CustomEntity> customQueryAll();

    void delete(String customId);

    CustomEntity getByCode(String code);

    boolean editImport(CustomImportEntity entity);

    boolean addImport(CustomImportEntity entity);

    boolean audit(String code);

    boolean cancelAudit(String code);

    boolean edit(CustomEntity customEntity);
}
