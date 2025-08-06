package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


/**
 * 喷码配置表
 */
@Data
@TableName("t_serial_number_marking_config")
public class SerialNumberMarkingConfigDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 明码前缀
     */
    private String plainCodePre;

    /**
     * 类别：1--一行明码(固定英文+年月日)；2--两行明码(固定英文;年月日)；3--两行明码(YB+年;月日)
     */
    private String category;

    /**
     * 生产日期(类型有yyMMdd、yMMdd、ywwd)
     */
    private String productTime;

}
