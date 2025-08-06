package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.UacLogEntity;
import cn.com.pinai.center.bean.entity.UacLogQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 日志表 服务类
* </p>
*
* @author linpl
* @since 2022-01-19 21:02:32
*/
public interface UacLogService  {
    PageResult<UacLogEntity> pageQuery(UacLogQueryEntity uacLogQueryEntity, PageQueryEntity
            pageQueryEntity);
    List<UacLogEntity> listQuery(UacLogQueryEntity uacLogQueryEntity);
}
