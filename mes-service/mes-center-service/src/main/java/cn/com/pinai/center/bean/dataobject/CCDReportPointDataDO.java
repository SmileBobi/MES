package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * 3514CCD点位信息
 */
@Data
@TableName("t_ccd_report")
public class CCDReportPointDataDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 序列号
     */
    private String materialProductionCode;

    /**
     * 设备id
     */
    private String equipmentId;

    /**
     * 治具编码
     */
    private String gaugeCode;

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
    private Integer totalPoint;

    /**
     * 图片判断结果
     */
    private Integer result;

    /**
     * 图片路径
     */
    private String fileAddress;
}
