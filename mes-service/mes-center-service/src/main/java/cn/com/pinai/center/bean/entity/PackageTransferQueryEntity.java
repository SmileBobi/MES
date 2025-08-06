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
 *
 * </p>
 *
 * @author pinai
 * @since 2022-04-29 11:25:11
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class PackageTransferQueryEntity extends ObjectEntity {

    /**
     * 单据编号
     */
    @Query(queryType = QueryType.LIKE)
    private String transferCode;

    /**
     * 新箱号
     */
    @Query(queryType = QueryType.LIKE)
    private String newPackage;

    /**
     * 旧箱号
     */
    @Query(queryType = QueryType.LIKE)
    private String oldPackage;

    /**
     * 物料产品编码 / 产品序列号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialProductionCode;

    /**
     * 物料编码 / 料号
     */
    @Query(queryType = QueryType.LIKE)
    private String newMaterialCode;

    /**
     * 物料编码 / 料号
     */
    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    /**
     * 状态:已审核、未审核
     */
    @Query
    private Integer status;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;
}