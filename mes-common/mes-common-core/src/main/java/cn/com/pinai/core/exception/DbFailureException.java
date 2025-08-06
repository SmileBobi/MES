package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.CommonResponseCode;

public class DbFailureException extends BaseException {
    public DbFailureException() {
        super(CommonResponseCode.DB_FAILURE);
    }
}
