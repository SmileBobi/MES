package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.CommonResponseCode;

public class SystemException extends BaseException {
    public SystemException() {
        super(CommonResponseCode.SERVER_ERROR);
    }
}
