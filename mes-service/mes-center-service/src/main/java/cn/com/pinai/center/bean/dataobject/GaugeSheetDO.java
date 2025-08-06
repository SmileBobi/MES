package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * 治具图纸记录
 */
@Data
@TableName("t_gauge_sheet")
public class GaugeSheetDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 图纸编码
     */
    private String sheetCode;

    /**
     * 图纸名称
     */
    private String sheetName;

    /**
     * 上传地址
     */
    private String sheetFileAddress;

    /**
     * 原图纸名称
     */
    private String originalFileName;

}
