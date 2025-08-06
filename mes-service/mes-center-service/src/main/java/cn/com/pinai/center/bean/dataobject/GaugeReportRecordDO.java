package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

/**
 * <p>
 * 治具报工记录
 * </p>
 *
 * @author pinai
 * @since 2024-04-26 11:35:07
 */
@Data
@TableName("t_gauge_report_record")
public class GaugeReportRecordDO extends BaseDO {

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
     * 治/模具类别：1 治具、2 模具
     */
    private String category;

    /**
     * 报工次数
     */
    private Long reportCount;

    /**
     * 总使用次数
     */
    private Long useCount;

}
