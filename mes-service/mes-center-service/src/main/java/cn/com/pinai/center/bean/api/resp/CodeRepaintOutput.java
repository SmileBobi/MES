package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(description = "序列号重绘表返回参数")
public class CodeRepaintOutput extends CommonOutput {


    @ApiModelProperty(value = "")
    private Integer id;

    @ApiModelProperty(value = "旧序列号")
    private String oldProductionCode;

    @ApiModelProperty(value = "新序列号")
    private String newProductionCode;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "创建人")
    private String createUser;

    /**
     * 保留至工序编码
     */
    private String keepWorkProcedureCode;

    /**
     * 保留至工序名称
     */
    private String keepWorkProcedureName;

}