package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 * 扫码报工表
 * </p>
 */
@Data
@TableName("t_scan_code_report")
public class ScanCodeReportDO extends BaseLogicDO {

    @TableId(value = "id", type = IdType.ASSIGN_ID)
    private Long id;

    /**
     * 工单号
     */
    private String orderId;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 产品序列号
     */
    private String materialProductionCode;

    /**
     * 操作人
     */
    private String operationUser;

    /**
     * 操作时间
     */
    private Date operationTime;

    /**
     * 箱号
     */
    private String packageCode;

    /**
     * 箱号流水
     */
    private String packageNumber;

    /**
     * 满箱数
     */
    private Integer packageCapacity;

    /**
     * 客户
     */
    private String customId;

    /**
     * 包装时间
     */
    private Date packageTime;

    /**
     * 解绑标识，1 解绑 0 正常
     */
    private Integer unbindSign;
}
