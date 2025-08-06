package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.PreProcessOrderRelationDelReq;
import cn.com.pinai.center.bean.api.resp.PreProcessOrderRelationOutput;
import cn.com.pinai.center.bean.entity.*;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

/**
* <p>
* cu标签 服务类
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
public interface PreProcessOrderRelationService {
    void add(PreProcessOrderRelationEntity preProcessOrderRelationEntity);


    PageResult<PreProcessOrderRelationEntity> pageQuery(PreProcessOrderRelationQueryEntity preProcessOrderRelationQueryEntity, PageQueryEntity  pageQueryEntity);

    /**
     * excel导入数据处理
     * @param entity
     * @return
     */
    Response importSave(PreProcessOrderRelationImportEntity entity);

    List<PreProcessOrderRelationEntity> listQuery(PreProcessOrderRelationQueryEntity preProcessOrderRelationQueryEntity);

    List<PreProcessOrderRelationOutput> listByOrderIds(List<String> orderIds);

    void delete(PreProcessOrderRelationDelReq preProcessOrderRelationDelReq);
}
