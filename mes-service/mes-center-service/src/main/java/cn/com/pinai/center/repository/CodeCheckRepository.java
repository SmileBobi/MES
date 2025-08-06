package cn.com.pinai.center.repository;

import cn.com.pinai.center.bean.entity.CodeCheckEntity;
import cn.com.pinai.center.bean.entity.CodeCheckQueryEntity;
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;

import java.util.List;

/**
* <p>
* 喷码校验表 数据操作层
* </p>
*
* @author pinai
* @since 2025-04-19 08:26:19
*/
public interface CodeCheckRepository {

    boolean add(CodeCheckEntity codeCheckEntity);

    boolean edit(CodeCheckEntity codeCheckEntity);

    PageResult<CodeCheckEntity> pageQuery(CodeCheckQueryEntity codeCheckQueryEntity, PageQueryEntity pageQueryEntity);

    List<CodeCheckEntity> list(CodeCheckQueryEntity codeCheckQueryEntity);

    CodeCheckEntity getByMaterialCode(String materialCode);
}