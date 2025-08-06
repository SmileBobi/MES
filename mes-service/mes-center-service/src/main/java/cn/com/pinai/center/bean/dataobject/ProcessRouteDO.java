package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author 
 * @since 2022-01-04 10:46:23
 */
@Data
@TableName("t_process_route")
public class ProcessRouteDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 单据编号
     */
    private String code;

    /**
     * 工艺名称
     */
    private String name;

    /**
     * 工序步骤数
     */
    private Integer stepNum;

    /**
     * 工厂编号
     */
    private String factoryCode;

    /**
     * 工厂名称
     */
    private String factoryName;

    /**
     * 物料编号
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;


    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer status;

    /**
     * 审核用户
     */
    private String checkUser;

    /**
     * 审核时间
     */
    private LocalDateTime checkTime;


}
