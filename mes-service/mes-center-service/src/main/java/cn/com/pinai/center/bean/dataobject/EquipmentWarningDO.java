package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 序列号重绘表
 * </p>
 *
 * @author pinai
 * @since 2022-09-14 14:42:55
 */
@Data
@TableName("t_equipment_warning")
public class EquipmentWarningDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 设备编号
     */
    private String equipmentId;

    /**
     * 设备名称
     */
    private String equipmentName;

    /**
     * 异常类型
     */
    private Integer warningType;

    /**
     * 异常编码
     */
    private String warningCode;

    /**
     * 异常现象
     */
    private String warningAppearance;

    /**
     * 异常原因
     */
    private String warningReason;

    /**
     * 解决方式
     */
    private String warningSolution;

    /**
     * 请求参数
     */
    private String requestData;

    /**
     * 返回结果
     */
    private String responseData;

    /**
     * 异常描述
     */
    private String errorMessage;

    /**
     * 异常时间
     */
    private Date warningTime;


}
