package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 序列号编码规则表
 * </p>
 *
 * @author pinai
 * @since 2023-05-25 17:26:41
 */
@Data
@TableName("t_serial_number_rule")
public class SerialNumberRuleDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 编码规则
     */
    private String rule;

    /**
     * 索引
     */
    private Integer codeIndex;

    /**
     * 条码位数
     */
    private Integer digit;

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
     *生产日期
     */
    private String productTime;

    /**
     *生产线体班别
     */
    private String lineClass;

    /**
     *流水号位数
     */
    private Integer serialNumberDigit;

    /**
     *编码顺序/种类
     */
    private String encodingType;

}
