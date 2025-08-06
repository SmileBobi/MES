package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportExamChoiceQuestion;
import org.springframework.stereotype.Component;

@Component(FmTaskIdentifier.EXAM_CHOICE_QUESTION_IMPORT)
public class ExamChoiceQuestionExcelImportHandler implements ExcelImportHandler<ExcelImportExamChoiceQuestion> {
    @Override
    public Class<ExcelImportExamChoiceQuestion> getHeadClass() {
        return ExcelImportExamChoiceQuestion.class;
    }

    @Override
    public FmImportApi<ExcelImportExamChoiceQuestion> getImportApi() {
        return null;
    }

}
