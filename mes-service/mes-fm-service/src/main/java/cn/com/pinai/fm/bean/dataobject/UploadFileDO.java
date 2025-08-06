package cn.com.pinai.fm.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("t_upload_file")
public class UploadFileDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String fileName;

    private String originalFileName;

    private String fileAddress;

    private Integer status;

}
