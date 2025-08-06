package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 焊盘校验子表(序列号点位报工表)输出信息
 *
 * @author ljzhong
 * @date 2023/10/07
 */
@Data
public class SolderPadMaterialPointOutInfo extends CommonOutput {

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

    @ApiModelProperty(value = "产品序列号")
    private String materialProductionCode;

    @ApiModelProperty(value = "报工结果")
    private Integer result;

    @ApiModelProperty(value = "操作类型")
    private String operationType;

    @ApiModelProperty(value = "点位")
    private String pointId;

    @ApiModelProperty(value = "额外信息")
    private String extraInfo;

    @ApiModelProperty(value = "创建时间")
    private Date createTime;

    @ApiModelProperty(value = "创建人名称")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    @ExcelIgnore
    private String updateUser;

}
