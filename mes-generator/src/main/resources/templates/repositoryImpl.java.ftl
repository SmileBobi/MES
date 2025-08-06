package ${repositoryImplPackage};

import ${entityClassPackage}.${entityClassName};
import ${queryEntityPackage}.${queryEntityName};
import ${repositoryPackage}.${repositoryClassName};
import ${package.Entity}.${entity};
import ${package.Mapper}.${table.mapperName};
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.service.helper.MybatisQueryHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Repository;
import javax.annotation.Resource;
import java.util.List;
import ${converterPackage}.${converterClassName};

/**
* <p>
    * ${table.comment!} 数据操作层
    * </p>
*
* @author ${author}
* @since ${date}
*/
@Repository
public class ${repositoryImplClassName}  extends ServiceImpl<${table.mapperName}, ${entity}> implements
${repositoryClassName} {

    @Resource
    private ${converterClassName} ${converterClassName? uncap_first};

    @Override
    public boolean add(${entityClassName} ${entityClassName ? uncap_first}) {
        ${entity} ${entity? uncap_first} = ${converterClassName? uncap_first}.entityToDo
(${entityClassName ?
uncap_first});
        return super.save(${entity? uncap_first});
    }

    @Override
    public boolean edit(${entityClassName} ${entityClassName ? uncap_first}) {
        LambdaUpdateWrapper<${entity}> updateWrapper = Wrappers.lambdaUpdate();
        // TODO:修改项
        return super.update(new ${entity}(), updateWrapper);
    }

    @Override
    public PageResult<${entityClassName}> pageQuery(${queryEntityName} ${queryEntityName ? uncap_first},
PageQueryEntity pageQueryEntity) {
        LambdaQueryWrapper<${entity}> queryWrapper = MybatisQueryHelper.buildQueryWrapper(${queryEntityName ? uncap_first});
        Page<${entity}> page = new Page<>(pageQueryEntity.getPageIndex(), pageQueryEntity.getPageSize());
        return ${converterClassName? uncap_first}.pageDoToPageEntity(super.page(page, queryWrapper));
    }

    @Override
    public List<${entityClassName}> list(${queryEntityName} ${queryEntityName ? uncap_first}) {
        LambdaQueryWrapper<${entity}> queryWrapper = MybatisQueryHelper.buildQueryWrapper(${queryEntityName ? uncap_first});
        return ${converterClassName? uncap_first}.dosToEntities(super.list(queryWrapper));
    }
}