package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 贴膜记录表
 */
@TableName(value = "t_film_application", autoResultMap = true)
@Data
public class FilmApplicationDO extends BaseDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 订单编号
     */
    private String orderId;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 设备编号
     */
    private String equipmentId;

    /**
     * 产线
     */
    private String productionLine;

    /**
     * 治具编码
     */
    private String gaugeCode;

    /**
     * 班次
     */
    private String classes;

    /**
     * Cu标签
     */
    private String cuLabel;

    /**
     * PI正膜标签
     */
    private String piPositiveLabel;

    /**
     * PI反膜标签
     */
    private String piNegativeLabel;

    /**
     * 周转标签
     */
    private String turnoverLabel;

    /**
     * 周转数量
     */
    private Integer turnoverQuantity;

    /**
     * 使用数量
     */
    private Integer useCount;

}
