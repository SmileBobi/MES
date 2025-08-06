package ${package.Controller};


import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;
import ${addReqPackage}.${addReqClassName};
import ${editReqPackage}.${editReqClassName};
import ${package.Service}.${table.serviceName};
import ${pageQueryPackage}.${pageQueryReqClassName};
import ${outputPackage}.${outputName};
import ${entityClassPackage}.${entityClassName};
import ${queryEntityPackage}.${queryEntityName};
import ${converterPackage}.${converterClassName};
import cn.com.pinai.core.bean.entity.PageQueryEntity;
import cn.com.pinai.core.bean.resp.PageResult;
import cn.com.pinai.core.bean.resp.Response;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;

/**
* <p>
* ${table.comment!} 前端控制器
* </p>
*
* @author ${author}
* @since ${date}
*/
@RestController
// TODO:定义requestMapping
@RequestMapping("")
// TODO:定义API
@Api(tags = "")
public class ${table.controllerName} {

    @Resource
    private ${table.serviceName} ${table.serviceName? uncap_first};
    @Resource
    private ${converterClassName} ${converterClassName? uncap_first};

    @ApiOperation(value = "新增")
    @PostMapping(value = "add")
    public Response add(@RequestBody @Validated ${addReqClassName} ${addReqClassName? uncap_first}) {
        ${entityClassName} ${entityClassName? uncap_first} = ${converterClassName? uncap_first}.${entity? uncap_first}AddToEntity
(${addReqClassName? uncap_first});
        ${table.serviceName? uncap_first}.add(${entityClassName? uncap_first});
        return Response.OK_VOID;
    }

    @ApiOperation(value = "编辑")
    @PostMapping(value = "edit")
    public Response edit(@RequestBody @Validated ${editReqClassName} ${editReqClassName? uncap_first}) {
        ${entityClassName} ${entityClassName? uncap_first} = ${converterClassName? uncap_first}.${entity?
uncap_first}EditToEntity(${editReqClassName? uncap_first});
        ${table.serviceName? uncap_first}.edit(${entityClassName? uncap_first});
        return Response.OK_VOID;
    }

    @ApiOperation(value = "分页查询")
    @PostMapping(value = "pageQuery")
    public Response<PageResult<${outputName}>> pageQuery(@RequestBody @Validated ${pageQueryReqClassName}
${pageQueryReqClassName? uncap_first}) {
        ${queryEntityName} ${queryEntityName? uncap_first} = ${converterClassName? uncap_first}.${entity? uncap_first}QueryToEntity(${pageQueryReqClassName? uncap_first});
        PageQueryEntity pageQueryEntity = new PageQueryEntity(${pageQueryReqClassName? uncap_first}.getPageIndex(), ${pageQueryReqClassName? uncap_first}.getPageSize());
        PageResult<${entityClassName}> pageResult = ${table.serviceName? uncap_first}.pageQuery(${queryEntityName? uncap_first},
pageQueryEntity);
        PageResult<${outputName}> result = ${converterClassName? uncap_first}.pageEntityToPageOut(pageResult);
                return Response.ok(result);
        }

}