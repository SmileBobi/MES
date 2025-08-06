package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.OspAddReq;
import cn.com.pinai.center.bean.entity.OspEntity;
import cn.com.pinai.center.bean.entity.OspQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface OspService {

    boolean checkHotPressing(OspAddReq req);

    boolean report(OspAddReq req);

    PageResult<OspEntity> pageQuery(OspQueryEntity queryEntity, PageQueryEntity pageQuery);

    List<OspEntity> listQuery(OspQueryEntity queryEntity);
}
