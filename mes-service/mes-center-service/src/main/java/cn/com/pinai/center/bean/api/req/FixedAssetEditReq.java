package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.CommonRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
@ApiModel(description = "固定资产表编辑入参")
public class FixedAssetEditReq extends CommonRequest {


    @ApiModelProperty(value = "")
    private Long id;


    @ApiModelProperty(value = "资产类别")
    private String type;


    @ApiModelProperty(value = "标签号")
    private String tagNum;


    @ApiModelProperty(value = "资产名称")
    private String name;


    @ApiModelProperty(value = "描述")
    private String description;


    @ApiModelProperty(value = "管理部门")
    private String department;


    @ApiModelProperty(value = "启用时间")
    private LocalDate enableDate;


}