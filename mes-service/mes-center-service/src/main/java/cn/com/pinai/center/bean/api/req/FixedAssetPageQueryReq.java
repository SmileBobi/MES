package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "固定资产表分页查询入参")
public class FixedAssetPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "资产类别")
    private String type;


    @ApiModelProperty(value = "资产标签号")
    private String tagNum;


    @ApiModelProperty(value = "资产名称")
    private String name;


    @ApiModelProperty(value = "描述")
    private String description;


    @ApiModelProperty(value = "管理部门")
    private String department;


    @ApiModelProperty(value = "启用时间")
    private List<LocalDate> enableDate;

    @ApiModelProperty(value = "报工时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;

}