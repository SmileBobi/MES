
package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 试卷题目具体详细信息
 *
 * @author ljz
 * @date 2024/10/11
 * @description 试卷题目具体详细实体
 */

@Data
public class ExamPaperQuestionDetailEntity {

    @ApiModelProperty(value = "试卷ID")
    private String paperId;

    @ApiModelProperty(value = "试题ID")
    private String questionId;

    @ApiModelProperty(value = "试题类型")
    private String questionType;

    @ApiModelProperty(value = "试题内容")
    private String questionContent;

    @ApiModelProperty(value = "试题选项")
    private String questionOption;

    @ApiModelProperty(value = "试题是否多选（1是0否）")
    private String isMultiple;

    @ApiModelProperty(value = "正确答案")
    private String questionResult;

}
