package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 焊盘校验报工子表(序列号点位报工表)
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_solder_pad_material_point", autoResultMap = true)
public class SolderPadMaterialPointDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String materialProductionCode;

    private Integer result;

    /**
     * 操作类型【1-初判;2-复判】
     */
    private String operationType;

    private String pointId;

    private String extraInfo;

    /**
     * 报工总次数
     */
    private Integer reportCount;

}
