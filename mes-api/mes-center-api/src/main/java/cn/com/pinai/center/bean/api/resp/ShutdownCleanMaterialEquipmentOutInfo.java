package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * 设备停机状态输出信息
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Data
public class ShutdownCleanMaterialEquipmentOutInfo extends CommonOutput {


    @ApiModelProperty(value = "产线id")
    @ExcelIgnore
    private String productionLineId;

    @ApiModelProperty(value = "设备名称")
    @ExcelProperty(value = "设备名称", index = 0)
    private String equipmentName;

    @ApiModelProperty(value = "设备id")
    @ExcelProperty(value = "设备id", index = 1)
    private String equipmentId;

    @ApiModelProperty(value = "停机状态")
    @ExcelProperty(value = "停机状态", index = 2)
    private String statusDesc;

    @ApiModelProperty(value = "停机开始时间")
    @ExcelProperty(value = "停机开始时间", index = 3)
    private Date startTime;

    @ApiModelProperty(value = "停机结束时间")
    @ExcelProperty(value = "停机结束时间", index = 4)
    private Date endTime;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 5)
    private Date createTime;

    @ApiModelProperty(value = "创建人名称")
    @ExcelProperty(value = "创建人名称", index = 6)
    private String createUser;

    @ApiModelProperty("修改用户名称")
    @ExcelIgnore
    private String updateUser;

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

}
