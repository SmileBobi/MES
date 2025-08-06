package cn.com.pinai.center.bean.api.req;

import cn.com.pinai.core.bean.req.PageQueryRequest;
import cn.com.pinai.core.constant.CommonOutput;

import cn.com.pinai.core.bean.req.CommonRequest;
import cn.com.pinai.core.helper.ParamHelper;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "物料产品表")
public class MaterialProductPageQueryReq extends PageQueryRequest {


    @ApiModelProperty(value = "")
    private Integer id;


    @ApiModelProperty(value = "物料产品编码")
    private String materialProductCode;


    @ApiModelProperty(value = "物料编码")
    private String materialCode;


    @ApiModelProperty(value = "订单ID")
    private String orderId;


    @ApiModelProperty(value = "当前工序编码")
    private String currentProcedure;


    @ApiModelProperty(value = "包装箱类型 / 箱号")
    private String packageType;


}