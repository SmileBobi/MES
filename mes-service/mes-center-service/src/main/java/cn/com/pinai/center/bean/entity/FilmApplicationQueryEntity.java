package cn.com.pinai.center.bean.entity;

import cn.com.pinai.core.annotation.Query;
import cn.com.pinai.core.bean.entity.ObjectEntity;
import cn.com.pinai.core.enums.QueryType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FilmApplicationQueryEntity extends ObjectEntity {

    @Query(queryType = QueryType.LIKE)
    private String materialCode;

    @Query(queryType = QueryType.LIKE)
    private String orderId;

    @Query(queryType = QueryType.LIKE)
    private String equipmentId;

    @Query(queryType = QueryType.LIKE)
    private String gaugeCode;

    @Query(queryType = QueryType.LIKE)
    private String cuLabel;

    @Query(queryType = QueryType.LIKE)
    private String piPositiveLabel;

    @Query(queryType = QueryType.LIKE)
    private String piNegativeLabel;

    @Query(queryType = QueryType.LIKE)
    private String turnoverLabel;

    @Query(field = "create_user", queryType = QueryType.IN)
    private List<String> userIds;

    private String createNickname;

    @Query(field = "create_time", queryType = QueryType.BETWEEN)
    private List<Date> createTimeInterval;

}
