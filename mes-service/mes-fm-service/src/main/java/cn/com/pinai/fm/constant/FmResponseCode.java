package cn.com.pinai.fm.constant;

import cn.com.pinai.core.constant.BusinessResponseCode;
import cn.com.pinai.core.constant.ResponseCode;
import lombok.Getter;

@Getter
public enum FmResponseCode implements ResponseCode {

    GET_DOWNLOAD_URL_FAIL("获取下载链接失败", 0),
    DOWNLOAD_TEMPLATE_FAIL("下载模板失败", 0),
    FILE_NOT_EXISTS("文件%s不存在", 0);

    FmResponseCode(String message, int args) {
        this.code = formatCode(BusinessResponseCode.SYSTEM.getCodePrefix());
        this.message = message;
        this.args = args;
    }

    private String code;
    private String message;
    private int args;

}
