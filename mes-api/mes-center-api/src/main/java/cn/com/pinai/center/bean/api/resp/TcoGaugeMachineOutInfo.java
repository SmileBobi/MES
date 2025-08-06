package cn.com.pinai.center.bean.api.resp;

import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @description TCO治具与机种关联输出信息
 * @date 2024/11/04
 * @author ljz
 */
@Data
@ApiModel(value = "TCO治具与机种关联输出信息")
public class TcoGaugeMachineOutInfo {
    @ApiModelProperty("ID")
    @ExcelIgnore
    private Long id;

    @ApiModelProperty("治具编码")
    @ExcelProperty(value = "治具编码",index = 0)
    private String gaugeCode;

    @ApiModelProperty("治具名称")
    @ExcelProperty(value = "治具名称",index = 1)
    private String gaugeName;

    @ApiModelProperty("机种名称")
    @ExcelProperty(value = "机种名称",index = 2)
    private String machineTypeName;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间",index = 3)
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    @ExcelProperty(value = "创建用户名称",index = 4)
    private String createUser;

    @ApiModelProperty("修改用户名称")
    @ExcelProperty(value = "修改用户名称",index = 5)
    private String updateUser;
}
