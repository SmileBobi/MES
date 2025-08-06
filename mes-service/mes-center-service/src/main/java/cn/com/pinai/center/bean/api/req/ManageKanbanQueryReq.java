package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.constant.OkNgEnum;
import cn.com.pinai.center.constant.ReportResponseCode;
import cn.com.pinai.center.enums.ManageKanbanTimeTypeEnum;
import cn.com.pinai.center.enums.ManageKanbanTypeEnum;
import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.Assert;
import cn.com.pinai.user.enums.CCDOperationTypeEnum;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "管理层看板查询入参")
public class ManageKanbanQueryReq extends CommonRequest {

    @ApiModelProperty("管理层看板查询类型")
    @NotBlank(message = "管理层看板查询类型不能为空")
    @NotNull(message = "管理层看板查询类型不能为空")
    private String manageKanbanQueryType;

    @ApiModelProperty("时间查询类型")
    @NotBlank(message = "时间查询类型不能为空")
    @NotNull(message = "时间查询类型不能为空")
    private String timeQueryType;

    @ApiModelProperty(value = "日历时间区间")
    private List<Date> timeInterval;

    @Override
    public void checkInput() {
        super.checkInput();
        ManageKanbanTypeEnum enumByType = ManageKanbanTypeEnum.getEnumByType(this.manageKanbanQueryType);
        Assert.notNull(enumByType, ReportResponseCode.MANAGE_KANBAN_TYPE_ERROR, this.manageKanbanQueryType);
        ManageKanbanTimeTypeEnum enumByCode = ManageKanbanTimeTypeEnum.getEnumByType(this.timeQueryType);
        Assert.notNull(enumByCode,ReportResponseCode.MANAGE_KANBAN_TIME_TYPE_ERROR,this.timeQueryType);
    }
}