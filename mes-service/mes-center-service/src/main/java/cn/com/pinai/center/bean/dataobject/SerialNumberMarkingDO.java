package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


/**
 * 序列号编码规则表
 */
@Data
@TableName("t_serial_number_marking")
public class SerialNumberMarkingDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 序列号
     */
    private String serialNumber;

    /**
     * 明码
     */
    private String plainCode;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 订单号
     */
    private String orderId;

    /**
     * 生产日期(类型有yyMMdd、yMMdd、ywwd)
     */
    private String productTime;

    /**
     *生产线体班别
     */
    private String lineClass;

    /**
     * 状态(0:未生效，1：已生效)
     */
    private Integer status;

    /**
     * 时间戳（仅用来排序）
     */
    private Long timeStamp;

    /**
     * 机种代码
     */
    private String machineTypeCode;

    /**
     *BusBar厂商代码
     */
    private String busBarCode;

    /**
     *Flex厂商代码
     */
    private String flexCode;

    /**
     *Tco厂商代码
     */
    private String tcoCode;

    /**
     *Rev信息
     */
    private String revInformation;

    /**
     *流水号位数
     */
    private Integer serialNumberDigit;
}
