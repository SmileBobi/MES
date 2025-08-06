package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.ResponseCode;
import lombok.Data;

@Data
public class BaseException extends RuntimeException {

    private String errorCode;
    private String errorMessage;

    public BaseException(ResponseCode responseCode, Object... codeMessageArgs) {
        super(String.format(responseCode.getMessage(), codeMessageArgs));
        this.errorCode = responseCode.getCode();
        if (codeMessageArgs != null && codeMessageArgs.length > 0) {
            this.errorMessage = String.format(responseCode.getMessage(), codeMessageArgs);
        } else {
            this.errorMessage = responseCode.getMessage();
        }
    }

}
