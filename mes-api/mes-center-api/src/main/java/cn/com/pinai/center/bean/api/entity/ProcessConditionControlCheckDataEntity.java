package cn.com.pinai.center.bean.api.entity;

import com.alibaba.excel.annotation.write.style.ColumnWidth;
import com.alibaba.excel.annotation.write.style.ContentRowHeight;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
* <p>
* 制程条件管制校验数据实体类
* </p>
*
* @author sw
* @since 2024-06-17 15:13:19
*/
@Data
@ContentRowHeight(100)
@ColumnWidth(100 / 8)
public class ProcessConditionControlCheckDataEntity {


    /**
     * 规格值（mm）
     */
    private BigDecimal specificationValue;


    /**
     * 公差（mm）
     */
    private BigDecimal tolerance;


    /**
     * 实测数值1
     */
    private String testData1;

    /**
     * 实测数值2
     */
    private String testData2;


    /**
     * 规格说明
     */
    private String description;


    /**
     * 判定结果【1-OK;0-NG】
     */
    private Integer result;

    /**
     * 判定结果【1-OK;0-NG】
     */
    private String resultDesc;

}