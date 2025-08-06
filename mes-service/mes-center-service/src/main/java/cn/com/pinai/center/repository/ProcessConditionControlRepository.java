package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.ProcessConditionControlEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 制程条件管制 数据操作层
* </p>
*
* @author pinai
* @since 2024-06-11 17:16:26
*/
public interface ProcessConditionControlRepository {

    boolean add(ProcessConditionControlEntity processConditionControlEntity);

    boolean edit(ProcessConditionControlEntity processConditionControlEntity);

    PageResult<ProcessConditionControlEntity> pageQuery(ProcessConditionControlQueryEntity processConditionControlQueryEntity, PageQueryEntity pageQueryEntity);

    List<ProcessConditionControlEntity> list(ProcessConditionControlQueryEntity processConditionControlQueryEntity);

    Boolean deleteById(Long id);

    List<ProcessConditionControlEntity> queryAllCheckData(String materialCode, String workProcedureCode);
}