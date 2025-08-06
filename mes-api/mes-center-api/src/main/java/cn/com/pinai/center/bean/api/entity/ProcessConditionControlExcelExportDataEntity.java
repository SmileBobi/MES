package cn.com.pinai.center.bean.api.entity;

import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentFontStyle;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import com.alibaba.excel.annotation.write.style.ContentStyle;
import com.alibaba.excel.enums.poi.BorderStyleEnum;
import com.alibaba.excel.enums.poi.VerticalAlignmentEnum;
import lombok.Data;

/**
* <p>
* 制程条件管制校验数据实体类
* </p>
*
* @author sw
* @since 2024-06-17 15:13:19
*/
@Data
@ContentStyle(borderBottom = BorderStyleEnum.THIN,
        borderTop = BorderStyleEnum.THIN,
        borderLeft = BorderStyleEnum.THIN,
        borderRight = BorderStyleEnum.THIN,
        verticalAlignment = VerticalAlignmentEnum.CENTER)
@ContentFontStyle(fontName = "宋体",fontHeightInPoints = 10)
public class ProcessConditionControlExcelExportDataEntity {


    /**
     * 规格值（mm）± 公差（mm）
     */
    private String specificationValue;

    /**
     * 实测数值1
     */
    private String testData1;

    /**
     * 实测数值2
     */
    private String testData2;

    /**
     * 实测数值1
     */
    private String testData3;

    /**
     * 实测数值2
     */
    private String testData4;


    /**
     * 实测数值1
     */
    private String testData5;

    /**
     * 实测数值2
     */
    private String testData6;

    /**
     * 实测数值1
     */
    private String testData7;

    /**
     * 实测数值2
     */
    private String testData8;

    /**
     * 实测数值1
     */
    private String testData9;

    /**
     * 实测数值2
     */
    private String testData10;


    /**
     * 规格说明
     */
    private String description;

    /**
     * 添加实测数据
     * @param type
     * @param testData1
     * @param testData2
     */
    public void setTestData(Integer type, String testData1, String testData2) {
        switch (type) {
            case 0:
                this.testData1 = testData1;
                this.testData2 = testData2;
                break;
            case 1:
                this.testData3 = testData1;
                this.testData4 = testData2;
                break;
            case 2:
                this.testData5 = testData1;
                this.testData6 = testData2;
                break;
            case 3:
                this.testData7 = testData1;
                this.testData8 = testData2;
                break;
            case 4:
                this.testData9 = testData1;
                this.testData10 = testData2;
                break;
            default:
                break;
        }
    }
}