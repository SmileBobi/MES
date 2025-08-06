package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.CommonResponseCode;

public class IllegalArgumentException extends BusinessException {
    public IllegalArgumentException(String errorMessage) {
        super(CommonResponseCode.ILLEGAL_ARGUMENT, errorMessage);
    }
}
