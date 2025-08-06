package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 *传输CCD点位图片数据
 */
@Data
@TableName("t_ccd_point")
public class CCDPointDataDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 订单id
     */
    private String orderId;

    /**
     * 序列号
     */
    private String materialProductionCode;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 点位
     */
    private Integer pointId;

    /**
     * 替换前图片地址
     */
    private String replaceBeforeUrl;

    /**
     * 替换后图片地址
     */
    private String replaceAfterUrl;

    /**
     * 图片判断结果(1-OK,0-NG)
     */
    private Integer result;
}
