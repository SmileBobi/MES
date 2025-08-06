package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;

/**
 * TCO厂内标签输出信息
 *
 * @author ljzhong
 * @date 2023/02/01
 */
@Data
public class TcoFactoryLabelPrintOutInfo extends CommonOutput {

    @ApiModelProperty("厂内料号")
    private String factoryMaterialCode;

    @ApiModelProperty("机种")
    private String machineType;

    @ApiModelProperty("数量")
    private Integer count;

    @ApiModelProperty("线别")
    private String productionLine;

    @ApiModelProperty(value = "全检")
    private String fullInspection;

    @ApiModelProperty(value = "目检")
    private String visualInspection;

    @ApiModelProperty(value = "班别")
    private String classes;

    @ApiModelProperty(value = "GNG")
    private String gng;

    @ApiModelProperty("打印时间")
    private LocalDate printTime;

    @ApiModelProperty("包装箱号")
    private String packageCode;

    @ApiModelProperty("创建用户编号")
    private String createUser;

    @ApiModelProperty("修改用户名称")
    private String updateUser;

    @ApiModelProperty("创建时间")
    private Date createTime;

    @ApiModelProperty(value = "设备编码")
    private String equipmentId;

    @ApiModelProperty(value = "DC")
    private String dc;

}
