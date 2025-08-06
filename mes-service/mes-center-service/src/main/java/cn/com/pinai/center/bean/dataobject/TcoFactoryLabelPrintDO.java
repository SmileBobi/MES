package cn.com.pinai.center.bean.dataobject;

import cn.com.pinai.mybatis.bean.BaseLogicDO;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDate;

/**
 * TCO厂内标签打印
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName(value = "t_tco_factory_label", autoResultMap = true)
public class TcoFactoryLabelPrintDO extends BaseLogicDO {

    @TableId(type = IdType.AUTO)
    private Long id;

    private String factoryMaterialCode;

    private String machineType;

    private Integer count;

    private String productionLine;

    private String classes;

    private LocalDate printTime;

    private String fullInspection;

    private String visualInspection;

    private String gng;

    private String packageCode;

    private String equipmentId;

    private String dc;

}
