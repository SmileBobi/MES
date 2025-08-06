package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.CommonResponseCode;

public class LockFailException extends BusinessException {
    public LockFailException() {
        super(CommonResponseCode.LOCK_FAILURE);
    }
}
