package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 物料查询请求
 *
 * @author pinai
 * @date 2021/12/16
 */
@Data
@ApiModel(value = "物料查询入参")
public class MaterialQueryReq extends PageQueryRequest {

    @ApiModelProperty(value = "物料编码")
    private String code;

    @ApiModelProperty(value = "物料名称")
    private String name;

    @ApiModelProperty(value = "单据状态")
    private Integer billState;

    @ApiModelProperty(value = "是否锁定")
    private String isLock;
}
