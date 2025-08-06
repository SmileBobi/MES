package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * (TMaterial)实体类
 *
 * @author makejava
 * @since 2021-12-22 15:03:03
 */
@TableName("t_material")
@EqualsAndHashCode(callSuper = true)
@Data
public class MaterialDo extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 物料编码
     */
    private String code;
    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer billState;
    /**
     * 物料名称
     */
    private String name;
    /**
     * 规格
     */
    private String norms;
    /**
     * 原料标记
     */
    private String sign;
    /**
     * 物料类型
     */
    private String type;
    /**
     * 物料组
     */
    private String materialGroup;
    /**
     * 物料来源
     */
    private String source;
    /**
     * 基本单位
     */
    private String company;
    /**
     * 仓库
     */
    private String warehouse;
    /**
     * ABC分类
     */
    private String classify;
    /**
     * 是否专案
     */
    private String isProject;
    /**
     * 是否锁定(1:锁定，0：未锁定)
     */
    private String isLock;
    /**
     * 是否采用证书限制（1：采用，0：未采用）
     */
    private String isLimit;

    /**
     * 原料Cu数
     */
    private Integer cuNum;
    /**
     * 原料满箱数
     */
    private Integer packageNum;
}
