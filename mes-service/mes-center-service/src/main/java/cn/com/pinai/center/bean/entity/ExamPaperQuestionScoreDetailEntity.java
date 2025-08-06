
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
public class ExamPaperQuestionScoreDetailEntity extends ExamPaperQuestionDetailEntity {

    @ApiModelProperty(value = "试题答案")
    private String questionResult;

    @ApiModelProperty(value = "试题分数")
    private Double questionScore;

}
