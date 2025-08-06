package ${package.Service};

import ${entityClassPackage}.${entityClassName};
import ${queryEntityPackage}.${queryEntityName};
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import ${superServiceClassPackage};

/**
* <p>
* ${table.comment!} 服务类
* </p>
*
* @author ${author}
* @since ${date}
*/
public interface ${table.serviceName}  {
    void add(${entityClassName} ${entityClassName? uncap_first});

    void edit(${entityClassName} ${entityClassName? uncap_first});

    PageResult<${entityClassName}> pageQuery(${queryEntityName} ${queryEntityName? uncap_first}, PageQueryEntity
            pageQueryEntity);
}
