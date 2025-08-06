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
public class CertificateUploadFileEntity extends ObjectEntity {


    private Integer id;

    /**
     * 证书id
     */
    private Integer certificateId;

    /**
     * 文件名称
     */
    private String fileName;

    /**
     * 原文件名称
     */
    private String originalFileName;

    /**
     * 文件链接
     */
    private String fileAddress;

    /**
     * 文件状态【1-临时文件；2-永久文件】
     */
    private Integer status;

}