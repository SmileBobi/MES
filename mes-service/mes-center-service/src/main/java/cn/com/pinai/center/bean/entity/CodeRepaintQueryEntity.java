package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import java.util.Date;
import java.util.List;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
* <p>
* 序列号重绘表
* </p>
*
* @author pinai
* @since 2022-09-14 14:42:55
*/
@Data
@EqualsAndHashCode(callSuper = true)
public class CodeRepaintQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE_RIGHT)
    private String orderId;

    @Query(queryType = QueryType.LIKE_RIGHT)
    private String materialCode;

    /**
     * 旧序列号
     */
    @Query(queryType = QueryType.LIKE_RIGHT)
    private String oldProductionCode;

    /**
     * 新序列号
     */
    @Query(queryType = QueryType.LIKE_RIGHT)
    private String newProductionCode;


    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

    private Date createTimeFrom;
    private Date createTimeTo;

    @Query(queryType = QueryType.LIKE_RIGHT)
    private String keepWorkProcedureName;

}