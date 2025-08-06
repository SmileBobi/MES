package cn.com.pinai.center.bean.api.resp;

import com.alibaba.excel.annotation.ExcelIgnore;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
public class ExamQuestionBankOutInfo {

    private Long id;

    @ApiModelProperty("试题唯一标识")
    private String questionId;

    @ApiModelProperty("试题类型")
    private String questionType;

    @ApiModelProperty(value = "机种名称")
    private String machineTypeName;

    @ApiModelProperty("考察范围编码")
    private String scopeId;

    @ApiModelProperty("考察范围名称")
    private String scopeName;

    @ApiModelProperty("试题内容")
    private String questionContent;

    @ApiModelProperty("试题选项")
    private String questionOption;

    @ApiModelProperty("是否多选")
    private String isMultiple;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    @ExcelIgnore
    private String updateUser;

}
