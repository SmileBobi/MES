package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * TCO投料输出信息
 *
 * @author ljzhong
 * @date 2022/06/22
 */
@Data
public class ShutdownCleanMaterialOutInfo extends CommonOutput {


    @ApiModelProperty(value = "产线id")
    @ExcelIgnore
    private String productionLineId;

    @ApiModelProperty(value = "产线")
    @ExcelProperty(value = "产线", index = 0)
    private String productionLineName;

    @ApiModelProperty(value = "设备id")
    @ExcelIgnore
    private String equipmentId;

    @ApiModelProperty(value = "设备名称")
    @ExcelProperty(value = "设备名称", index = 1)
    private String equipmentName;


    @ApiModelProperty(value = "成品料号")
    @ExcelProperty(value = "成品料号", index = 2)
    private String finishedProductMaterialCode;

    @ApiModelProperty(value = "TCO料号")
    @ExcelProperty(value = "TCO料号", index = 3)
    private String shipmentItemNo;

    @ApiModelProperty(value = "停机时长")
    @ExcelProperty(value = "停机时长", index = 4)
    private Integer shutdownDuration;

    @ApiModelProperty(value = "停机开始时间")
    @ExcelProperty(value = "停机开始时间", index = 5)
    private Date startTime;

    @ApiModelProperty(value = "停机结束时间")
    @ExcelProperty(value = "停机结束时间", index = 6)
    private Date endTime;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 7)
    private Date createTime;

    @ApiModelProperty(value = "创建人名称")
    @ExcelProperty(value = "创建人名称", index = 8)
    private String createUser;

    @ApiModelProperty("修改用户名称")
    @ExcelIgnore
    private String updateUser;

    @ApiModelProperty(value = "")
    @ExcelIgnore
    private Integer id;

}
