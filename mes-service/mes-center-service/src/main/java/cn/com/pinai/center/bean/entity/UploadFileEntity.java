package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 证书上传文件表
* </p>
*
* @author pinai
* @since 2024-01-17 15:21:24
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class UploadFileEntity extends ObjectEntity {

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 原文件名称
     */
    private String originalFileName;

    /**
     * 文件地址
     */
    private String fileAddress;
}