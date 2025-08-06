package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.HotPressingEntity;
import cn.com.pinai.center.bean.entity.HotPressingQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface HotPressingRepository {

    boolean add(HotPressingEntity hotPressingEntity);

    boolean addBatch(List<HotPressingEntity> list);

    boolean edit(HotPressingEntity hotPressingEntity);

    boolean delete(String id);

    PageResult<HotPressingEntity> pageQuery(HotPressingQueryEntity hotPressingQueryEntity, PageQueryEntity pageQueryEntity);

    List<HotPressingEntity> listQuery(HotPressingQueryEntity hotPressingQueryEntity);

    HotPressingEntity getOneByTurnoverLabel(String filmApplicationLabel);

    List<HotPressingEntity> listByConditions(String orderId, String materialCode);

    boolean updateUseCount(HotPressingEntity hotPressingEntity);
}
