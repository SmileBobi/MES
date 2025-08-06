package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.TargetYieldEntity;
import cn.com.pinai.center.bean.entity.TargetYieldQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* <p>
* 目标产量表 服务类
* </p>
*
* @author linpl
* @since 2022-03-10 10:08:01
*/
public interface TargetYieldService  {
    void add(TargetYieldEntity targetYieldEntity);

    void edit(TargetYieldEntity targetYieldEntity);

    PageResult<TargetYieldEntity> pageQuery(TargetYieldQueryEntity targetYieldQueryEntity, PageQueryEntity
            pageQueryEntity);

    void delete(String yieldId);

    void audit(String yieldId);

    void cancelAudit(String yieldId);

    TargetYieldEntity detail(TargetYieldQueryEntity targetYieldQueryEntity);
}
