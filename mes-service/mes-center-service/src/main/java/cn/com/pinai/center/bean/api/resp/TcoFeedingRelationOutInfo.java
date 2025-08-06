package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * TCO料号型号关联信息
 *
 * @author ljzhong
 * @date 2022/09/29
 */
@Data
public class TcoFeedingRelationOutInfo extends CommonOutput {

    @ApiModelProperty("TCO料号")
    private String materialCode;

    @ApiModelProperty(value = "型号")
    private String model;

    @ApiModelProperty(value = "条码长度限制")
    private Integer length;

    @ApiModelProperty("时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

}
