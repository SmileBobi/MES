package cn.com.pinai.core.bean.req;

import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ApiModel(value = "批量导入请求入参")
public class BatchImportRequest<T> extends CommonRequest {

    @ApiModelProperty(value = "导入数据列表", required = true)
    private List<T> data;

    @ApiModelProperty(value = "导入类型", required = true, example = "0")
    private Integer importType;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notEmpty(data, "导入数据不能为空");
        ParamHelper.nonNull(importType, "导入类型不能为空");
        ParamHelper.nonNull(ImportTypeEnum.getEnumByType(importType), "未知导入类型");
    }
}
