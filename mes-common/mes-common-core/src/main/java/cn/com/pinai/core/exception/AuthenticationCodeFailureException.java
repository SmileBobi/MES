package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.CommonResponseCode;

public class AuthenticationCodeFailureException extends BaseException {

    public AuthenticationCodeFailureException() {
        super(CommonResponseCode.AUTHENTICATION_CODE_FAILURE);
    }

}
