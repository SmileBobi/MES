package cn.com.pinai.center.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum UserExamResponseCode implements ResponseCode {

    EXAMINATION_SCOPE_NAME_EXIST("&s 该机种已存在 %s 相同名称的考试范围", 2),
    PAPER_NAME_NAME_EXIST(" %s 试卷名称已重复，请重新填写！", 1),
    PAPER_NOT_EXIST(" %s 试卷不存在", 1),
    PAPER_NOT_EDIT("试卷 %s ,不可编辑", 1),
    PAPER_NOT_DELETE("试卷 %s ,不可删除", 1),
    PAPER_NOT_DISTRIBUTE(" %s 试卷未分配人员，不可发卷", 1),
    PAPER_NOT_COLLECT(" %s 试卷未分配人员，不可收卷", 1),
    PAPER_ALREADY_COLLECTED("管理员已收卷,禁止作答", 0),
    USER_SCORE_NOT_EXIST(" %s 个人试卷 %s 记录不存在", 2),
    EXAM_TIME_OVER("考试时间已结束", 0),
    NOT_ALL_ANSWERED("试题未做完，不可提交试卷", 0),
    PAPER_SCORE_MORE_THAN_100("试题总分数不能大于100！", 0);

    UserExamResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.WORKSHOP.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
