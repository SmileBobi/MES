package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.BoxNumberManagementPageQueryReq;
import cn.com.pinai.center.bean.api.resp.BoxNumberManagementOutInfo;
import cn.com.pinai.center.bean.api.resp.WorkProcedureOutput;
import cn.com.pinai.center.bean.entity.BoxNumberManagementEntity;
import cn.com.pinai.center.bean.entity.BoxNumberManagementQueryEntity;
import cn.com.pinai.center.bean.entity.BoxNumberManagementUnbindEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;

import java.util.List;

public interface BoxNumberManagementService {

    void add(BoxNumberManagementEntity entity);

    void edit(BoxNumberManagementEntity entity);

    void updateBoxAllowedDate(BoxNumberManagementEntity entity);

    PageResult<BoxNumberManagementEntity> pageQuery(BoxNumberManagementQueryEntity entity, PageQueryEntity pageQuery);

    PageResult<BoxNumberManagementOutInfo> boxNumberManagementQuery(BoxNumberManagementPageQueryReq pageQueryReq);

    List<WorkProcedureOutput> getWorkProcedure(String boxNumber);

    Response unbind(BoxNumberManagementUnbindEntity unbindEntity);

    boolean unLock(String boxNumber);

    BoxNumberManagementEntity getOneByPackageCode(String packageCode);
}
