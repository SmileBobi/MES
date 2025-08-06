package cn.com.pinai.fm.constant;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 上传文件状态
 */
@Getter
@AllArgsConstructor
public enum UploadFileStatusEnum {

    /**
     * 临时文件
     */
    TEMPORARY(1),
    /**
     * 永久文件
     */
    PERMANENT(2);

    private final int status;

}
