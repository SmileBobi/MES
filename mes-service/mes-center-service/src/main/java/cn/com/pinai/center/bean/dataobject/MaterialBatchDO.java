package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 物料产品批次表
 * </p>
 *
 * @author pinai
 * @since 2023-05-25 17:26:41
 */
@Data
@TableName("t_material_batch")
public class MaterialBatchDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 物料编码
     */
    private String code;

    /**
     * 物料名称
     */
    private String name;

    /**
     * 批次数
     */
    private Integer batchNum;

    /**
     * 批次1名称
     */
    private String batch1Name;

    /**
     * 批次2名称
     */
    private String batch2Name;

    /**
     * 批次3名称
     */
    private String batch3Name;

    /**
     * 批次4名称
     */
    private String batch4Name;

    /**
     * 扣除方式(投料：release，投料标签：releaseLabel）
     */
    private String deductType;

    /**
     * 是否停机清料(1:OK,0:NG)
     */
    private String isShutdown;

    /**
     * 点位数
     */
    private Integer dotNumber;

}
