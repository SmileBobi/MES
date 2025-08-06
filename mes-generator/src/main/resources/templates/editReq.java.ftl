package ${editReqPackage};

import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "${table.comment!}编辑入参")
public class ${editReqClassName} extends CommonRequest {

<#list table.fields as field>

    @ApiModelProperty(value = "${field.comment!}")
    private ${field.propertyType} ${field.propertyName};

</#list>
<#------------  END 字段循环遍历  ---------->

}