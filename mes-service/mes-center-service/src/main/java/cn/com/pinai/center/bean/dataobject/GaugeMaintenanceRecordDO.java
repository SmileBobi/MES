package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.center.bean.entity.GaugeFileEntity;
import cn.com.pinai.mybatis.bean.BaseDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.extension.handlers.JacksonTypeHandler;
import lombok.Data;

/**
 * <p>
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-26 11:35:07
 */
@Data
@TableName(value = "t_gauge_maintenance_record", autoResultMap = true)
public class GaugeMaintenanceRecordDO extends BaseDO {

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
     * 维修内容
     */
    private String content;

    /**
     * 维修结果【1-OK;0-NG】
     */
    private String result;

    @TableField(typeHandler = JacksonTypeHandler.class)
    private GaugeFileEntity relatedFile;

}
