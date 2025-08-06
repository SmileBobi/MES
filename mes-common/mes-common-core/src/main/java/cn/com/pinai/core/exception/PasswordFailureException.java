package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.CommonResponseCode;

public class PasswordFailureException extends BaseException {

    public PasswordFailureException() {
        super(CommonResponseCode.AUTHENTICATION_PASSWORD_FAILURE);
    }

}
