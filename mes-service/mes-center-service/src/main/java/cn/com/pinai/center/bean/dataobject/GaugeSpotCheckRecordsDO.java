package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * <p>
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Data
@TableName("t_gauge_spot_check_records")
public class GaugeSpotCheckRecordsDO extends BaseDO {

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * 治具编号
     */
    private String gaugeCode;

    /**
     * 治具名称
     */
    private String gaugeName;

    /**
     * 点检类别 1-日点检  2-月点检
     */
    private Integer spotCheckType;

    /**
     * 点检结果 1-OK  0-NG
     */
    private Integer spotCheckResult;

    /**
     * 工序code
     */
    private String workProcedureCode;

    /**
     * 工序名称
     */
    private String workProcedureName;

    /**
     * 机种编码
     */
    private String machineTypeId;

    /**
     * 机种名称
     */
    private String machineTypeName;

    /**
     * 异常原因
     */
    private String reason;


}
