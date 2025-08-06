package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;

/**
 * <p>
 * 固定资产表
 * </p>
 *
 * @author pinai
 * @since 2023-12-26 16:19:01
 */
@Data
@TableName("t_fixed_asset")
public class FixedAssetDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 资产类别
     */
    private String type;

    /**
     * 标签号
     */
    private String tagNum;

    /**
     * 资产名称
     */
    private String name;

    /**
     * 描述
     */
    private String description;

    /**
     * 管理部门
     */
    private String department;

    /**
     * 启用时间
     */
    private LocalDate enableDate;


}
