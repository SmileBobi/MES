package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.SizeTestDataEntity;
import cn.com.pinai.center.bean.entity.SizeTestDataQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.Date;
import java.util.List;

public interface SizeTestDataRepository {

    boolean add(SizeTestDataEntity sizeTestDataEntity);

    boolean addBatch(List<SizeTestDataEntity> entityList);

    PageResult<SizeTestDataEntity> pageQuery(SizeTestDataQueryEntity sizeTestDataQueryEntity, PageQueryEntity pageQueryEntity);

    boolean delete(String id);

    boolean edit(SizeTestDataEntity sizeTestDataEntity);

    SizeTestDataEntity getOneById(Long id);

    List<SizeTestDataEntity> getListByCreateTime(Date createTime);

    boolean editByCreateTime(Date createTime, Double max, Double min, Double sum, Double avg, Double r);

    List<SizeTestDataEntity> groupByCreateTime(String materialCode, String produceCode, String standard);
}
