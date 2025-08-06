
package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 员工已答试卷题目具体详细信息
 *
 * @author ljz
 * @date 2024/10/11
 * @description 员工已答试卷题目具体详细实体
 */

@Data
public class ExamPaperAnsweredQuestionDetailEntity extends ExamPaperQuestionDetailEntity {

    @ApiModelProperty(value = "已答答案(非选择题)")
    private String answerContent;

    @ApiModelProperty(value = "已答答案(选择题)")
    private List<String> answerContents;

}
