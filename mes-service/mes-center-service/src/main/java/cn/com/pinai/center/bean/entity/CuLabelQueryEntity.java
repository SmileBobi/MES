package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;
import java.util.List;

/**
* <p>
* cu标签
* </p>
*
* @author pinai
* @since 2024-07-18 14:16:38
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class CuLabelQueryEntity extends ObjectEntity {


    @Query
    private Long id;

    /**
     * 物料产品编码 / 产品序列号
     */
    @Query
    private String materialProductionCode;

    /**
     * cu1标签
     */
    @Query
    private String cu1;

    /**
     * cu2标签
     */
    @Query
    private String cu2;

    /**
     * cu3标签
     */
    @Query
    private String cu3;

    /**
     * cu4标签
     */
    @Query
    private String cu4;

    /**
     * cu5标签
     */
    @Query
    private String cu5;

    /**
     * cu6标签
     */
    @Query
    private String cu6;

    /**
     * cu7标签
     */
    @Query
    private String cu7;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}