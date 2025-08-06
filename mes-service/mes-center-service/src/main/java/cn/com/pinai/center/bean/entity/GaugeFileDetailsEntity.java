package cn.com.pinai.center.bean.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 治具相关文件详细
 *
 * @author ljz
 * @date 2023/03/06
 */
@Data
public class GaugeFileDetailsEntity implements Serializable {

    /**
     * 文件类型
     */
    private String fileType;
    /**
     * 文件名称
     */
    private String fileName;
    /**
     * 文件地址
     */
    private String fileAddress;

}

