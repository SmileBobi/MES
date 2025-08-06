package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.Date;
import java.util.List;

/**
 * @author sw
 * @date 2022/4/27 11:29
 */
@Data
public class ManageKanbanQueryEntity {

    @ApiModelProperty("管理层看板查询类型")
    private String manageKanbanQueryType;

    @ApiModelProperty("时间查询类型")
    private String timeQueryType;

    @ApiModelProperty(value = "日历时间区间")
    private List<Date> timeInterval;

}
