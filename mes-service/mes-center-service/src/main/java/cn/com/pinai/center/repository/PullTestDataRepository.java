package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.PullTestDataEntity;
import cn.com.pinai.center.bean.entity.PullTestDataQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.Date;
import java.util.List;

public interface PullTestDataRepository {

    boolean add(PullTestDataEntity pullTestDataEntity);

    boolean addBatch(List<PullTestDataEntity> entityList);

    PageResult<PullTestDataEntity> pageQuery(PullTestDataQueryEntity pullTestDataQueryEntity, PageQueryEntity pageQueryEntity);

    boolean delete(String id);

    boolean edit(PullTestDataEntity pullTestDataEntity);

    PullTestDataEntity getOneById(Long id);

    List<PullTestDataEntity> getListByCreateTime(Date createTime);

    boolean editByCreateTime(Date createTime, Double max, Double min, Double sum, Double avg, Double r);

    List<PullTestDataEntity> groupByCreateTime(String materialCode, String produceCode, String standardName);
}
