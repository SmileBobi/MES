package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
@ApiModel(description = "分页查询入参")
public class PackageTransferPageQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "单据编号")
    private String transferCode;


    @ApiModelProperty(value = "新箱号")
    private String newPackage;


    @ApiModelProperty(value = "旧箱号")
    private String oldPackage;


    @ApiModelProperty(value = "物料产品编码 / 产品序列号")
    private String materialProductionCode;


    @ApiModelProperty(value = "物料编码 / 料号")
    private String newMaterialCode;


    @ApiModelProperty(value = "状态:已审核、未审核")
    private Integer status;

    @ApiModelProperty(value = "报工时间区间")
    private List<Date> createTimeInterval;

    @ApiModelProperty(value = "创建人昵称")
    private String createNickname;
}