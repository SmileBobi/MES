package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.CommonResponseCode;

public class FileSizeExceededException extends BusinessException {
    public FileSizeExceededException() {
        super(CommonResponseCode.UPLOAD_FILE_SIZE_EXCEED);
    }
}
