package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 料号厂商表
 */
@TableName(value = "t_material_firm", autoResultMap = true)
@Data
public class MaterialFirmDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 厂商
     */
    private String firm;

}
