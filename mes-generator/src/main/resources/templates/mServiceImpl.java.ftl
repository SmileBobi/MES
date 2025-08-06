package ${package.ServiceImpl};

import ${package.Service}.${table.serviceName};
import ${entityClassPackage}.${entityClassName};
import ${queryEntityPackage}.${queryEntityName};
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import org.springframework.stereotype.Service;
import ${repositoryPackage}.${repositoryClassName};
import javax.annotation.Resource;

/**
* <p>
* ${table.comment!} 服务实现类
* </p>
*
* @author ${author}
* @since ${date}
*/
@Service
public class ${table.serviceImplName} implements ${table.serviceName} {

    @Resource
    private ${repositoryClassName} ${repositoryClassName? uncap_first};

    @Override
    public void add(${entityClassName} ${entityClassName? uncap_first}) {
        // TODO:校验重复、生成序列号
        ${repositoryClassName? uncap_first}.add(${entityClassName? uncap_first});
    }

    @Override
    public void edit(${entityClassName} ${entityClassName? uncap_first}) {
        ${repositoryClassName? uncap_first}.edit(${entityClassName? uncap_first});
    }

    @Override
    public PageResult<${entityClassName}> pageQuery(${queryEntityName} ${queryEntityName? uncap_first}, PageQueryEntity
    pageQueryEntity) {
        return ${repositoryClassName? uncap_first}.pageQuery(${queryEntityName? uncap_first}, pageQueryEntity);
    }

}