
package cn.com.pinai.center.bean.entity;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 试卷预览实体
 *
 * @author ljz
 * @date 2024/10/11
 * @description 试卷预览实体
 */

@Data
public class ExamPaperUserEntity extends ExamPaperUserPreviewEntity {

    @ApiModelProperty(value = "考试开始时间")
    private Date startTime;

    @ApiModelProperty(value = "考试结束时间")
    private Date endTime;

}
