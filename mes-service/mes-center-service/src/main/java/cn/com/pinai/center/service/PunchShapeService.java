package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.PunchShapeAddReq;
import cn.com.pinai.center.bean.entity.PunchShapeEntity;
import cn.com.pinai.center.bean.entity.PunchShapeQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface PunchShapeService {

    boolean checkOsp(PunchShapeAddReq req);

    boolean report(PunchShapeAddReq req);

    PageResult<PunchShapeEntity> pageQuery(PunchShapeQueryEntity queryEntity, PageQueryEntity pageQuery);

    List<PunchShapeEntity> listQuery(PunchShapeQueryEntity queryEntity);
}
