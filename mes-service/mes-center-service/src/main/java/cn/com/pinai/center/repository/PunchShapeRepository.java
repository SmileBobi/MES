package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.PunchShapeEntity;
import cn.com.pinai.center.bean.entity.PunchShapeQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface PunchShapeRepository {

    boolean add(PunchShapeEntity entity);

    boolean addBatch(List<PunchShapeEntity> list);

    boolean edit(PunchShapeEntity entity);

    boolean delete(String id);

    PageResult<PunchShapeEntity> pageQuery(PunchShapeQueryEntity queryEntity, PageQueryEntity pageQueryEntity);

    List<PunchShapeEntity> listQuery(PunchShapeQueryEntity queryEntity);

    PunchShapeEntity getOneByTurnoverLabel(String filmTurnoverLabel);

    List<PunchShapeEntity> listByConditions(String orderId, String materialCode);

    boolean updateUseNum(String filmTurnoverLabel, Integer turnoverQuantity);
}
