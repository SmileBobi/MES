package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.dataobject.ProcessConditionControlRecordsDO;
import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlRecordsQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 制程条件管制 数据操作层
* </p>
*
* @author pinai
* @since 2024-06-12 10:59:07
*/
public interface ProcessConditionControlRecordsRepository {

    boolean add(List<ProcessConditionControlRecordsDO> dos);

    boolean edit(ProcessConditionControlRecordsEntity processConditionControlRecordsEntity);

    PageResult<ProcessConditionControlRecordsEntity> pageQuery(ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity, PageQueryEntity pageQueryEntity);

    List<ProcessConditionControlRecordsEntity> list(ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity);

    List<ProcessConditionControlRecordsEntity> groupByCheckTime(ProcessConditionControlRecordsQueryEntity processConditionControlRecordsQueryEntity);
}