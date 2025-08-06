package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel("CCD图片请求参数")
public class CcdPictureReq {
    /** 图片路径 */
    @ApiModelProperty(name = "path" , value = "图片路径")
    private String path;

    /** 图片名称 */
    @ApiModelProperty(name = "name" , value = "图片名称")
    private String name;

    /** 序列号 */
    @ApiModelProperty(name = "materialProductionCode" , value = "序列号")
    private String materialProductionCode;

    /** 判断结果 */
    @ApiModelProperty(name = "result" , value = "判断结果 1-ok,2-厂内ok客户Ng,3-厂内Ng客户Ng")
    private Integer result;
}
