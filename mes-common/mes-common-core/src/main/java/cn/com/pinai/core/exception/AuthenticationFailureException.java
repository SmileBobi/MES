package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.CommonResponseCode;

public class AuthenticationFailureException extends BaseException {

    public AuthenticationFailureException() {
        super(CommonResponseCode.AUTHENTICATION_FAILURE);
    }

}
