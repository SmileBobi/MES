package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.center.bean.entity.LabelPrintEntity;
import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * TCO厂内客户标签对照表信息
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Data
public class FactoryCustomLabelCompareOutInfo extends CommonOutput {

    @ApiModelProperty("厂内批次编码")
    private String batchCode;

    @ApiModelProperty("客户批次编码")
    private String customCode;

    @ApiModelProperty("记录时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

    private LabelPrintEntity labelPrintInfo;
}
