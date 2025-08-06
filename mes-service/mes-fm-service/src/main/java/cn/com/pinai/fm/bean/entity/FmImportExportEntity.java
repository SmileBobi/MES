package cn.com.pinai.fm.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.constant.YnEnum;
import lombok.Data;

import java.util.Date;

@Data
public class FmImportExportEntity extends ObjectEntity {

    private Long id;

    private String fmTaskId;

    private Integer taskType;

    private String identifier;

    private Integer total = 0;

    private Integer failCount = 0;

    private Integer successCount = 0;

    private String originalFileName;

    private String saveFileName;

    private String failFileName;

    private String errorMsg;

    private String status;

    private Date executionTime;

    private Date completeTime;

    private Integer isSuccess = YnEnum.NO.ordinal();

    private String param;

}
