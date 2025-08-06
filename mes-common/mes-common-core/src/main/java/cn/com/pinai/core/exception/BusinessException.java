package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.ResponseCode;

public class BusinessException extends BaseException {
    public BusinessException(ResponseCode responseCode, Object... codeMessageArgs) {
        super(responseCode, codeMessageArgs);
    }
}
