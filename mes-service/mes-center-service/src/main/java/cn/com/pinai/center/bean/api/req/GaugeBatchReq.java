package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.core.helper.ParamHelper;
import cn.com.pinai.core.helper.RegularHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
@ApiModel(description = "编辑入参")
public class GaugeBatchReq extends CommonRequest {

    @ApiModelProperty(value = "数据标识集合(治具编号)", required = true)
    private List<String> identifyingList;

    @ApiModelProperty(value = "使用次数", required = true)
    private Integer useCount;

    @ApiModelProperty(value = "治/模具类别")
    private String category;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notEmpty(identifyingList, "治具编码不能为空");
        ParamHelper.nonNull(useCount, "次数不能为空");
        Assert.isTrue(RegularHelper.checkPositiveInteger(useCount.toString()), ReportResponseCode.REPORT_COUNT_CYCLE_ERROR);
    }
}