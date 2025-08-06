package cn.com.pinai.fm.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

import java.util.Date;

@Data
public class UploadAcceptFileEntity extends ObjectEntity {

    private Long id;

    private String gaugeCode;

    private String gaugeName;

    private String acceptFileName;

    private String acceptFileAddress;

    private String originalFileName;

    private Date acceptTime;

}
