package cn.com.pinai.center.bean.entity;

import com.alibaba.excel.annotation.ExcelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 考试题库-选择题
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExamChoiceQuestionDataEntity {

    @ExcelProperty("试题内容")
    private String questionContent;

    @ExcelProperty("试题选项")
    private String questionOption;

    @ExcelProperty("是否多选")
    private String isMultiple;

    @ExcelProperty("试题答案")
    private String questionResult;

}
