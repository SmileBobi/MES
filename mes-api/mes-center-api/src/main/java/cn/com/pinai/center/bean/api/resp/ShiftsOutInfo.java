package cn.com.pinai.center.bean.api.resp;

import cn.com.pinai.core.constant.CommonOutput;
import com.alibaba.excel.annotation.ExcelIgnore;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

@Data
@ApiModel(value = "排班记录信息")
public class ShiftsOutInfo extends CommonOutput {

    @ExcelIgnore
    private Long id;

    @ApiModelProperty("日期")
    @ExcelProperty(value = "日期", index = 0)
    private Date shiftDate;

    @ApiModelProperty("班次类型 ('day' 表示白班，'night' 表示夜班)")
    @ExcelProperty(value = "班次类型", index = 1)
    private String shiftType;

    @ApiModelProperty("排班类型 ('marking' 表示喷码排班，'product' 表示生产排班)")
    @ExcelProperty(value = "排班类型", index = 2)
    private String shiftCategory;

    @ApiModelProperty("是否有喷码排班 (1表示有，0表示无)")
    @ExcelProperty(value = "是否有喷码排班", index = 3)
    private String codingShift;

    @ApiModelProperty("是否有生产排班 (1表示有，0表示无)")
    @ExcelProperty(value = "是否有生产排班", index = 4)
    private String productionShift;

    @ApiModelProperty(value = "创建时间")
    @ExcelProperty(value = "创建时间", index = 5)
    private Date createTime;

    @ApiModelProperty("创建用户编号")
    @ExcelProperty(value = "创建人", index = 6)
    private String createUser;

    @ApiModelProperty("修改用户名称")
    @ExcelIgnore
    private String updateUser;

}
