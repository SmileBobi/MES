package cn.com.pinai.core.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum FileUploadResponseCode implements ResponseCode {

    FILE_STRUCTURE_CHOICE_ERROR( "文件内容与选择题格式不匹配", 0),
    FILE_STRUCTURE_JUDGE_ERROR( "文件内容与判断题格式不匹配", 0),
    FILE_INCORRECT("文件格式错误，请移至导入导出列表进行下载查看！",0),
    ;

    FileUploadResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.SYSTEM.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
