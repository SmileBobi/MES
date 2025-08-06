package ${repositoryPackage};

import ${entityClassPackage}.${entityClassName};
import ${queryEntityPackage}.${queryEntityName};
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import java.util.List;
/**
* <p>
* ${table.comment!} 数据操作层
* </p>
*
* @author ${author}
* @since ${date}
*/
public interface ${repositoryClassName} {

    boolean add(${entityClassName} ${entityClassName ? uncap_first});

    boolean edit(${entityClassName} ${entityClassName ? uncap_first});

    PageResult<${entityClassName}> pageQuery(${queryEntityName} ${queryEntityName ? uncap_first}, PageQueryEntity pageQueryEntity);

    List<${entityClassName}> list(${queryEntityName} ${queryEntityName ? uncap_first});
}