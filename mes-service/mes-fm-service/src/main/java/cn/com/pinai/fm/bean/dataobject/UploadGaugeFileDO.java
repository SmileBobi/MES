package cn.com.pinai.fm.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("t_gauge_sheet")
public class UploadGaugeFileDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String sheetCode;

    private String sheetName;

    private String sheetFileAddress;

    private String originalFileName;

}
