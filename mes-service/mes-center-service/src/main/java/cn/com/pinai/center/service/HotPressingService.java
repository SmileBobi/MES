package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.req.HotPressingAddReq;
import cn.com.pinai.center.bean.entity.HotPressingEntity;
import cn.com.pinai.center.bean.entity.HotPressingQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface HotPressingService {

    boolean checkFilmApplication(HotPressingAddReq req);

    boolean report(HotPressingAddReq req);

    PageResult<HotPressingEntity> pageQuery(HotPressingQueryEntity hotPressingQueryEntity, PageQueryEntity pageQuery);

    List<HotPressingEntity> listQuery(HotPressingQueryEntity hotPressingQueryEntity);
}
