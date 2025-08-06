package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 制程条件管制 服务类
* </p>
*
* @author pinai
* @since 2024-06-12 10:59:07
*/
public interface ProcessConditionControlRecordsService {
    void add(ProcessConditionControlRecordsEntity processConditionControlRecordsEntity);

    void edit(ProcessConditionControlRecordsEntity processConditionControlRecordsEntity);

    PageResult<ProcessConditionControlRecordsEntity> pageQuery(ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity, PageQueryEntity
            pageQueryEntity);

    List<ProcessConditionControlRecordsEntity> queryList(ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity);
}
