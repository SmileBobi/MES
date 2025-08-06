package cn.com.pinai.center.bean.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 考试题库-判断题
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExamJudgeQuestionDataEntity {

    @ExcelProperty("试题内容")
    private String questionContent;

    @ExcelProperty("试题答案")
    private String questionResult;

}
