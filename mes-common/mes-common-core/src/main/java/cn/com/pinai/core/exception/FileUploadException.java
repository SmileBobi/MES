package cn.com.pinai.core.exception;

import cn.com.pinai.core.constant.FileUploadResponseCode;

/**

/**
 * @author ljz
 * @date 2024/10/29
 * @description 文件上传异常
 */
public class FileUploadException extends BaseException {
    private FileUploadResponseCode responseCode;

    public FileUploadException(FileUploadResponseCode responseCode, Object... codeMessageArgs) {
        super(responseCode, codeMessageArgs);
    }

}
