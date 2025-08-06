package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.WorkshopEntity;
import cn.com.pinai.center.bean.entity.WorkshopQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

public interface WorkshopRepository {

    void add(WorkshopEntity workshopEntity);

    void edit(WorkshopEntity workshopEntity);

    boolean delete(String labelId);

    PageResult<WorkshopEntity> pageQuery(WorkshopQueryEntity workshopQueryEntity, PageQueryEntity pageQueryEntity);

    List<WorkshopEntity> allWorkshop();

    Boolean getResultByFactoryId(String factoryId);

    WorkshopEntity getEntityByWorkshopId(String workshopId);

    Boolean editStatus(String workshopId,Integer status);

    Boolean review(String workshopId);

    Boolean againstReview(String workshopId);
}
