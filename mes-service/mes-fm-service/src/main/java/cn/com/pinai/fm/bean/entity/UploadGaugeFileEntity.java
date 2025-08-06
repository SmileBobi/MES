package cn.com.pinai.fm.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

@Data
public class UploadGaugeFileEntity extends ObjectEntity {

    private Long id;

    private String sheetCode;

    private String sheetName;

    private String sheetFileAddress;

    private Integer originalFileName;

}
