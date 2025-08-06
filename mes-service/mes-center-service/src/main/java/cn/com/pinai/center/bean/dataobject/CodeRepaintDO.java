package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 序列号重绘表
 * </p>
 *
 * @author pinai
 * @since 2022-09-14 14:42:55
 */
@Data
@TableName("t_code_repaint")
public class CodeRepaintDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 订单ID
     */
    private String orderId;

    /**
     * 物料编码 / 料号
     */
    private String materialCode;

    /**
     * 旧序列号
     */
    private String oldProductionCode;

    /**
     * 新序列号
     */
    private String newProductionCode;

    /**
     * 保留至工序编码
     */
    private String keepWorkProcedureCode;

    /**
     * 保留至工序名称
     */
    private String keepWorkProcedureName;

    /**
     * 可重绘标识【1-可重绘;0-不可】
     */
    private Integer isRepaint;
}
