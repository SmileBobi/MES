package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.api.resp.ProcessConditionControlOutput;
import cn.com.pinai.center.bean.entity.ProcessConditionControlEntity;
import cn.com.pinai.center.bean.entity.ProcessConditionControlQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 制程条件管制 服务类
* </p>
*
* @author pinai
* @since 2024-06-11 17:16:26
*/
public interface ProcessConditionControlService {
    void add(ProcessConditionControlEntity processConditionControlEntity);

    void edit(ProcessConditionControlEntity processConditionControlEntity);

    PageResult<ProcessConditionControlEntity> pageQuery(ProcessConditionControlQueryEntity processConditionControlQueryEntity, PageQueryEntity
            pageQueryEntity);

    Boolean deleteById(Long id);

    List<ProcessConditionControlEntity> queryAllCheckData(String materialCode, String workProcedureCode);
}
