package cn.com.pinai.center.service;

import cn.com.pinai.center.bean.entity.CodeCheckEntity;
import cn.com.pinai.center.bean.entity.CodeCheckQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

/**
* <p>
* 喷码校验表 服务类
* </p>
*
* @author pinai
* @since 2025-04-19 08:26:19
*/
public interface CodeCheckService {
    void add(CodeCheckEntity codeCheckEntity);

    void edit(CodeCheckEntity codeCheckEntity);

    PageResult<CodeCheckEntity> pageQuery(CodeCheckQueryEntity codeCheckQueryEntity, PageQueryEntity
            pageQueryEntity);
}
