package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ProcessRouteDetailsEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteEntity;
import cn.com.pinai.center.bean.entity.ProcessRouteQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
*  数据操作层
* </p>
*
* @author 
* @since 2022-01-04 10:46:23
*/
public interface ProcessRouteRepository {

    boolean add(ProcessRouteEntity processRouteEntity);

    boolean edit(ProcessRouteEntity processRouteEntity);

    PageResult<ProcessRouteEntity> pageQuery(ProcessRouteQueryEntity processRouteQueryEntity, PageQueryEntity pageQueryEntity);

    List<ProcessRouteEntity> list(ProcessRouteQueryEntity processRouteQueryEntity);

    ProcessRouteEntity getProcessRouteByMaterialCode(String materialCode);

    ProcessRouteEntity getById(Long id);

    boolean updateProcessRoute(ProcessRouteEntity processRouteEntity);

    boolean delProcessRoute(Long id);

    ProcessRouteEntity getByMaterialCode(String materialCode);

    ProcessRouteDetailsEntity getDetailsByMaterialCode(String materialCode);
}