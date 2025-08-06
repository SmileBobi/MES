package cn.com.pinai.fm.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

import java.util.Date;

@Data
public class UploadEngineerFileEntity extends ObjectEntity {

    private Long id;

    private String gaugeCode;

    private String gaugeName;

    private String engineerFileName;

    private String engineerFileAddress;

    private String originalFileName;

}
