package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.io.Serializable;

/**
 * (TFactory)实体类
 *
 * @author makejava
 * @since 2021-12-24 09:31:54
 */
@TableName("t_factory")
@EqualsAndHashCode(callSuper = true)
@Data
public class FactoryDo extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;
    /**
     * 单据编号
     */
    private String code;
    /**
     * 工厂名称
     */
    private String name;
    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;
    /**
     * 备注
     */
    private String remarks;
    /**
     * 审核人
     */
    private String checkUser;
    /**
     * 审核时间
     */
    private Date checkTime;
}
