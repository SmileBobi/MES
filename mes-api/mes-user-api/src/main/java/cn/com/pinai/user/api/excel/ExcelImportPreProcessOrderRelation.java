package cn.com.pinai.user.api.excel;

import cn.com.pinai.core.bean.req.ImportRequest;
import cn.com.pinai.core.helper.ParamHelper;
import com.alibaba.excel.annotation.ExcelProperty;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * excel导入物料
 *
 * @author sw
 * @date 2021/12/30
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class ExcelImportPreProcessOrderRelation extends ImportRequest {

    @ApiModelProperty(value = "订单ID")
    @ExcelProperty(value = "生产订单编码")
    private String orderId;

    @ApiModelProperty(value = "前制程订单ID")
    @ExcelProperty(value = "前制程订单编码")
    private String preProcessOrderId;


    @ApiModelProperty(value = "cu1标签")
    @ExcelProperty(value = "cu1")
    private String cu1;


    @ApiModelProperty(value = "cu2标签")
    @ExcelProperty(value = "cu2")
    private String cu2;


    @ApiModelProperty(value = "cu3标签")
    @ExcelProperty(value = "cu3")
    private String cu3;


    @ApiModelProperty(value = "cu4标签")
    @ExcelProperty(value = "cu4")
    private String cu4;


    @ApiModelProperty(value = "cu5标签")
    @ExcelProperty(value = "cu5")
    private String cu5;


    @ApiModelProperty(value = "cu6标签")
    @ExcelProperty(value = "cu6")
    private String cu6;


    @ApiModelProperty(value = "cu7标签")
    @ExcelProperty(value = "cu7")
    private String cu7;

    @Override
    public void checkInput() {
        super.checkInput();
        ParamHelper.notBlank(orderId, "订单ID不能为空");
        ParamHelper.notBlank(preProcessOrderId, "前制程订单ID不能为空");
        ParamHelper.notBlank(cu1, "cu1标签不能为空");
        ParamHelper.notBlank(cu2, "cu2标签不能为空");
        ParamHelper.notBlank(cu3, "cu3标签不能为空");
        ParamHelper.notBlank(cu4, "cu4标签不能为空");
        ParamHelper.notBlank(cu5, "cu5标签不能为空");
        ParamHelper.notBlank(cu6, "cu6标签不能为空");
        ParamHelper.notBlank(cu7, "cu7标签不能为空");
    }
}
