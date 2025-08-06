package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 物料TCO型号对照查询请求
 *
 * @author pinai
 */
@Data
@ApiModel(value = "物料TCO型号对照查询入参")
public class MaterialModelComparisonQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "物料编码")
    private String code;

    @ApiModelProperty(value = "物料名称")
    private String name;

    @ApiModelProperty(value = "单据状态")
    private Integer billState;

    @ApiModelProperty(value = "TCO型号")
    private String model;
}
