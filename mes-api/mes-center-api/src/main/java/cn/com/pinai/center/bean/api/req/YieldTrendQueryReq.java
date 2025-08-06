package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.DateHelper;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.List;

@Data
@ApiModel("良率趋势请求")
public class YieldTrendQueryReq extends CommonRequest {

    @ApiModelProperty(value = "料号")
    @NotNull( message ="料号不能为空")
    @NotBlank( message ="料号不能为空")
    private String materialCode;

    @ApiModelProperty(value = "工序编码")
    @NotNull( message ="工序不能为空")
    @NotBlank( message ="工序不能为空")
    private String workProcedureCode;

    @ApiModelProperty(value = "日期区间")
    private List<Date> createTimeInterval;

    @Override
    public void checkInput() {
        super.checkInput();
        long days = ChronoUnit.DAYS.between(DateHelper.asLocalDateTime(createTimeInterval.get(0)), DateHelper.asLocalDateTime(createTimeInterval.get(1)));
        ParamHelper.isTrue(days < 15, "查询时间间隔不能超过15天");
    }
}
