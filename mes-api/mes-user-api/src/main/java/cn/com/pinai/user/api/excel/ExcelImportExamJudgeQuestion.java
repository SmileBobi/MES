package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 考试判断题导入模板
 *
 * @date 2024/10/14
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportExamJudgeQuestion extends ImportRequest {

    @ExcelProperty(value = "试题内容")
    @ColumnWidth(20)
    private String questionContent;

    @ExcelProperty(value = "试题答案")
    @ColumnWidth(20)
    private String questionResult;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(questionContent, "试题内容不能为空");
        ParamHelper.notBlank(questionResult, "试题答案不能为空");
    }
}
