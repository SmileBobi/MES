package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author junhe
 * @since 2024-03-05 11:35:07
 */
@Data
@TableName("t_gauge_review")
public class GaugeReviewDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;

    /**
     * 审核类别：1、制造审核；2、品质审核；3、工程审核
     */
    private Integer reviewType;

    /**
     * 审核状态:已审核、未审核
     */
    private Integer reviewStatus;



}
