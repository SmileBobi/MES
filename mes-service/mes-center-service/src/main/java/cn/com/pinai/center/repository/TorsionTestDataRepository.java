package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.api.req.TorsionTestDataAddReq;
import cn.com.pinai.center.bean.entity.TorsionTestDataEntity;
import cn.com.pinai.center.bean.entity.TorsionTestDataQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.Date;
import java.util.List;

public interface TorsionTestDataRepository {

    boolean add(TorsionTestDataEntity torsionTestDataEntity);

    boolean addBatch(List<TorsionTestDataEntity> entityList);

    PageResult<TorsionTestDataEntity> pageQuery(TorsionTestDataQueryEntity torsionTestDataQueryEntity, PageQueryEntity pageQueryEntity);

    boolean delete(String id);

    boolean edit(TorsionTestDataEntity torsionTestDataEntity);

    TorsionTestDataEntity getOneById(Long id);

    List<TorsionTestDataEntity> getListByCreateTime(Date createTime);

    boolean editByCreateTime(Date createTime, Double max, Double min, Double sum, Double avg, Double r);

    Boolean checkRepeatData(String classes, List<Date> dateInterval, TorsionTestDataAddReq torsionTestDataAddReq);
}
