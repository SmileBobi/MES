package cn.com.pinai.center.bean.api.req;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
public class PictureDataReq {
    /** 图片地址 */
    @ApiModelProperty(name = "imageUrl" , value = "图片地址")
    private String imageUrl;

    /** 计划数量 */
    @ApiModelProperty(name = "planNum" , value = "计划数量")
    private Long planNum;

    /** 完成数量 */
    @ApiModelProperty(name = "finishNum" , value = "完成数量")
    private Long finishNum;

    /** 额外信息*/
    @ApiModelProperty(name = "extraInfo" , value = "额外信息")
    private String extraInfo;
}
