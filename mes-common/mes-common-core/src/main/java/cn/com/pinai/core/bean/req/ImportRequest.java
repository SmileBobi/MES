package cn.com.pinai.core.bean.req;

import cn.com.pinai.core.constant.ImportTypeEnum;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelIgnore;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
public class ImportRequest extends CommonRequest {

    @ApiModelProperty(value = "用户编码", required = true)
    @ExcelIgnore
    private String userId;

    @ApiModelProperty(value = "用户名", required = true)
    @ExcelIgnore
    private String username;

    @ApiModelProperty(value = "导入类型", required = true)
    @ExcelIgnore
    private Integer importType;

    @Override
    public void checkInput() {
        super.checkInput();
//        ParamHelper.notBlank(userId, "用户编码不能为空");
        ParamHelper.nonNull(importType, "导入类型不能为空");
        ParamHelper.nonNull(ImportTypeEnum.getEnumByType(importType), "未知导入类型");
    }
}
