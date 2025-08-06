package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.CodeRepaintEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel(description = "序列号重绘表删除入参")
public class CodeRepaintDeleteReq extends CommonRequest {

    @ApiModelProperty(value = "ID")
    @NotNull(message = "物料ID不能为空")
    private List<CodeRepaintEntity> codeRepaints;

}