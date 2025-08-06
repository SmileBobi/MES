package cn.com.pinai.fm.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

@Data
public class UploadFileEntity extends ObjectEntity {

    private Long id;

    private String fileName;

    private String originalFileName;

    private String fileAddress;

    private Integer status;

}
