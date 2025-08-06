package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.WorkshopEntity;
import cn.com.pinai.center.bean.entity.WorkshopQueryEntity;
import cn.com.pinai.core.bean.entity.BatchEntity;
import cn.com.pinai.core.bean.entity.BatchHandleEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.req.BatchRequest;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
 * 车间服务
 *
 * @author pinai
 * @date 2021/12/17
 */
public interface WorkshopServiceI {

    void add(WorkshopEntity workshopEntity);

    void edit(WorkshopEntity workshopEntity);

    boolean delete(String labelId);

    PageResult<WorkshopEntity> pageQuery(WorkshopQueryEntity workshopQueryEntity, PageQueryEntity pageQueryEntity);

    List<WorkshopEntity> allWorkshop();
}
