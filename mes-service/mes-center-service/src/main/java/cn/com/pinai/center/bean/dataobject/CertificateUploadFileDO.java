package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 证书上传文件表
 * </p>
 *
 * @author pinai
 * @since 2024-01-17 15:21:24
 */
@Data
@TableName("t_certificate_upload_file")
public class CertificateUploadFileDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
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
