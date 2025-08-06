package cn.com.pinai.center.bean.api.entity;

import com.alibaba.excel.annotation.write.style.*;
import com.alibaba.excel.enums.poi.BorderStyleEnum;
import com.alibaba.excel.enums.poi.VerticalAlignmentEnum;
import lombok.Data;

/**
* <p>
* 首样报告校验数据实体类
* </p>
*
* @author pinai
* @since 2024-05-29 15:13:19
*/
@Data
@ContentStyle(borderBottom = BorderStyleEnum.THIN,
        borderTop = BorderStyleEnum.THIN,
        borderLeft = BorderStyleEnum.THIN,
        borderRight = BorderStyleEnum.THIN,
        verticalAlignment = VerticalAlignmentEnum.CENTER)
@ContentFontStyle(fontName = "宋体",fontHeightInPoints = 10)
public class FirstSampleCheckDataEntity {

    /**
     * 检验项编码
     */
    private String inspectCode;

    /**
     * 检验项名称
     */
    private String inspectName;

    /**
     * 检验规格ID
     */
    private Long inspectNormsId;

    /**
     * 方法/仪器
     */
    private String method;

    /**
     * 检验规格
     */
    private String norms;

    /**
     * 实测数据1
     */
    private String testData1;

    /**
     * 实测数据2
     */
    private String testData2;

    /**
     * 实测数据3
     */
    private String testData3;

    /**
     * 实测数据4
     */
    private String testData4;

    /**
     * 实测数据5
     */
    private String testData5;

    /**
     * 判定结果【1-OK;0-NG】
     */
    private Integer result;

    /**
     * 判定结果【1-OK;0-NG】
     */
    @ContentLoopMerge(eachRow = 2,columnExtend = 2)
    private String resultDesc;

}