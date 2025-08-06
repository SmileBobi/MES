package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.Data;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

/**
 * TCO厂内标签打印查询实体
 *
 * @author ljzhong
 * @date 2023/02/01
 */
@Data
public class TcoFactoryLabelPrintQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String factoryMaterialCode;

    @Query(queryType = QueryType.LIKE)
    private String packageCode;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

    @Query(field = "print_time", queryType = QueryType.BETWEEN)
    private List<LocalDate> printTimeInterval;

    @Query(queryType = QueryType.LIKE)
    private String equipmentId;

    @Query(queryType = QueryType.LIKE)
    private String dc;

    @Query(queryType = QueryType.LIKE)
    private String qrCode;
}
