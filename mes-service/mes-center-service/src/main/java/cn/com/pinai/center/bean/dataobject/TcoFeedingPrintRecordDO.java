package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * TCO投料打印记录
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_feeding_print_record", autoResultMap = true)
public class TcoFeedingPrintRecordDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 成品料号
     */
    private String finishedProductMaterialCode;

    /**
     * TCO料号
     */
    private String shipmentItemNo;

    /**
     * 铜片类别
     */
    private String copperPlateModel;

    /**
     * 日期
     */
    private Date printTime;

    /**
     * 班次
     */
    private String classes;

    /**
     * 数量
     */
    private Integer count;

    /**
     * 原材料批次号
     */
    private String materialCode;

    /**
     * 二维码
     */
    private String qrCode;

    /**
     * 剩余数量
     */
    private Integer residueCount;

    /**
     * 已消耗数量
     */
    private Integer deductionOfRemainingQuantity;
    /**
     * 投料id
     */
    private Integer feedingId;
    /**
     * 是否结转（1:是，0：否）
     */
    private String isForward;


    private Integer number;

    /**
     * 摆放数量
     */
    private Integer swingCount;

    /**
     * NG数量
     */
    private Integer ngCount;
}
