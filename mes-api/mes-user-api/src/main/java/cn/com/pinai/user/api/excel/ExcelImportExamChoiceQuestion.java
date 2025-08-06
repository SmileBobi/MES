package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.constant.YesOrNotEnum;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 考试选择题导入模板
 *
 * @date 2024/10/14
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportExamChoiceQuestion extends ImportRequest {

    @ExcelProperty(value = "试题内容")
    @ColumnWidth(20)
    private String questionContent;

    @ExcelProperty(value = "试题选项")
    @ColumnWidth(20)
    private String questionOption;

    @ExcelProperty(value = "是否多选")
    @ColumnWidth(20)
    private String isMultiple;

    @ExcelProperty(value = "试题答案")
    @ColumnWidth(20)
    private String questionResult;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(questionContent, "试题内容不能为空");
        ParamHelper.notBlank(questionOption, "试题选项不能为空");
        YesOrNotEnum enumByStatus = YesOrNotEnum.getEnumByStatus(this.isMultiple);
        ParamHelper.nonNull(enumByStatus, "是否多选类型不合法（1:是，0:否）,请填1或者0！");
        ParamHelper.notBlank(questionResult, "试题答案不能为空");
    }
}
