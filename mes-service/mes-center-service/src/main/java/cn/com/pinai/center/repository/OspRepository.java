package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.OspEntity;
import cn.com.pinai.center.bean.entity.OspQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface OspRepository {

    boolean add(OspEntity entity);

    boolean addBatch(List<OspEntity> list);

    boolean edit(OspEntity entity);

    boolean delete(String id);

    PageResult<OspEntity> pageQuery(OspQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    List<OspEntity> listQuery(OspQueryEntity queryEntity);

    OspEntity getOneByTurnoverLabel(String filmApplicationLabel);

    List<OspEntity> listByConditions(String orderId, String materialCode);

    boolean updateUseCount(OspEntity entity);
}
