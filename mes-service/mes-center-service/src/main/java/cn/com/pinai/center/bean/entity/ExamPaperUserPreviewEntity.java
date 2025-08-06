
package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;

/**
 * 用户考试试卷预览实体
 *
 * @author ljz
 * @date 2024/10/11
 * @description 用户考试试卷预览实体
 */

@Data
public class ExamPaperUserPreviewEntity {

    @ApiModelProperty(value = "试卷名称")
    private String paperName;

    @ApiModelProperty(value = "答题时长（分钟）")
    private Integer examDuration;

    @ApiModelProperty(value = "试卷配置")
    private String paperConfig;

    @ApiModelProperty(value = "试题详细信息")
    private Map<String, List<ExamPaperAnsweredQuestionDetailEntity>> questionDetailMaps;

}
