package cn.com.pinai.fm.bean.entity;

import cn.com.pinai.core.bean.entity.ObjectEntity;
import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentFontStyle;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.BorderStyleEnum;
import com.alibaba.excel.enums.poi.VerticalAlignmentEnum;
import com.alibaba.excel.metadata.data.WriteCellData;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ContentStyle(borderBottom = BorderStyleEnum.THIN,
        borderTop = BorderStyleEnum.THIN,
        borderLeft = BorderStyleEnum.THIN,
        borderRight = BorderStyleEnum.THIN,
        verticalAlignment = VerticalAlignmentEnum.CENTER)
@ContentFontStyle(fontName = "宋体",fontHeightInPoints = 10)
public class FirstSampleReportExportTitleEntity extends ObjectEntity {


    @ApiModelProperty(value = "物料编码 / 料号")
    private String materialCode;

    @ApiModelProperty(value = "订单ID")
    private String orderId;

    @ApiModelProperty(value = "工序code")
    private String workProcedureCode;

    @ApiModelProperty(value = "工序名称")
    private String workProcedureName;

    @ApiModelProperty(value = "模穴数")
    private String modHoleNum;

    @ApiModelProperty(value = "机台号")
    private String machineCode;

    @ApiModelProperty(value = "样品数")
    private Integer sampleNum;

    @ApiModelProperty(value = "材料")
    private String material;

    @ApiModelProperty(value = "校验员")
    private String verifier;

    @ApiModelProperty(value = "最终判定结果【1-OK;0-NG】")
    private String finalResult;

    @ApiModelProperty(value = "日期")
    private String createDate;

    @ApiModelProperty(value = "图片数据")
    private WriteCellData<Void> imageInputStream;

}
