package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class MarkingBatchReq extends CommonRequest {

    @ApiModelProperty(value = "数据标识集合(序列号集合)", required = true)
    private List<String> identifyingList;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notEmpty(identifyingList, "序列号不能为空");
    }
}
