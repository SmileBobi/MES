package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.CustomOutInfo;
import cn.com.pinai.center.bean.entity.CustomEntity;
import cn.com.pinai.center.bean.entity.CustomImportEntity;
import cn.com.pinai.center.bean.entity.CustomQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface CustomService {

    void add(CustomEntity customEntity);

    PageResult<CustomEntity> pageQuery(CustomQueryEntity customQueryEntity, PageQueryEntity pageQuery);

    /**
     * 查询所有客户
     * @return
     */
    List<CustomOutInfo> customQueryAll();

    void delete(String code);

    /**
     * excel导入
     * @param entity
     * @return
     */
    Response importSave(CustomImportEntity entity);

    void audit(String customId);

    void cancelAudit(String customId);

    void edit(CustomEntity customEntity);
}
