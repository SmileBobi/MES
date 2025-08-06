package cn.com.pinai.core.bean.req;

import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel(value = "分页查询分页信息")
public abstract class PageQueryRequest extends QueryRequest {

    @ApiModelProperty(value = "每页数量", required = true, example = "10")
    private Long pageSize;

    @ApiModelProperty(value = "第几页", required = true, example = "1")
    private Long pageIndex;

    @ApiModelProperty(value = "排序依据")
    private String orderBy;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.nonNull(pageSize, "每页数量不能为空");
        ParamHelper.nonNull(pageIndex, "第几页不能为空");
    }
}
