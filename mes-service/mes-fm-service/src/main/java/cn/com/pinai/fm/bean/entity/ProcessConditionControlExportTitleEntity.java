package cn.com.pinai.fm.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import com.alibaba.excel.annotation.write.style.ContentFontStyle;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.BorderStyleEnum;
import com.alibaba.excel.enums.poi.VerticalAlignmentEnum;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ContentStyle(borderBottom = BorderStyleEnum.THIN,
        borderTop = BorderStyleEnum.THIN,
        borderLeft = BorderStyleEnum.THIN,
        borderRight = BorderStyleEnum.THIN,
        verticalAlignment = VerticalAlignmentEnum.CENTER)
@ContentFontStyle(fontName = "宋体",fontHeightInPoints = 10)
public class ProcessConditionControlExportTitleEntity extends ObjectEntity {

    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "工序名称（管制内容）")
    private String workProcedureName;

    @ApiModelProperty(value = "站别")
    private String stationType;

    @ApiModelProperty(value = "校验员")
    private String verifier;

    @ApiModelProperty(value = "最终判定")
    private String finalResultDesc;

    @ApiModelProperty(value = "校验日期")
    private String checkTime;

    @ApiModelProperty(value = "校验时间1")
    private String checkTime1;

    @ApiModelProperty(value = "校验时间2")
    private String checkTime2;

    @ApiModelProperty(value = "校验时间3")
    private String checkTime3;

    @ApiModelProperty(value = "校验时间4")
    private String checkTime4;

    @ApiModelProperty(value = "校验时间5")
    private String checkTime5;

}
