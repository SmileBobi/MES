package cn.com.pinai.fm.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import lombok.Data;

@Data
public class FmImportExportQueryEntity extends ObjectEntity {

    @Query
    private String fmTaskId;

    @Query
    private Integer taskType;

}
