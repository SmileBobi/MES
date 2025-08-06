package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.ProcessRouteHandleReq;
import cn.com.pinai.center.bean.entity.ProcessRouteEditEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteImportEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import cn.com.pinai.user.api.resp.HandleResultOutInfo;

import java.util.ArrayList;
import java.util.List;

/**
* <p>
*  服务类
* </p>
*
* @author 
* @since 2022-01-04 10:46:23
*/
public interface ProcessRouteService {
    void add(ProcessRouteEntity processRouteEntity);

    Response edit(ProcessRouteEditEntity processRouteEditEntity);

    PageResult<ProcessRouteEntity> pageQuery(ProcessRouteQueryEntity processRouteQueryEntity, PageQueryEntity
            pageQueryEntity);

    HandleResultOutInfo handleProcessRoute(ProcessRouteHandleReq processRouteHandleReq);

    Response<String> importSave(List<ProcessRouteImportEntity> entities, Integer importType);

    ProcessRouteEntity detail(String materialCode);
}
