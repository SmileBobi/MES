package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.CommonResponseCode;

public class UserStateErrorException extends BaseException {

    public UserStateErrorException() {
        super(CommonResponseCode.USER_STATE_ERROR);
    }

}
