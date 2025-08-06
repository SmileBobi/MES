package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * <p>
 * 物料表
 * </p>
 *
 * @author pinai
 * @since 2024-01-17 15:21:09
 */
@Data
@TableName("t_certificate")
public class CertificateDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 物料编码
     */
    private String code;

    /**
     * 物料名称
     */
    private String name;

    /**
     * 单据状态：1. 已审核   2. 未审核
     */
    private Integer billState;

    /**
     * 工程部审核人
     */
    private String workProcessUser;

    /**
     * 工程部审核时间
     */
    private LocalDateTime workProcessTime;

    /**
     * 工程部审核单据状态：1. 已审核   2. 未审核
     */
    private Integer workBillState;

    /**
     * 品保部审核人
     */
    private String qaProcessUser;

    /**
     * 品保部审核时间
     */
    private LocalDateTime qaProcessTime;

    /**
     * 品保部审核单据状态：1. 已审核   2. 未审核
     */
    private Integer qaBillState;

    /**
     * 文件数
     */
    private Integer fileNum;

    /**
     * 审核时间
     */
    private LocalDateTime processTime;


}
