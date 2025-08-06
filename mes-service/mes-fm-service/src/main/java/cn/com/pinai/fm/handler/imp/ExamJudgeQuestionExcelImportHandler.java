package cn.com.pinai.fm.handler.imp;

import cn.com.pinai.core.api.FmImportApi;
import cn.com.pinai.fm.constant.FmTaskIdentifier;
import cn.com.pinai.user.api.excel.ExcelImportExamJudgeQuestion;
import org.springframework.stereotype.Component;

@Component(FmTaskIdentifier.EXAM_JUDGE_QUESTION_IMPORT)
public class ExamJudgeQuestionExcelImportHandler implements ExcelImportHandler<ExcelImportExamJudgeQuestion> {
    @Override
    public Class<ExcelImportExamJudgeQuestion> getHeadClass() {
        return ExcelImportExamJudgeQuestion.class;
    }

    @Override
    public FmImportApi<ExcelImportExamJudgeQuestion> getImportApi() {
        return null;
    }

}
