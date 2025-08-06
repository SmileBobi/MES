package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.center.bean.entity.GaugeFileDetailsEntity;
import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Data
@ApiModel(description = "新增入参")
public class GaugeMaintenanceRecordAddReq extends CommonRequest {

    @ApiModelProperty(value = "治具编号")
    @NotBlank(message = "治具编号不能为空")
    @NotNull(message = "治具编号不能为空")
    private String gaugeCode;

    @ApiModelProperty(value = "治具名称")
    @NotBlank(message = "治具名称不能为空")
    @NotNull(message = "治具名称不能为空")
    private String gaugeName;

    @ApiModelProperty(value = "维修内容")
    private String content;

    @ApiModelProperty(value = "维修内容id")
    @NotNull(message = "维修内容id不能为空")
    private List<Integer> contentIds;

    @ApiModelProperty(value = "维修结果【1-OK;0-NG】")
    private String result;

    @ApiModelProperty(value = "治具相关文件详细")
    private GaugeFileDetailsEntity fileDetailsEntity;

}