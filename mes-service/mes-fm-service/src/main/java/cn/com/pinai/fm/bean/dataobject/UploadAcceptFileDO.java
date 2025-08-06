package cn.com.pinai.fm.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

@Data
@TableName("t_gauge_accept")
public class UploadAcceptFileDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String gaugeCode;

    private String gaugeName;

    private String acceptFileName;

    private String acceptFileAddress;

    private String originalFileName;

    private Date acceptTime;

}
