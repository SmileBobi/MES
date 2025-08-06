package cn.com.pinai.fm.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName(value = "fm_import_export_task")
public class FmImportExportDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String fmTaskId;

    private Integer taskType;

    private String identifier;

    private Integer total;

    private Integer failCount;

    private Integer successCount;

    private String originalFileName;

    private String saveFileName;

    private String failFileName;

    private String errorMsg;

    private String status;

    private Date executionTime;

    private Date completeTime;

    private Integer isSuccess;

    private String param;

}
