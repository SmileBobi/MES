package cn.com.pinai.log.repository;

import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.log.bean.entity.UacLogEntity;
import cn.com.pinai.log.bean.entity.UacLogQueryEntity;

import java.util.List;
/**
* <p>
* 日志表 数据操作层
* </p>
*
* @author linpl
* @since 2022-01-19 21:02:32
*/
public interface UacLogRepository {

    void add(UacLogEntity uacLogEntity);

    PageResult<UacLogEntity> pageQuery(UacLogQueryEntity uacLogQueryEntity, PageQueryEntity pageQueryEntity);

    boolean dataBaseSave(UacLogEntity uacLogEntity);
}