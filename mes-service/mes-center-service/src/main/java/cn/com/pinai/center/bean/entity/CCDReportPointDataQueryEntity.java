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
 * 3514CCD查询实体类
 * </p>
 *
 * @author ljz
 * @since 2022-08-24 09:51:48
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class CCDReportPointDataQueryEntity extends ObjectEntity {

    /**
     * 物料产品编码 / 产品序列号
     */
    @Query
    private String materialProductionCode;

    /**
     * 治具编码
     */
    @Query
    private String gaugeCode;

    /**
     * 治具编码列表
     */
    @Query(field = "gauge_code", queryType = QueryType.IN)
    private List<String> gaugeCodes;

    /**
     * 设备名称
     */
    @Query
    private String equipmentId;

    /**
     * 点位信息
     */
    @Query
    private String pointID;

    /**
     * 摆放位置
     */
    @Query
    private String tag;

    /**
     * 结果
     */
    @Query
    private Integer result;


    /**
     * 图片路径
     */
    @Query
    private String fileAddress;

    /**
     * 总点位数
     */
    @Query
    private Integer totalPoint;

    /**
     * 报工时间
     */
    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}