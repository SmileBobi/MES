package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.CommonResponseCode;

public class NotLoginException extends BaseException {
    public NotLoginException() {
        super(CommonResponseCode.NO_LOGIN);
    }
}
