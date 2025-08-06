package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class StatusBatchReq extends CommonRequest {

    @ApiModelProperty(value = "数据标识集合(ids)", required = true)
    private List<String> identifyingList;

    @ApiModelProperty(name = "status" , value = "状态")
    private String status;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notEmpty(identifyingList, "id不能为空");
    }
}
