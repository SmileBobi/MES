package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.TargetYieldEntity;
import cn.com.pinai.center.bean.entity.TargetYieldQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
* 目标产量表 数据操作层
* </p>
*
* @author linpl
* @since 2022-03-10 10:08:01
*/
public interface TargetYieldRepository {

    boolean add(TargetYieldEntity targetYieldEntity);

    boolean edit(TargetYieldEntity targetYieldEntity);

    PageResult<TargetYieldEntity> pageQuery(TargetYieldQueryEntity targetYieldQueryEntity, PageQueryEntity pageQueryEntity);

    List<TargetYieldEntity> list(TargetYieldQueryEntity targetYieldQueryEntity);

    TargetYieldEntity getByEntity(TargetYieldEntity targetYieldEntity);

    TargetYieldEntity getOne(String yieldId);

    boolean delete(String yieldId);

    boolean audit(String yieldId);

    boolean cancelAudit(String yieldId);

    TargetYieldEntity detail(TargetYieldQueryEntity targetYieldQueryEntity);
}