package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "生产看板配置表分页查询入参")
public class ProductionKanbanPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;

    @ApiModelProperty(value = "看板日期（对应考勤日期）")
    private LocalDate kanbanDate;

    @ApiModelProperty(value = "创建时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人")
    private String createUserNickname;
}