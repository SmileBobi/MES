package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 3514焊接线激光焊接点位信息
 */
@Data
@TableName("t_laser_point")
public class LaserPointDataDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 设备id
     */
    private String equipmentId;

    /**
     * 治具编码
     */
    private String gaugeCode;

    /**
     * 序列号
     */
    private String materialProductionCode;

    /**
     * 点位
     */
    private Integer pointId;

    /**
     * 摆放位置
     */
    private String tag;

    /**
     * 总点位数
     */
    private Integer reportCount;

    /**
     * 其它参数信息
     */
    private String extraInfo;

    /**
     * 是否是第一次报工(1:是，0：否)
     */
    private String firstReport;
}
