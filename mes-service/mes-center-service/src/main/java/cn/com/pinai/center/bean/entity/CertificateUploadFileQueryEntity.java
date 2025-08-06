package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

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
public class CertificateUploadFileQueryEntity extends ObjectEntity {


    @Query
    private Integer id;

    /**
     * 证书id
     */
    @Query
    private Integer certificateId;

    /**
     * 文件名称
     */
    @Query
    private String fileName;

    /**
     * 原文件名称
     */
    @Query
    private String originalFileName;

    /**
     * 文件链接
     */
    @Query
    private String fileAddress;

    /**
     * 文件状态【1-临时文件；2-永久文件】
     */
    @Query
    private Integer status;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}